package com.dignerdranch.anroid.prakt1
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.result)

        val sum = intent.getDoubleExtra("EXTRA_SUM", 0.0)
        val term = intent.getIntExtra("EXTRA_TERM", 0)
        val payment = intent.getDoubleExtra("EXTRA_PAYMENT", 0.0)

        val tvSum = findViewById<TextView>(R.id.tvResSum)
        val tvTerm = findViewById<TextView>(R.id.tvResTerm)
        val tvPayment = findViewById<TextView>(R.id.tvResPayment)

        tvSum.text = "${sum.toInt()} руб."
        tvTerm.text = "$term мес."
        tvPayment.text = "${String.format("%.2f", payment)} руб."

        val btnBack = findViewById<Button>(R.id.btnBackToStart)
        btnBack.setOnClickListener {
            val intent = Intent(this, BankActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}