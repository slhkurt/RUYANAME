# RÜYANAME Privacy Policy

**Effective date:** 10 December 2026

RÜYANAME is a dream journal and reflection guide. It is not a medical, mental-health, religious-authority or fortune-telling service.

## Information stored on your device
Dream text, selected emotions, optional notes, context, generated interpretations, favorites and timestamps are stored in the app's private Room database on your device. The current release does not require an account and does not enable cloud dream synchronization. You can delete individual entries or delete all local dream records from the app's Profile screen. Uninstalling the app also removes its private app data, subject to Android device behavior.

## Optional AI interpretation
If the developer configures the optional Supabase Edge Function, the dream text, selected emotion and optional wake-up note are sent over HTTPS to that function to produce an interpretation using Google's Gemini API. The Edge Function does not intentionally log dream text. It uses a hashed network address for request-rate limiting. Google's processing and retention are governed by Google's current Gemini API terms and privacy documentation. If the AI endpoint is not configured or is unavailable, the app uses its built-in offline symbol dictionary.

Do not enter names, contact details, highly sensitive personal information or information about other people into a dream description unless you are comfortable sharing it with the configured AI provider.

## Advertising and analytics
Advertising is disabled in the current source release. No analytics SDK is configured. If advertising or analytics is enabled in a future release, this policy and the in-app consent flow will be updated before release.

## Accounts and cloud data
Email/Google account registration and cloud synchronization are not enabled in the current release. There is therefore no in-app cloud account to delete in this version. These features must not be enabled until account deletion and a corresponding web deletion path are implemented.

## Children's privacy
RÜYANAME is not designed to collect personal information from children. A parent or guardian should supervise use by minors.

## Security
The app uses Android's private application storage and HTTPS for the optional AI endpoint. No software can guarantee absolute security. Keep your device updated and use its screen lock.

## Changes and contact
This policy must be reviewed and updated whenever app behavior, service providers, retention, advertising or account features change. Before publishing, replace this section with the developer's monitored privacy contact address and host this policy at a stable, publicly accessible HTTPS URL.
