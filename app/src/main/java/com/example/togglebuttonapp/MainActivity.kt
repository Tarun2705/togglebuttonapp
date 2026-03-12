package com.example.togglebuttonapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import android.widget.ToggleButton
import android.view.View

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toggleButton = findViewById<ToggleButton>(R.id.toggleButton)
        val textMessage = findViewById<TextView>(R.id.textMessage)

        toggleButton.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                textMessage.visibility = View.VISIBLE
            } else {
                textMessage.visibility = View.GONE
            }

        }
    }
}