package com.example.cebbillapp


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class BillCalculatorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bill_calculator)

        val etUnits = findViewById<EditText>(R.id.etUnits)
        val btnCalc = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalc.setOnClickListener {
            val raw = etUnits.text.toString().trim()
            if (raw.isEmpty()) {
                etUnits.error = "Please enter units"
                return@setOnClickListener
            }

            val units = raw.toIntOrNull()
            if (units == null || units < 0) {
                etUnits.error = "Enter a valid non-negative number"
                return@setOnClickListener
            }

            val fixed = 150.0
            val unitCost = 29.0
            val vatRate = 0.15

            val subTotal = fixed + (units * unitCost)
            val total = subTotal * (1 + vatRate)

            tvResult.text = String.format(
                Locale.getDefault(),
                "Electricity Bill: %.2f LKR",
                total
            )
        }
    }
}
