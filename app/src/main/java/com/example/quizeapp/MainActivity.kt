package com.example.quizeapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val mainLayout = LinearLayout(this)
        mainLayout.orientation = LinearLayout.VERTICAL
        mainLayout.setBackgroundColor(Color.parseColor("#FFC107"))
        mainLayout.gravity = Gravity.CENTER
        mainLayout.setPadding(40, 40, 40, 40)

        val title = TextView(this)
        title.text = "QuizApp"
        title.textSize = 32f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val startButton = Button(this)
        startButton.text = "Start Quiz"

        val exitButton = Button(this)
        exitButton.text = "Exit"

        mainLayout.addView(title)
        mainLayout.addView(startButton)
        mainLayout.addView(exitButton)

        setContentView(mainLayout)

        startButton.setOnClickListener {
            startActivity(Intent(this, CategoryActivity::class.java))
        }

        exitButton.setOnClickListener {
            finish()
        }
    }
}
