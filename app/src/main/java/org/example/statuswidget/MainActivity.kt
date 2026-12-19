package org.example.statuswidget

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/** Minimal demo screen. Replace it with your own settings or configuration UI. */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = WidgetRepository(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }
        root.addView(TextView(this).apply {
            text = "Android Status Widget"
            textSize = 24f
        })
        root.addView(TextView(this).apply {
            text = "A neutral starter project for Android home-screen status widgets."
            textSize = 16f
            setPadding(0, 16, 0, 24)
        })

        listOf(
            WidgetStatus.IDLE,
            WidgetStatus.WORKING,
            WidgetStatus.WAITING,
            WidgetStatus.SUCCESS,
            WidgetStatus.ERROR
        ).forEach { state ->
            root.addView(Button(this).apply {
                text = "Set ${state.uppercase()}"
                setOnClickListener {
                    val message = when (state) {
                        WidgetStatus.WORKING -> "A task is currently running."
                        WidgetStatus.WAITING -> "Waiting for an external response."
                        WidgetStatus.SUCCESS -> "The task completed successfully."
                        WidgetStatus.ERROR -> "Something needs your attention."
                        else -> "Waiting for an update."
                    }
                    repository.write(WidgetStatus(
                        title = "My Service",
                        state = state,
                        message = message
                    ))
                    WidgetUpdater.updateAll(this@MainActivity)
                }
            })
        }
        setContentView(root)
    }
}
