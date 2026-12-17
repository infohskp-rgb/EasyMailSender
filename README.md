# Easy Mail Sender (Android starter project)

This is a starter Android Studio project for sending one-to-one messages through the signed-in user's Gmail account.

## Important limitations
- It is **not a ready-to-install APK**. Build it in Android Studio after configuring Google OAuth.
- Use only recipients who explicitly opted in to receive your messages. The app requires a `consent=yes` field and skips all other rows.
- Do not use purchased, scraped, or otherwise non-consenting mailing lists.
- Gmail consumer accounts have sending and abuse-prevention limits that Google can change. The app's local 500 counter is only a conservative local cap, **not a guarantee that Gmail permits 500 sends**. Gmail may reject, throttle, or suspend sending.
- Sending is individual (one recipient per message), with optional `{{name}}` personalization.
- CSV import is included in this starter version. Excel `.xlsx` import is not included yet; export Excel as CSV first.

## CSV format
Create a UTF-8 CSV with this header:
```csv
email,name,consent
person1@example.com,Rahul,yes
person2@example.com,Amit,no
```
Only `yes`, `true`, or `1` in the consent column is eligible. Duplicate email addresses are removed.

## Google Cloud setup
1. Create a project in Google Cloud Console.
2. Enable **Gmail API**.
3. Configure OAuth consent screen and add your own Gmail account as a test user while testing.
4. Create an **Android OAuth client** using the app package name `com.easymailsender` and the SHA-1 signing certificate fingerprint of your debug/release keystore.
5. Add the required Gmail scope: `https://www.googleapis.com/auth/gmail.send`.
6. Build and run from Android Studio on your Android phone. Google may require app verification before broad/public distribution because Gmail send is a sensitive/restricted scope.

## Build
Open this folder in Android Studio (current stable version), allow Gradle sync, configure the OAuth Android client as above, then Run on your phone with USB debugging enabled.

## Safety and deliverability
Use a clear sender identity, relevant content, accurate subject lines, and an easy opt-out process in your message. Honor opt-out requests immediately. This starter app does not automatically manage a hosted unsubscribe database; maintain and update your consent list before each campaign.

## Build from an Android phone using GitHub Actions
1. Create a public or private GitHub repository.
2. Extract this ZIP on your phone and upload the **contents** (not just the ZIP file) to the repository root, keeping the `.github/workflows/android-build.yml` folder.
3. Open the repository's **Actions** tab and run **Build Android APK** (or push to `main`).
4. Open the completed workflow run, download the `EasyMailSender-debug-apk` artifact, and extract it to get `app-debug.apk`.
5. The workflow log prints the debug signing certificate SHA-1. Add that SHA-1 and package name `com.easymailsender` to an Android OAuth client in Google Cloud, enable Gmail API, and configure the OAuth consent screen. Then rerun the workflow.
