package com.example.transferdemo

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class TransferXmlActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transfer)

        findViewById<Button>(R.id.btn_continue).setOnClickListener {
            Toast.makeText(this, "Demo only", Toast.LENGTH_SHORT).show()
        }
    }
}
