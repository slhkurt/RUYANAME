# Supabase AI proxy setup

The Android client calls `https://PROJECT_REF.supabase.co/functions/v1/dream-interpret`. Set these local, non-secret client values in `local.properties`:
```properties
DREAM_API_BASE_URL=https://PROJECT_REF.supabase.co/functions/v1/
SUPABASE_URL=https://PROJECT_REF.supabase.co
SUPABASE_ANON_KEY=YOUR_SUPABASE_ANON_PUBLIC_KEY
```
The anon key is public and must never be confused with the service-role key. The app does not contain Gemini credentials.

## Deploy
1. Apply `migrations/20261210000000_dream_ai_rate_limits.sql` in the Supabase SQL editor.
2. Set server secrets in Supabase Functions secrets: `GEMINI_API_KEY`, `SUPABASE_SERVICE_ROLE_KEY`, and a random `RATE_LIMIT_SALT`. Optionally set `GEMINI_MODEL`.
3. Deploy `functions/dream-interpret` with JWT verification enabled. Supabase anon JWT is sent by the Android client; never disable verification for this endpoint.
4. Configure the Android client properties above, rebuild, and test from a physical device.

The edge function limits each IP hash to 25 requests per rolling 24-hour window. It never logs dream text. The service-role key and Gemini key stay in Supabase secrets only. Review current provider free-tier quotas and privacy terms before enabling production traffic.
