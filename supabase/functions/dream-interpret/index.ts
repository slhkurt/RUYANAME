const cors = {
  "Access-Control-Allow-Origin": "*",
  "Access-Control-Allow-Headers": "authorization, apikey, content-type, x-client-info",
  "Access-Control-Allow-Methods": "POST, OPTIONS",
  "Content-Type": "application/json; charset=utf-8",
};

function reply(body: unknown, status = 200) {
  return new Response(JSON.stringify(body), { status, headers: cors });
}

async function sha256(value: string): Promise<string> {
  const digest = await crypto.subtle.digest("SHA-256", new TextEncoder().encode(value));
  return Array.from(new Uint8Array(digest)).map((b) => b.toString(16).padStart(2, "0")).join("");
}

Deno.serve(async (req) => {
  if (req.method === "OPTIONS") return new Response("ok", { headers: cors });
  if (req.method !== "POST") return reply({ error: "Method not allowed" }, 405);

  const geminiKey = Deno.env.get("GEMINI_API_KEY");
  const supabaseUrl = Deno.env.get("SUPABASE_URL");
  const serviceKey = Deno.env.get("SUPABASE_SERVICE_ROLE_KEY");
  if (!geminiKey || !supabaseUrl || !serviceKey) {
    return reply({ error: "Server secrets are not configured" }, 503);
  }

  let body: { dreamText?: string; emotion?: string; emotionNote?: string };
  try { body = await req.json(); } catch { return reply({ error: "Invalid JSON" }, 400); }
  const dreamText = (body.dreamText ?? "").trim();
  const emotion = (body.emotion ?? "").trim();
  const emotionNote = (body.emotionNote ?? "").trim();
  if (!dreamText || dreamText.length > 8000 || !emotion || emotion.length > 40 || emotionNote.length > 1000) {
    return reply({ error: "Input validation failed" }, 400);
  }

  const ip = req.headers.get("cf-connecting-ip") ?? req.headers.get("x-forwarded-for")?.split(",")[0]?.trim() ?? "unknown";
  const clientHash = await sha256(ip + Deno.env.get("RATE_LIMIT_SALT"));
  const limitResponse = await fetch(`${supabaseUrl}/rest/v1/rpc/consume_dream_ai_request`, {
    method: "POST",
    headers: { "Content-Type": "application/json", apikey: serviceKey, Authorization: `Bearer ${serviceKey}` },
    body: JSON.stringify({ p_client_hash: clientHash, p_limit: 25 }),
  });
  if (!limitResponse.ok) return reply({ error: "Rate limiter unavailable" }, 503);
  if (await limitResponse.json() !== true) return reply({ error: "Daily request limit reached" }, 429);

  const model = Deno.env.get("GEMINI_MODEL") ?? "gemini-2.5-flash";
  const prompt = `Türkçe konuşan, saygılı ve ölçülü bir rüya farkındalık rehberisin.
Rüya metni: ${dreamText}
Rüyada hissedilen duygu: ${emotion}
Uyanış notu: ${emotionNote}

Yalnızca geçerli JSON döndür, Markdown veya kod çiti kullanma.
Şu şemayı eksiksiz doldur:
{
"title":"kısa, sakin başlık",
"summary":"2-3 cümlelik özet",
"emotionReflection":"duygu ile rüya atmosferinin ilişkisi",
"metaphors":[{"symbol":"sembol","religiousMeaning":"geleneksel/kültürel çağrışım; kesin hüküm değil","psychologicalMeaning":"olası psikolojik çağrışım; teşhis değil","contextNote":"bu rüya ve duygu bağlamında kişisel, ihtiyatlı yorum"}],
"psychologicalInterpretation":"farkındalık odaklı değerlendirme ve açık uçlu öz-sorgulama",
"religiousInterpretation":"geleneksel tabir yaklaşımı; hayra yorma, dua/tefekkür; gaybı bilme veya fetva iddiası yok",
"disclaimer":"Bu içerik teşhis, fetva, kesin hüküm veya kehanet değildir."
}
Rüyada açıkça geçen belirgin nesne, kişi, hayvan ve eylemleri ayrı metafor öğeleri olarak ele al. Yalnızca metinde dayanağı olan sembolleri ekle. Korkutucu, kesin veya kader belirleyici ifadeler kullanma. Dini yorumda kaynak uydurma ve kesin hüküm verme.`;

  const aiResponse = await fetch(`https://generativelanguage.googleapis.com/v1beta/models/${model}:generateContent?key=${geminiKey}`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      contents: [{ role: "user", parts: [{ text: prompt }] }],
      generationConfig: { temperature: 0.45, responseMimeType: "application/json" },
    }),
  });
  if (!aiResponse.ok) return reply({ error: "AI provider temporarily unavailable" }, 502);
  const payload = await aiResponse.json();
  const raw = payload?.candidates?.[0]?.content?.parts?.map((p: { text?: string }) => p.text ?? "").join("") ?? "";
  try {
    const parsed = JSON.parse(raw);
    if (!parsed.title || !parsed.summary || !Array.isArray(parsed.metaphors) ||
        !parsed.psychologicalInterpretation || !parsed.religiousInterpretation || !parsed.disclaimer) {
      return reply({ error: "AI response did not match the required schema" }, 502);
    }
    return reply(parsed);
  } catch {
    return reply({ error: "AI response was not valid JSON" }, 502);
  }
});
