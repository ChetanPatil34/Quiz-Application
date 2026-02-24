package com.example.quizeapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private var currentIndex = 0
    private var score = 0
    private lateinit var questions: List<Question>

    private lateinit var scoreText: TextView
    private lateinit var questionText: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var nextButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔥 Get category safely
        val category = intent.getStringExtra("category") ?: ""
        questions = QuestionBank.getQuestions(category)

        // 🔥 Safety check (white screen fix)
        if (questions.isEmpty()) {
            Toast.makeText(this, "No Questions Found!", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        val mainLayout = LinearLayout(this)
        mainLayout.orientation = LinearLayout.VERTICAL
        mainLayout.setBackgroundColor(Color.parseColor("#FFC107"))
        mainLayout.setPadding(40, 80, 40, 40)

        // ---------- SCORE ----------
        scoreText = TextView(this)
        scoreText.textSize = 20f
        scoreText.setTextColor(Color.BLACK)
        scoreText.gravity = Gravity.CENTER

        // ---------- QUESTION ----------
        questionText = TextView(this)
        questionText.textSize = 22f
        questionText.setTextColor(Color.WHITE)
        questionText.gravity = Gravity.CENTER
        questionText.setPadding(0, 60, 0, 40)

        // ---------- OPTIONS ----------
        radioGroup = RadioGroup(this)

        // ---------- NEXT BUTTON ----------
        nextButton = Button(this)
        nextButton.text = "NEXT"
        nextButton.setBackgroundColor(Color.parseColor("#424242"))
        nextButton.setTextColor(Color.WHITE)
        nextButton.setPadding(20, 30, 20, 30)

        mainLayout.addView(scoreText)
        mainLayout.addView(questionText)
        mainLayout.addView(radioGroup)
        mainLayout.addView(nextButton)

        setContentView(mainLayout)

        showQuestion()

        nextButton.setOnClickListener {
            checkAnswer()
        }
    }

    private fun showQuestion() {

        val question = questions[currentIndex]

        // 🔥 Score update top pe
        scoreText.text = "$score / ${questions.size}"

        questionText.text = question.question

        radioGroup.removeAllViews()

        val options = listOf(
            question.option1,
            question.option2,
            question.option3,
            question.option4
        )

        for (option in options) {
            val radioButton = RadioButton(this)
            radioButton.text = option
            radioButton.setTextColor(Color.WHITE)
            radioButton.textSize = 16f
            radioButton.setPadding(0, 20, 0, 20)
            radioGroup.addView(radioButton)
        }
    }

    private fun checkAnswer() {

        val selectedId = radioGroup.checkedRadioButtonId
        if (selectedId == -1) {
            Toast.makeText(this, "Select an option", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedIndex = radioGroup.indexOfChild(findViewById(selectedId)) + 1

        if (selectedIndex == questions[currentIndex].correctAnswer) {
            score++
        }

        currentIndex++

        if (currentIndex < questions.size) {
            showQuestion()
        } else {
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("score", score)
            intent.putExtra("total", questions.size)
            startActivity(intent)
            finish()
        }
    }
}
