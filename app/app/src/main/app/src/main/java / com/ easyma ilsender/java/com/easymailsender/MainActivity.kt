package com.easymailsender

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "EasyMailSender"
        title.textSize = 30f
        title.setTextColor(Color.BLACK)

        val message = TextView(this)
        message.text = "Welcome! Your app is working."
        message.textSize = 18f
        message.setTextColor(Color.DKGRAY)

        layout.addView(title)
        layout.addView(message)

        setContentView(layout)
    }
}
