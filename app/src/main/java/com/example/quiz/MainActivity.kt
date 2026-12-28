package com.example.quiz

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.quiz.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)
        b.name.doAfterTextChanged { b.nameLayout.error = null }
        b.start.setOnClickListener {
            val name = b.name.text.toString().trim()
            if (name.isEmpty()) {
                b.nameLayout.error = "Enter your name"
                return@setOnClickListener
            }
            val topic = when (b.topics.checkedRadioButtonId) {
                R.id.databases -> "Databases"
                R.id.networking -> "Networking"
                else -> "Programming"
            }
            startActivity(Intent(this, QuizActivity::class.java)
                .putExtra("name", name).putExtra("topic", topic))
        }
    }
}
