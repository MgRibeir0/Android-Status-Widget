# Example: CI/CD build pipeline

Show the latest build or deployment state from a CI/CD system.

## Suggested state mapping

| Pipeline event | Widget state | Example message |
|---|---|---|
| No active build | `idle` | No active build |
| Build or tests running | `working` | Running unit tests |
| Approval required | `waiting` | Waiting for deployment approval |
| Build and deployment succeeded | `success` | Deployment completed |
| Build or deployment failed | `error` | Build failed — inspect logs |

## Update from an Android app

After your app receives a pipeline event from your backend or CI provider, map it to the widget model:

```kotlin
fun onPipelineUpdate(context: Context, pipeline: PipelineUpdate) {
    val state = when (pipeline.status) {
        "queued", "pending_approval" -> WidgetStatus.WAITING
        "running" -> WidgetStatus.WORKING
        "success" -> WidgetStatus.SUCCESS
        "failure", "cancelled" -> WidgetStatus.ERROR
        else -> WidgetStatus.IDLE
    }

    WidgetRepository(context).write(
        WidgetStatus(
            title = "CI / CD",
            state = state,
            message = pipeline.summary
        )
    )
    WidgetUpdater.updateAll(context)
}
```

`PipelineUpdate` is an application-defined example type. The template does not include a GitHub Actions, GitLab CI, Jenkins, or other CI provider client.

## Recommended architecture

Avoid putting CI provider credentials in the Android app. Let a backend receive provider webhooks, validate their signatures, and expose only the minimum status information needed by the app. The Android app can then receive a push event or fetch the latest status using an authenticated endpoint.
