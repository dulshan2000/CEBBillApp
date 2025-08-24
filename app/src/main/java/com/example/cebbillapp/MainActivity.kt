package com.example.cebbillapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnOpen = findViewById<Button>(R.id.btnOpenCalculator)
        btnOpen.setOnClickListener {
            startActivity(Intent(this, BillCalculatorActivity::class.java))
        }
    }
}
