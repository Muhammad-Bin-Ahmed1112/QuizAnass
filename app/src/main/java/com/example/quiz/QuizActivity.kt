package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.RadioButton
import androidx.appcompat.app.AppCompatActivity
import com.example.quiz.databinding.ActivityQuizBinding

private const val LIMIT = 20_000L

class QuizActivity : AppCompatActivity() {
    private lateinit var b: ActivityQuizBinding
    private lateinit var topic: String
    private lateinit var questions: List<Question>
    private var answers = arrayListOf<Int>() // -1 means not answered
    private var left = LIMIT
    private var timer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(b.root)
        topic = intent.getStringExtra("topic") ?: "Programming"
        questions = QUIZZES.getValue(topic)
        savedInstanceState?.let {
            answers = it.getIntegerArrayList("answers") ?: answers
            left = it.getLong("left", LIMIT)
        }
        b.toolbar.title = "$topic quiz"
        b.toolbar.setNavigationOnClickListener { finish() }
        b.next.setOnClickListener { advance() }
        show()
    }

    private fun show() {
        val i = answers.size
        val question = questions[i]
        b.count.text = "Question ${i + 1} of ${questions.size}"
        b.question.text = question.text
        b.options.clearCheck()
        question.options.forEachIndexed { n, text -> (b.options.getChildAt(n) as RadioButton).text = text }
        b.next.text = if (i == questions.lastIndex) "Finish" else "Next"
    }

    private fun startTimer() {
        timer?.cancel()
        timer = object : CountDownTimer(left, 200) {
            override fun onTick(ms: Long) {
                left = ms
                b.time.text = "${(ms + 999) / 1000} s left"
                b.progress.progress = (ms * 100 / LIMIT).toInt()
            }
            override fun onFinish() = advance()
        }.start()
    }

    private fun advance() {
        timer?.cancel()
        val checked = b.options.findViewById<RadioButton>(b.options.checkedRadioButtonId)
        answers.add(if (checked == null) -1 else b.options.indexOfChild(checked))
        if (answers.size == questions.size) {
            startActivity(Intent(this, ResultActivity::class.java)
                .putExtra("name", intent.getStringExtra("name"))
                .putExtra("topic", topic)
                .putIntegerArrayListExtra("answers", answers))
            finish()
        } else {
            left = LIMIT
            show()
            startTimer()
        }
    }

    override fun onStart() { super.onStart(); startTimer() }
    override fun onStop() { timer?.cancel(); super.onStop() }
    override fun onSaveInstanceState(out: Bundle) {
        super.onSaveInstanceState(out)
        out.putIntegerArrayList("answers", answers)
        out.putLong("left", left)
    }
}
