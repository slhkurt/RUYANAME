package com.ruyaname.app.ai
import com.ruyaname.app.model.*
private data class SymbolInfo(val religious:String,val psychological:String)
object FallbackSymbolDictionary {
 private val symbols=mapOf(
 "at" to SymbolInfo("Geleneksel tabirlerde murat, nasip, bereket ve güçle ilişkilendirilir; kesin haber sayılmaz.","Enerji, özgürlük, hareket ve ilerleme arzusunu temsil edebilir."),
 "su" to SymbolInfo("Temizlik, hayat, rızık ve ferahlık çağrışımlarıyla yorumlanır.","Duyguların akışı, yenilenme ve iç dünyadaki değişimi simgeleyebilir."),
 "yılan" to SymbolInfo("İhtiyat, gizli endişe veya düşmanlık temalarıyla anılır; kişiye göre değişir.","Tehdit algısı, sınır ihtiyacı veya bastırılmış korkuyu temsil edebilir."),
 "uçmak" to SymbolInfo("Yolculuk, yükselme veya arzu edilen değişim şeklinde hayra yorulabilir.","Özgürleşme, kontrol ihtiyacı veya koşullardan uzaklaşma isteği olabilir."),
 "kapı" to SymbolInfo("Yeni kapıların açılması, fırsat ve geçiş olarak yorumlanabilir.","Seçenekler, sınırlar ve yeni bir aşamayı simgeleyebilir."),
 "ev" to SymbolInfo("Aile, yuva, güven ve kişinin hâliyle ilişkilendirilir.","Aidiyet, benlik, mahremiyet ve güven ihtiyacını yansıtabilir."),
 "diş" to SymbolInfo("Aile ve yakın çevreyle ilgili geleneksel yorumları vardır; kesin olay haberi değildir.","Kırılganlık, kayıp korkusu veya ifade güçlüğünü çağrıştırabilir."),
 "deniz" to SymbolInfo("Genişlik, kudret, rızık ve değişim temalarıyla ele alınır.","Derin duygular ve bilinmeyenleri simgeleyebilir."),
 "yol" to SymbolInfo("Sefer, yön bulma ve yeni süreç olarak hayra yorulabilir.","Karar, hedef ve yaşam yönüyle ilgili düşünceleri yansıtabilir."),
 "ateş" to SymbolInfo("Uyarı, dönüşüm veya aydınlanma çağrışımları taşır.","Öfke, tutku, enerji veya yoğun stresle ilişkili olabilir."),
 "yağmur" to SymbolInfo("Rahmet, bereket ve arınma şeklinde hayra yorulur.","Duygusal boşalma, rahatlama veya yenilenme ihtiyacını gösterebilir."),
 "bebek" to SymbolInfo("Yeni başlangıç, emanet ve umutla ilişkilendirilir.","Yeni fikir, hassasiyet veya bakım ihtiyacını simgeleyebilir."),
 "ayna" to SymbolInfo("Kişinin kendisi ve hâli üzerine düşünmesiyle ilişkilendirilebilir.","Öz algı, kimlik ve kendini değerlendirme temasını çağrıştırır."),
 "anahtar" to SymbolInfo("Çözüm, kolaylık ve yeni imkânlar şeklinde yorumlanır.","Soruna yaklaşım, kontrol ve çözüm arayışını temsil edebilir."),
 "köpek" to SymbolInfo("Sadakat, koruma veya çevre ilişkileri çerçevesinde yorumlanır.","Güven, bağlılık, korunma veya tehdit algısını yansıtabilir."),
 "kuş" to SymbolInfo("Haber, umut ve ferahlık çağrışımları taşır.","Özgürlük, iletişim ve hafifleme arzusunu simgeleyebilir.")
 )
 fun interpret(text:String,emotion:DreamEmotion,note:String):AiDreamResponse {
  val lower=text.lowercase()
  val found=symbols.filterKeys { key -> Regex("\\b"+Regex.escape(key)+"\\w*",RegexOption.IGNORE_CASE).containsMatchIn(lower) }.map { (key,v) ->
   DreamMetaphor(key.replaceFirstChar { it.uppercase() },v.religious,v.psychological,"${emotion.label} duygusu ve anlattığın sahne birlikte düşünüldüğünde sembol kişisel çağrışımınla anlam kazanabilir.")
  }.take(8)
  val feeling=when(emotion) {
   DreamEmotion.PEACEFUL,DreamEmotion.GRATEFUL -> "Sakinlik ve minnettarlık, güven ve içsel denge ihtiyacına işaret ediyor olabilir."
   DreamEmotion.AFRAID,DreamEmotion.ANXIOUS -> "Korku veya kaygı, gündelik belirsizlikleri ve korunma ihtiyacını rüyaya taşımış olabilir."
   DreamEmotion.HOPEFUL -> "Umut, değişime açıklığını ve geleceğe dönük beklentilerini yansıtıyor olabilir."
   DreamEmotion.SAD -> "Hüzün, özlem veya tamamlanmamış bir duygunun zihninde yer tuttuğunu düşündürebilir."
   else -> "Bu duygu, rüyanın sende bıraktığı etkiyi anlamak için önemli bir ipucu olabilir."
  }
  val names=found.joinToString { it.symbol }.ifBlank { "belirgin semboller" }
  return AiDreamResponse("İç dünyana açılan bir pencere","Rüyanın anlatımı ve seçtiğin duygu birlikte ele alındı. Bu yorum kesin anlam değil, düşünmene yardımcı olacak olasılıklar sunar.",feeling+(if(note.isNotBlank()) " Uyanış notun da bu hissin önemli olduğunu düşündürüyor." else ""),found,
   "Rüyandaki $names temaları ihtiyaçların, beklentilerin ve güncel yaşantınla bağlantılı çağrışımlar taşıyabilir. Son günlerde bu temayı hatırlatan ne yaşadın? Bu bir teşhis değildir.",
   "Geleneksel tabirlerde semboller farklı şekillerde ele alınır. Rüyayı hayra yormak, güzel niyet ve dua ile karşılamak mümkündür. Rüyalar dinî hüküm veya gelecek hakkında kesin bilgi kaynağı değildir.",
   "Bu içerik farkındalık ve kültürel yorum amacı taşır; teşhis, fetva, kesin hüküm veya kehanet değildir.")
 }
}
