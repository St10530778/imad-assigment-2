package com.example.assigment2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //declaration
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnReview = findViewById<Button>(R.id.button2)
        val btnAgain = findViewById<Button>(R.id.button3)

        val score = intent.getIntExtra("FinalScore", 0)
        val total = intent.getIntExtra("total", 0)

        tvResult.text = "you scored $score out of $total"
        if (score == total) {
            tvResult.text = "you scored $score out of $total"
        } else if (score == 2) {
            tvResult.text = "you scored $score out of $total"
        } else if (score == 1) {
            tvResult .text = "You scored $score out of $total"
        } else {
            tvResult.text = "You scored $score out of $total"
        }
        btnAgain.setOnClickListener {
            val screen = Intent (this, MainActivity::class.java)
            startActivity(screen)
            finish()
        }
        }
    }