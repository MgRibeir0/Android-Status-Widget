# Android Status Widget

A small, neutral Android home-screen widget starter. It displays a title, a state, a message, and the last update time.

The project intentionally contains no product branding, character art, proprietary service integration, or mandatory backend.

## Features

- Native Android App Widget built with Kotlin and `RemoteViews`.
- Generic status model (`idle`, `working`, `waiting`, `success`, `error`).
- Local persistence using `SharedPreferences`.
- Explicit refresh action.
- Demo controls to cycle through example states.
- A small repository boundary that can be replaced by your own data source.
- Minimum Android version: API 26.

## Requirements

- Android Studio with Android SDK 35.
- JDK 17.
- Gradle sync through Android Studio, or a compatible Gradle installation.

Open the project directory in Android Studio and run the `app` configuration. Add **Status Widget** from the Android launcher widget picker.

## Data model

```json
{
  "title": "My Service",
  "state": "working",
  "message": "Processing your request",
  "updated_at": "2026-12-19T15:00:00Z"
}
```

This JSON is an example contract only. The starter does not fetch a remote JSON file or connect to a server. Its default implementation stores values locally.

## Update the widget from your app

```kotlin
val repository = WidgetRepository(context)
repository.write(
    WidgetStatus(
        title = "My Assistant",
        state = WidgetStatus.WORKING,
        message = "Processing your request"
    )
)
WidgetUpdater.updateAll(context)
```

Call `WidgetUpdater.updateAll(context)` after writing new data. If you integrate a remote service, perform network work outside the widget provider (for example, in your app's repository or a WorkManager worker), then persist the result and request a widget update.

## Replace the data source

`WidgetRepository` is the persistence boundary. Replace its implementation or introduce an interface and implementations for:

- REST APIs
- Firebase
- Room / local database
- Broadcasts or events from another app component
- A service-specific integration

Do not perform network requests directly inside `AppWidgetProvider.onUpdate()`. Widget callbacks are expected to finish quickly.

## Android widget limitations

- `RemoteViews` supports a restricted set of layouts and views.
- Periodic widget refreshes are not real-time. Android may defer background work.
- `updatePeriodMillis` is set to `0`; this template updates on explicit data changes or user actions.
- Use WorkManager or another appropriate background mechanism for periodic remote synchronization, respecting Android background-execution limits.

## Customize

- Change `WidgetStatus` to add or rename states.
- Change `widget_status.xml` and drawable resources to redesign the widget.
- Change `MainActivity` into your own configuration screen.
- Change `applicationId` and `namespace` before publishing a fork.

## Automated APK builds and releases

GitHub Actions builds debug APKs on pushes to `main`, pull requests targeting `main`, and manual workflow runs. These are available as the `android-status-widget-debug-apks` artifact for 30 days.

Pushing a version tag such as `v0.1.0` triggers a signed release build. The workflow creates a GitHub Release with generated release notes and attaches:

- `app-arm64-v8a-release.apk`
- `app-armeabi-v7a-release.apk`
- `app-x86_64-release.apk`
- `app-x86-release.apk`
- `app-universal-release.apk`

### Configure release signing (one-time setup)

Create a private Android upload/release keystore locally and keep a secure backup. Never commit the keystore or passwords to the repository. Add these four repository Actions secrets under **Settings → Secrets and variables → Actions**:

- `ANDROID_KEYSTORE_BASE64`: Base64-encoded keystore file.
- `ANDROID_KEYSTORE_PASSWORD`: keystore password.
- `ANDROID_KEY_ALIAS`: key alias.
- `ANDROID_KEY_PASSWORD`: key password.

For example, encode the keystore locally with `base64 -w 0 release-keystore.jks` (Linux). Store the output directly in the `ANDROID_KEYSTORE_BASE64` secret. The other three values are the credentials chosen when creating the keystore.

After configuring the secrets, create and push a version tag:

```bash
git tag v0.1.0
git push origin v0.1.0
```

The release workflow intentionally fails if signing secrets are missing; it never silently publishes an unsigned production APK. Keep the keystore and its credentials safe: future updates must be signed with the same key to install as updates over an existing app.

The project currently contains Kotlin/Java code only and no native libraries. ABI-specific APK outputs are provided for distribution/testing consistency; the same app bytecode can run across supported Android ABIs.

## License

MIT. See [LICENSE](LICENSE).
