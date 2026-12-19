# Integration guide

## Local integration

Write a `WidgetStatus` through `WidgetRepository`, then call `WidgetUpdater.updateAll(context)`.

## Remote integration

A typical integration flow is:

1. A background worker or app component fetches data from your service.
2. It validates and maps the response to `WidgetStatus`.
3. It saves the new value through the repository.
4. It calls `WidgetUpdater.updateAll(context)`.

Keep credentials out of the widget and never embed private API keys in a public client application. Use an appropriately secured backend when secrets are required.

## Example mapping

| External state | Widget state |
|---|---|
| waiting / idle | `idle` |
| executing | `working` |
| awaiting approval | `waiting` |
| completed | `success` |
| failed | `error` |

## More examples

See [Integration examples](examples/README.md) for AI agents, CI/CD pipelines, service monitoring, and smart-home automation.
