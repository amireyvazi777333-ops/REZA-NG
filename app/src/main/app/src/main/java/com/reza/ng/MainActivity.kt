
package com.reza.ng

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

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.rgb(12, 12, 12))
        layout.setPadding(30, 30, 30, 30)

        val title = TextView(this)
        title.text = "REZA NG"
        title.textSize = 36f
        title.setTextColor(Color.rgb(220, 180, 90))
        title.gravity = Gravity.CENTER

        val owner = TextView(this)
        owner.text = "REZA BARANI"
        owner.textSize = 18f
        owner.setTextColor(Color.WHITE)
        owner.gravity = Gravity.CENTER

        val connect = Button(this)
        connect.text = "CONNECT"

        layout.addView(title)
        layout.addView(owner)
        layout.addView(connect)

        setContentView(layout)
    }
}
