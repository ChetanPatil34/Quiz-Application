package com.example.quizeapp

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CategoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val mainLayout = LinearLayout(this)
        mainLayout.orientation = LinearLayout.VERTICAL
        mainLayout.setBackgroundColor(Color.parseColor("#FFC107"))
        mainLayout.setPadding(30, 80, 30, 30)

        val title = TextView(this)
        title.text = "QuizApp"
        title.textSize = 28f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Choose Category"
        subtitle.textSize = 22f
        subtitle.setTextColor(Color.WHITE)
        subtitle.gravity = Gravity.CENTER
        subtitle.setPadding(0, 20, 0, 50)

        mainLayout.addView(title)
        mainLayout.addView(subtitle)

        val gridLayout = GridLayout(this)
        gridLayout.columnCount = 2


        val categories = listOf(
            "C", "C++", "Python", "HTML",
            "Kotlin", "C#", "Java", "PHP"
        )

        for (category in categories) {

            val button = Button(this)
            button.text = category
            button.textSize = 18f
            button.setTextColor(Color.WHITE)

            val shape = GradientDrawable()
            shape.setColor(Color.parseColor("#424242"))
            shape.cornerRadius = 40f
            button.background = shape

            val params = GridLayout.LayoutParams()
            params.width = 0
            params.height = 250
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
            params.setMargins(20, 20, 20, 20)

            button.layoutParams = params

            button.setOnClickListener {
                val intent = Intent(this, QuizActivity::class.java)
                intent.putExtra("category", category)
                startActivity(intent)
            }

            gridLayout.addView(button)
        }

        mainLayout.addView(gridLayout)

        setContentView(mainLayout)
    }
}
