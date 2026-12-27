package com.deepak.mitvremote

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.graphics.Typeface

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(16,18,22)
        window.navigationBarColor = Color.rgb(16,18,22)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(22, 24, 22, 20)
            setBackgroundColor(Color.rgb(16,18,22))
        }

        fun text(value: String, size: Float, color: Int = Color.WHITE): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
            }
        }

        root.addView(text("MI TV REMOTE", 27f).apply {
            typeface = Typeface.DEFAULT_BOLD
        })

        root.addView(text("XIAOMI • ANDROID TV", 12f, Color.LTGRAY))

        status = text("TV NOT CONNECTED", 14f, Color.rgb(255,190,70))
        status.setPadding(0, 22, 0, 18)
        root.addView(status)

        fun button(label: String, action: () -> Unit = {}) =
            Button(this).apply {
                text = label
                textSize = 15f
                setOnClickListener { action() }
            }

        val powerRow = LinearLayout(this).apply {
            gravity = Gravity.CENTER
        }
        powerRow.addView(button("? POWER") { info("Power command: connection required") })
        powerRow.addView(button("MUTE") { info("Mute command: connection required") })
        root.addView(powerRow)

        root.addView(text("VOLUME", 13f, Color.LTGRAY))
        val volume = LinearLayout(this).apply { gravity = Gravity.CENTER }
        volume.addView(button("VOL -") { info("Volume down: connection required") })
        volume.addView(button("VOL +") { info("Volume up: connection required") })
        root.addView(volume)

        root.addView(text("NAVIGATION", 15f).apply {
            setPadding(0, 18, 0, 8)
        })

        fun navRow(vararg labels: String) {
            val row = LinearLayout(this).apply { gravity = Gravity.CENTER }
            labels.forEach { label ->
                row.addView(button(label) {
                    info("$label: connection required")
                })
            }
            root.addView(row)
        }

        navRow(" ", "?", " ")
        navRow("?", "OK", "?")
        navRow(" ", "?", " ")
        navRow("BACK", "HOME", "MENU")

        root.addView(text("STREAMING APPS", 14f).apply {
            setPadding(0, 18, 0, 6)
        })
        navRow("NETFLIX", "YOUTUBE", "PRIME")

        navRow("KEYBOARD", "VOICE SEARCH")

        root.addView(button("FIND / CONNECT TV") {
            info("Wi-Fi discovery module is the next development step.")
        })

        root.addView(text(
            "Connect phone and TV to the same Wi-Fi network.",
            12f, Color.LTGRAY
        ).apply { setPadding(0, 14, 0, 0) })

        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun info(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
