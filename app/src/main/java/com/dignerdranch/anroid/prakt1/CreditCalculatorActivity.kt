package com.dignerdranch.anroid.prakt1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
class CreditCalculatorActivity : AppCompatActivity() {

    private lateinit var tvAmount: TextView
    private lateinit var seekBarAmount: SeekBar
    private lateinit var etTerm: EditText
    private lateinit var tvResult: TextView
    private var selectedAmount = 50000.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.calculator)

        seekBarAmount = findViewById(R.id.seekBarAmount)
        etTerm = findViewById(R.id.tvTerm)
        tvResult = findViewById(R.id.tvResult)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvBack = findViewById<ImageButton>(R.id.tvBackToMenu)

        seekBarAmount.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                selectedAmount = (progress + 30000).toDouble()
                tvAmount.text = "Сколько вам нужно: ${selectedAmount.toInt()} руб."
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        btnCalculate.setOnClickListener {
            val termStr = etTerm.text.toString()
            if (termStr.isEmpty()) {
                Toast.makeText(this, "Введите срок кредита", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val termMonths = termStr.toInt()
            if (termMonths <= 0) {
                Toast.makeText(this, "Срок должен быть больше 0", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val monthlyPayment = calculatePayment(selectedAmount, termMonths)

            val intent = Intent(this, ResultActivity::class.java)

            intent.putExtra("EXTRA_SUM", selectedAmount)
            intent.putExtra("EXTRA_TERM", termMonths)
            intent.putExtra("EXTRA_PAYMENT", monthlyPayment)
            startActivity(intent)
        }
    }

    private fun calculatePayment(sum: Double, months: Int): Double {
        val basePayment = sum / months

        return when {
            months <= 12 -> {
                basePayment + (sum * 0.059)
            }
            months <= 24 -> {
                val s1 = (sum / 12) + (sum * 0.059)
                val paidIn12Months = basePayment * 12
                val remainingDebt = sum - paidIn12Months
                s1 + basePayment + (remainingDebt * 0.051)
            }
            else -> {
                val s1 = (sum / 12) + (sum * 0.059)
                val paidIn12Months = basePayment * 12
                val remainingDebt = sum - paidIn12Months
                s1 + basePayment + (remainingDebt * 0.042)
            }
        }
    }
}