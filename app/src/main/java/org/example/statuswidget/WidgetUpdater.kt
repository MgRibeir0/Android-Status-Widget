package org.example.statuswidget

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context

/** Call after changing status data to redraw every installed widget instance. */
object WidgetUpdater {
    fun updateAll(context: Context) {
        val appContext = context.applicationContext
        val manager = AppWidgetManager.getInstance(appContext)
        val component = ComponentName(appContext, StatusWidgetProvider::class.java)
        val ids = manager.getAppWidgetIds(component)
        if (ids.isNotEmpty()) {
            StatusWidgetProvider.updateWidgets(appContext, manager, ids)
        }
    }
}
