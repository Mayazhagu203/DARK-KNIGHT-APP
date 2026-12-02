
package com.darkknight.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.BLACK)
        }

        val title = TextView(this).apply {
            text = "DARK KNIGHT"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "MASTER DASHBOARD"
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "Master Phone: ACTIVE"
            textSize = 18f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
        }

        val pairButton = Button(this).apply {
            text = "PAIR NEW DEVICE"
            setOnClickListener {
                status.text = "QR Pairing setup pending"
            }
        }

        val devicesButton = Button(this).apply {
            text = "CONNECTED DEVICES"
            setOnClickListener {
                status.text = "No devices connected yet"
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(pairButton)
        layout.addView(devicesButton)

        setContentView(layout)
    }
}
