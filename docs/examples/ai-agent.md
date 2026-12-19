# Example: AI agent

Use the widget to show the current activity of an AI assistant, coding agent, or automation agent.

## Suggested state mapping

| Agent event | Widget state | Example message |
|---|---|---|
| Ready / no active task | `idle` | Ready for a new task |
| Generating or executing | `working` | Analyzing your request |
| Needs user input or approval | `waiting` | Waiting for your approval |
| Task finished | `success` | Task completed |
| Task failed | `error` | Could not complete the task |

The state values are the widget model's supported values. Adapt the messages to your product and keep them short enough for a home-screen widget.

## Publish agent events

Call this from the Android app whenever it receives a trusted agent event:

```kotlin
fun onAgentEvent(
    context: Context,
    event: AgentEvent
) {
    val widgetState = when (event.status) {
        "ready" -> WidgetStatus.IDLE
        "running" -> WidgetStatus.WORKING
        "needs_approval" -> WidgetStatus.WAITING
        "completed" -> WidgetStatus.SUCCESS
        "failed" -> WidgetStatus.ERROR
        else -> WidgetStatus.IDLE
    }

    WidgetRepository(context).write(
        WidgetStatus(
            title = "AI Agent",
            state = widgetState,
            message = event.summary
        )
    )

    WidgetUpdater.updateAll(context)
}
```

`AgentEvent` is an example type belonging to your application; it is not included in this template.

## Receiving events from a remote agent

A typical production setup looks like this:

1. The agent or its backend emits a status event.
2. Your Android app receives it through your chosen transport (for example, push messaging or a secured API).
3. The app validates the event and maps it to the supported widget states.
4. The app stores the new `WidgetStatus` and refreshes the widget.

Keep authentication tokens and provider API keys out of the widget and out of source control. Prefer short, user-safe summaries; do not display private prompts, secrets, or sensitive output on the lock screen or home screen.

## Example messages

- `Analyzing your request`
- `Running tests`
- `Waiting for your approval`
- `Preparing the final response`
- `Task completed`

This is an integration pattern, not a built-in AI connection. The template does not connect to an AI provider by itself.
