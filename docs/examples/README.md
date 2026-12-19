# Integration examples

These examples show ways an Android app can publish useful status information to the Status Widget.

They are intentionally generic: they do not depend on a specific AI provider, automation platform, backend, or service.

## Available examples

| Example | Use case |
|---|---|
| [AI agent](ai-agent.md) | Show when an assistant is working, waiting, completed, or has failed. |
| [Build pipeline](build-pipeline.md) | Display CI/CD build and deployment progress. |
| [Service monitor](service-monitor.md) | Show the health of an API, server, or background service. |
| [Smart home](smart-home.md) | Display the state of an automation or device routine. |

## Common integration pattern

All examples follow the same basic flow:

1. Your app receives or fetches an event from the external system.
2. The app maps that event to a `WidgetStatus`.
3. It saves the status with `WidgetRepository`.
4. It calls `WidgetUpdater.updateAll(context)`.

```kotlin
fun publishStatus(
    context: Context,
    title: String,
    state: String,
    message: String
) {
    WidgetRepository(context).write(
        WidgetStatus(
            title = title,
            state = state,
            message = message
        )
    )

    WidgetUpdater.updateAll(context)
}
```

The helper above is illustrative application code; it is not a function shipped by the template.

## Important: data transport is your responsibility

The template stores widget data locally in the host app's private `SharedPreferences`. It does not include a backend client, HTTP polling, WebSocket connection, push-notification receiver, or cross-app data sharing.

For remote systems, implement the transport in your app (or its backend), map incoming data to `WidgetStatus`, then save and refresh the widget. For background synchronization, use WorkManager or another Android-appropriate mechanism and respect background execution limits.

A separate Android app cannot directly read this template's private SharedPreferences. If another app must provide the data, add an explicit integration boundary such as a secured API, a broadcast receiver with appropriate permissions, or a content provider. Do not expose private credentials in a public Android client.
