package org.example.statuswidget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.text.DateFormat
import java.util.Date

class StatusWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        manager: AppWidgetManager,
        appWidgetIds: IntArray
    ) = updateWidgets(context, manager, appWidgetIds)

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        when (intent.action) {
            ACTION_REFRESH -> WidgetUpdater.updateAll(context)
            ACTION_DEMO_NEXT -> {
                val repository = WidgetRepository(context)
                val current = repository.read()
                val next = when (current.state) {
                    WidgetStatus.IDLE -> WidgetStatus.WORKING
                    WidgetStatus.WORKING -> WidgetStatus.WAITING
                    WidgetStatus.WAITING -> WidgetStatus.SUCCESS
                    WidgetStatus.SUCCESS -> WidgetStatus.ERROR
                    else -> WidgetStatus.IDLE
                }
                repository.write(current.copy(
                    state = next,
                    message = demoMessage(next),
                    updatedAtMillis = System.currentTimeMillis()
                ))
                WidgetUpdater.updateAll(context)
            }
        }
    }

    companion object {
        const val ACTION_REFRESH = "org.example.statuswidget.ACTION_REFRESH"
        const val ACTION_DEMO_NEXT = "org.example.statuswidget.ACTION_DEMO_NEXT"

        fun updateWidgets(
            context: Context,
            manager: AppWidgetManager,
            ids: IntArray
        ) {
            ids.forEach { id ->
                val status = WidgetRepository(context).read()
                val views = RemoteViews(context.packageName, R.layout.widget_status)
                views.setTextViewText(R.id.widget_title, status.title)
                views.setTextViewText(R.id.widget_state, status.state.uppercase())
                views.setTextViewText(R.id.widget_message, status.message)
                views.setTextViewText(
                    R.id.widget_updated,
                    "Updated ${DateFormat.getTimeInstance(DateFormat.SHORT).format(Date(status.updatedAtMillis))}"
                )
                views.setTextViewText(R.id.widget_indicator, indicator(status.state))
                views.setOnClickPendingIntent(
                    R.id.widget_root,
                    PendingIntent.getActivity(
                        context, 0, Intent(context, MainActivity::class.java),
                        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                    )
                )
                views.setOnClickPendingIntent(
                    R.id.widget_refresh,
                    broadcastPendingIntent(context, ACTION_REFRESH, id * 2)
                )
                views.setOnClickPendingIntent(
                    R.id.widget_demo,
                    broadcastPendingIntent(context, ACTION_DEMO_NEXT, id * 2 + 1)
                )
                manager.updateAppWidget(id, views)
            }
        }

        private fun broadcastPendingIntent(context: Context, action: String, requestCode: Int) =
            PendingIntent.getBroadcast(
                context,
                requestCode,
                Intent(context, StatusWidgetProvider::class.java).setAction(action),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

        private fun indicator(state: String) = when (state) {
            WidgetStatus.WORKING -> "●"
            WidgetStatus.WAITING -> "◷"
            WidgetStatus.ERROR -> "!"
            WidgetStatus.SUCCESS -> "✓"
            else -> "○"
        }

        private fun demoMessage(state: String) = when (state) {
            WidgetStatus.WORKING -> "A task is currently running."
            WidgetStatus.WAITING -> "Waiting for an external response."
            WidgetStatus.SUCCESS -> "The task completed successfully."
            WidgetStatus.ERROR -> "Something needs your attention."
            else -> "Waiting for an update."
        }
    }
}
