# Example: service monitor

Display the health of an API, server, home lab, or background service.

## Suggested state mapping

| Health result | Widget state | Example message |
|---|---|---|
| Healthy | `success` | API is healthy |
| Check in progress | `working` | Checking server health |
| Degraded / maintenance | `waiting` | Service under maintenance |
| Unreachable / unhealthy | `error` | Server is unreachable |
| Monitoring disabled | `idle` | Monitoring is paused |

## Publish a health check result

```kotlin
fun onHealthCheck(context: Context, result: HealthResult) {
    val state = when (result.status) {
        "healthy" -> WidgetStatus.SUCCESS
        "checking" -> WidgetStatus.WORKING
        "degraded", "maintenance" -> WidgetStatus.WAITING
        "unhealthy", "unreachable" -> WidgetStatus.ERROR
        else -> WidgetStatus.IDLE
    }

    WidgetRepository(context).write(
        WidgetStatus(
            title = "Server Monitor",
            state = state,
            message = result.summary
        )
    )
    WidgetUpdater.updateAll(context)
}
```

`HealthResult` is a type defined by your app, not by this template.

## Background checks

For remote health checks, perform network requests outside `AppWidgetProvider.onUpdate()`. Use WorkManager or another suitable background mechanism, apply reasonable retry and timeout policies, then save the result and refresh the widget.

Do not make the widget refresh interval your monitoring guarantee. Android may defer background work, and this template does not implement a monitoring scheduler.
