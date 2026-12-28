package com.example.quiz

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.quiz.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val b = ActivityResultBinding.inflate(layoutInflater)
        setContentView(b.root)
        val questions = QUIZZES.getValue(intent.getStringExtra("topic") ?: "Programming")
        val answers = intent.getIntegerArrayListExtra("answers") ?: arrayListOf()
        val score = questions.indices.count { answers.getOrNull(it) == questions[it].answer }
        b.score.text = "$score / ${questions.size}"
        b.message.text = "Well done for finishing, ${intent.getStringExtra("name")}."
        b.review.text = questions.withIndex().joinToString("\n\n") { (i, q) ->
            val given = q.options.getOrNull(answers.getOrNull(i) ?: -1) ?: "No answer"
            val mark = if (given == q.options[q.answer]) "✓ Correct" else "✗ Correct answer: ${q.options[q.answer]}"
            "${i + 1}. ${q.text}\nYour answer: $given\n$mark"
        }
        b.again.setOnClickListener { finish() } // Main is directly underneath
    }
}
