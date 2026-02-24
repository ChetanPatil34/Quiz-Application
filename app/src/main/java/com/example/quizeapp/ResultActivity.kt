package com.example.quizeapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 0)
        val wrong = total - score

        val mainLayout = LinearLayout(this)
        mainLayout.orientation = LinearLayout.VERTICAL
        mainLayout.setBackgroundColor(Color.parseColor("#0B1445"))
        mainLayout.setPadding(20, 40, 20, 20)
        mainLayout.gravity = Gravity.CENTER


        val image = ImageView(this)
        image.setImageResource(R.drawable.boy) // 👈 apni image yaha daal
        image.adjustViewBounds = true
        image.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            400
        )
        image.scaleType = ImageView.ScaleType.CENTER_INSIDE

        val correctBar = TextView(this)
        correctBar.text = "Correct Answer : $score"
        correctBar.setBackgroundColor(Color.parseColor("#7CFC00"))
        correctBar.setTextColor(Color.BLACK)
        correctBar.textSize = 20f
        correctBar.gravity = Gravity.CENTER
        correctBar.setPadding(0,20,0,20)

        val wrongBar = TextView(this)
        wrongBar.text = "Wrong Answer : $wrong"
        wrongBar.setBackgroundColor(Color.RED)
        wrongBar.setTextColor(Color.BLACK)
        wrongBar.textSize = 20f
        wrongBar.gravity = Gravity.CENTER
        wrongBar.setPadding(0,20,0,20)

        val finalBar = TextView(this)
        finalBar.text = "Final Score : $score"
        finalBar.setBackgroundColor(Color.YELLOW)
        finalBar.setTextColor(Color.BLACK)
        finalBar.textSize = 20f
        finalBar.gravity = Gravity.CENTER
        finalBar.setPadding(0,20,0,20)

        val centerScore = TextView(this)
        centerScore.text = "$score / $total"
        centerScore.setTextColor(Color.WHITE)
        centerScore.textSize = 26f
        centerScore.gravity = Gravity.CENTER
        centerScore.setPadding(0,100,0,100)

        val restartBtn = Button(this)
        restartBtn.text = "RESTART"
        restartBtn.textSize = 22f
        restartBtn.setBackgroundColor(Color.parseColor("#B39DDB"))
        restartBtn.setTextColor(Color.WHITE)
        restartBtn.setPadding(0,30,0,30)

        mainLayout.addView(image)
        mainLayout.addView(correctBar)
        mainLayout.addView(wrongBar)
        mainLayout.addView(finalBar)
        mainLayout.addView(centerScore)
        mainLayout.addView(restartBtn)

        setContentView(mainLayout)

        restartBtn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
