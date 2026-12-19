package org.example.statuswidget

import android.content.Context

/**
 * Persistence boundary for widget data.
 *
 * This starter uses SharedPreferences so it works without a backend.
 * Replace this class or introduce another implementation for REST,
 * Firebase, a local database, or an app-specific event source.
 */
class WidgetRepository(context: Context) {
    private val prefs = context.applicationContext
        .getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)

    fun read(): WidgetStatus = WidgetStatus(
        title = prefs.getString(KEY_TITLE, "My Service") ?: "My Service",
        state = prefs.getString(KEY_STATE, WidgetStatus.IDLE) ?: WidgetStatus.IDLE,
        message = prefs.getString(KEY_MESSAGE, "Waiting for an update")
            ?: "Waiting for an update",
        updatedAtMillis = prefs.getLong(KEY_UPDATED, System.currentTimeMillis())
    )

    fun write(status: WidgetStatus) {
        val safeState = status.state.takeIf { it in WidgetStatus.supportedStates }
            ?: WidgetStatus.IDLE
        prefs.edit()
            .putString(KEY_TITLE, status.title.take(MAX_TEXT_LENGTH))
            .putString(KEY_STATE, safeState)
            .putString(KEY_MESSAGE, status.message.take(MAX_TEXT_LENGTH))
            .putLong(KEY_UPDATED, status.updatedAtMillis)
            .apply()
    }

    companion object {
        private const val PREFERENCES = "status_widget"
        private const val KEY_TITLE = "title"
        private const val KEY_STATE = "state"
        private const val KEY_MESSAGE = "message"
        private const val KEY_UPDATED = "updated_at"
        private const val MAX_TEXT_LENGTH = 240
    }
}
