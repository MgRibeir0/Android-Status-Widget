# Example: smart home automation

Use the widget to summarize a smart-home routine, device group, or automation.

## Suggested state mapping

| Automation state | Widget state | Example message |
|---|---|---|
| Idle / ready | `idle` | Home mode is active |
| Routine executing | `working` | Activating night mode |
| Waiting for a sensor or confirmation | `waiting` | Waiting for door sensor |
| Routine completed | `success` | Night mode activated |
| Device or automation error | `error` | Could not reach a device |

## Publish an automation update

```kotlin
fun onAutomationUpdate(context: Context, update: AutomationUpdate) {
    val state = when (update.status) {
        "ready" -> WidgetStatus.IDLE
        "executing" -> WidgetStatus.WORKING
        "awaiting_confirmation" -> WidgetStatus.WAITING
        "completed" -> WidgetStatus.SUCCESS
        "failed" -> WidgetStatus.ERROR
        else -> WidgetStatus.IDLE
    }

    WidgetRepository(context).write(
        WidgetStatus(
            title = "Home Automation",
            state = state,
            message = update.summary
        )
    )
    WidgetUpdater.updateAll(context)
}
```

`AutomationUpdate` is an application-defined example type.

## Integration notes

The app can receive automation events from its own service, a secured home-automation API, or a push channel. Validate incoming events before displaying them. Treat the widget as a status display; sensitive actions such as unlocking doors should require a separate, properly authenticated interaction rather than being triggered by a status update.
