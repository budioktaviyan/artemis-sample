package com.example.transferdemo

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Switch

class DebugToolsActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_debug_tools)

        val composeSwitch = findViewById<Switch>(R.id.switch_compose)
        findViewById<Button>(R.id.btn_open_transfer).setOnClickListener {
            val screen = if (composeSwitch.isChecked) {
                TransferComposeActivity::class.java
            } else {
                TransferXmlActivity::class.java
            }
            startActivity(Intent(this, screen))
        }
    }
}
