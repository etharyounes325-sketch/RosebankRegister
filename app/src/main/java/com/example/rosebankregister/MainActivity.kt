package com.example.rosebankregister

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etFullName)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvMessage = findViewById<TextView>(R.id.tvMessage)

        btnRegister.setOnClickListener {
            val name = etName.text.toString()
            if (name.isNotEmpty()) {
                tvMessage.text = "Success! Welcome to Rosebank, $name"
            } else {
                tvMessage.text = "Please enter your full name"
            }
        }
    }
}