package org.example.statuswidget

/** Neutral status model. Extend or replace this model for your application. */
data class WidgetStatus(
    val title: String = "My Service",
    val state: String = "idle",
    val message: String = "Waiting for an update",
    val updatedAtMillis: Long = System.currentTimeMillis()
) {
    companion object {
        const val IDLE = "idle"
        const val WORKING = "working"
        const val WAITING = "waiting"
        const val ERROR = "error"
        const val SUCCESS = "success"

        val supportedStates = setOf(IDLE, WORKING, WAITING, ERROR, SUCCESS)
    }
}
