# RÜYANAME — Psikolojik & Dini Rüya Rehberi

Android application foundation built with Kotlin, Jetpack Compose, Material 3, Room, DataStore and Retrofit.

## Product principles
- Guest-first, local-first: no login wall. Room is the source of truth.
- Turkish dream journal with emotion/context capture, search, favorites and deletion.
- Offline deterministic symbol dictionary and optional HTTPS Gemini proxy.
- Psychological reflection and traditional/religious interpretation are separated.
- No diagnosis, prophecy, certainty, or religious ruling claims.
- Android FileProvider share intents for text and designed image cards.
- AdMob integration scaffold uses official test IDs; ads remain disabled by default.

## Build
Use JDK 17 and Android SDK Platform 36. Copy `local.properties.example` to `local.properties`, set `sdk.dir`, then run:
```bash
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
```
GitHub Actions builds a debug APK, runs unit tests and uploads the APK artifact. A signed release AAB requires a developer-owned upload key; no signing credentials are committed.

## Optional Gemini AI service
The Supabase Edge Function is in `supabase/functions/dream-interpret`. Follow `supabase/README.md` to apply the rate-limit migration, configure server-side secrets and deploy it. Set these client properties:
```properties
DREAM_API_BASE_URL=https://PROJECT_REF.supabase.co/functions/v1/
SUPABASE_URL=https://PROJECT_REF.supabase.co
SUPABASE_ANON_KEY=YOUR_SUPABASE_ANON_PUBLIC_KEY
```
Only the public anon key is in the Android app. `GEMINI_API_KEY`, `SUPABASE_SERVICE_ROLE_KEY`, and `RATE_LIMIT_SALT` must remain Supabase Function secrets. If the proxy is missing or fails, the local fallback is used.

## Current scope and deferred work
- Guest/local mode and local data deletion are implemented.
- Email/Google account authentication, cloud dream synchronization and server-side account deletion are not enabled yet. Do not advertise account creation until these flows are implemented and verified.
- Speech entry uses Android's system speech-recognition activity; availability depends on the device speech service.
- AdMob is disabled. Before enabling, integrate Google UMP consent, configure real app/ad unit IDs and complete Play ads declarations.
- Review `PRIVACY_POLICY.md`, host it at a public stable URL and update it to match actual production services.
- Test on real devices, accessibility settings, API 36+, offline mode, sharing targets and release signing.

## Google Play
New Android phone apps and updates must target API 36 or higher under the currently published requirement effective 31 August 2026. Re-check Play Console before submission. Complete Data safety, content rating, privacy policy, app access and ads declarations accurately.
