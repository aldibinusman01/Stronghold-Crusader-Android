package com.fenrys.strongholdcrusader

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val options = linkedMapOf(
        "Unlimited gold (prototype only)" to false,
        "Free buildings (prototype only)" to false,
        "Free recruitment (prototype only)" to false
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
        }
        val title = TextView(this).apply {
            text = "STRONGHOLD CRUSADER\nANDROID STARTER"
            textSize = 26f
            gravity = Gravity.CENTER
        }
        root.addView(title)
        val status = TextView(this).apply {
            text = "Prototype screen — original game engine not connected."
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 24)
        }
        root.addView(status)
        options.forEach { (label, _) ->
            val toggle = Button(this).apply {
                text = "$label: OFF"
                setOnClickListener {
                    val enabled = options[label] != true
                    options[label] = enabled
                    text = "$label: " + (if (enabled) "ON" else "OFF")
                }
            }
            root.addView(toggle, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 6, 0, 6) })
        }
        setContentView(root)
    }
}
