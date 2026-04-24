package com.example.assigment2

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Assigment2 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_assigment2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnHack = findViewById<Button>(R.id.btnHack)
        val btnMyth = findViewById<Button>(R.id.btnMyth)
        val btnNext = findViewById<Button>(R.id.button4)
        val tvStatement = findViewById<TextView>(R.id.tvStatement)
        val tvfeedback = findViewById<TextView>(R.id.tvfeedback)
        val currentIndex = 0

        val Hacks = arrayOf<String>(
            "You can get high marks if you study",
            "Math is a subject that helps you with numbers",
            "English is a a subject that helps with reading"
        )
        val feedback = arrayOf<Boolean>(true, false, true)

        val Statement = arrayOf<String>(
            "Correct! That's a real time sever",
            "Wrong! That's just an urban myth",
            "Corect! That's a real time sever"
        )
        fun checkAnswer(Answer : Boolean){
            if (Answer == feedback[currentIndex]) {
                tvfeedback.text = "Correct! That's a real time sever"
            }else{
                tvfeedback.text ="Wrong! That's just an urban myth"


            }
        }
        val score = 0
        btnHack.setOnClickListener {

            checkAnswer(true)
            if (false) {
                tvfeedback.text = "Wrong that is an urban myth"
            }
            }
        }



    }
