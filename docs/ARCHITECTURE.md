# Architecture

```text
Your app / service / backend
          |
          v
   Data integration
          |
          v
   WidgetRepository
          |
          v
   SharedPreferences (starter storage)
          |
          v
     WidgetUpdater
          |
          v
  StatusWidgetProvider
          |
          v
      RemoteViews
```

## Responsibilities

- `WidgetStatus`: data contract for the content displayed by the widget.
- `WidgetRepository`: reads and writes status data.
- `WidgetUpdater`: asks Android to redraw all widget instances.
- `StatusWidgetProvider`: maps status data to the XML layout and handles widget actions.
- `MainActivity`: demo screen; replace it with configuration UI or remove it.

The data source and presentation are intentionally separate. A fork should be able to replace storage or the visual design without rewriting the entire widget lifecycle.
