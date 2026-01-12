package com.example.quizapp.ui

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.graphics.toColorInt
import com.example.quizapp.R
import com.example.quizapp.model.Questions
import com.example.quizapp.utils.Constants

class QuestionsActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var progressBar: ProgressBar
    private lateinit var textViewProgress: TextView
    private lateinit var textViewQuestion: TextView
    private lateinit var questionImage: ImageView

    private lateinit var checkButton: Button

    private lateinit var textViewOptionOne: TextView
    private lateinit var textViewOptionTwo: TextView
    private lateinit var textViewOptionThree: TextView
    private lateinit var textViewOptionFour: TextView

    private var questionsCounter = 0
    private lateinit var questionsList: MutableList<Questions>
    private var selectedAnswer = 0
    private lateinit var currentQuestion: Questions
    private var answered = false
    private lateinit var name : String
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_questions)

        progressBar = findViewById(R.id.progressBar)
        textViewProgress = findViewById(R.id.text_view_progress)
        textViewQuestion = findViewById(R.id.question_text_view)
        questionImage = findViewById(R.id.image_question)
        checkButton = findViewById(R.id.button_check)

        textViewOptionOne = findViewById(R.id.text_view_option_one)
        textViewOptionTwo = findViewById(R.id.text_view_option_two)
        textViewOptionThree = findViewById(R.id.text_view_option_three)
        textViewOptionFour = findViewById(R.id.text_view_option_four)

        textViewOptionOne.setOnClickListener(this)
        textViewOptionTwo.setOnClickListener(this)
        textViewOptionThree.setOnClickListener(this)
        textViewOptionFour.setOnClickListener(this)
        checkButton.setOnClickListener(this)

        questionsList = Constants.getQuestions()

        if (questionsList.isEmpty()) {
            Log.e("QuestionsActivity", "Questions list is empty")
            finish()
            return
        }

        progressBar.max = questionsList.size
        showNextQuestion()

        if(intent.hasExtra(Constants.USER_NAME)){
            name = intent.getStringExtra(Constants.USER_NAME)!!
        }

    }

    private fun showNextQuestion() {

        resetOptions()
        selectedAnswer = 0
        answered = false

        if (questionsCounter < questionsList.size) {

            currentQuestion = questionsList[questionsCounter]

            questionImage.setImageResource(currentQuestion.image)
            textViewQuestion.text = currentQuestion.question

            textViewOptionOne.text = currentQuestion.optionOne
            textViewOptionTwo.text = currentQuestion.optionTwo
            textViewOptionThree.text = currentQuestion.optionThree
            textViewOptionFour.text = currentQuestion.optionFour

            progressBar.progress = questionsCounter + 1
            textViewProgress.text = getString(
                R.string.progress_text,
                questionsCounter + 1,
                questionsList.size
            )

            checkButton.text = getString(R.string.check)

            questionsCounter++

        } else {
            checkButton.text = getString(R.string.finish)
            Intent(this, ResultActivity::class.java).also{
                it.putExtra(Constants.USER_NAME,name)
                it.putExtra(Constants.SCORE,score)
                it.putExtra(Constants.TOTAL_QUESTIONS,questionsList.size)

                startActivity(it)
                finish()
            }

        }
    }

    private fun resetOptions() {
        val options = listOf(
            textViewOptionOne,
            textViewOptionTwo,
            textViewOptionThree,
            textViewOptionFour
        )

        for (option in options) {
            option.setTextColor("#7A8089".toColorInt())
            option.typeface = Typeface.DEFAULT
            option.background = ContextCompat.getDrawable(
                this,
                R.drawable.default_option_border_bg
            )
        }
    }

    override fun onClick(view: View?) {

        if (answered && view?.id != R.id.button_check) return

        when (view?.id) {

            R.id.text_view_option_one -> selectedOption(textViewOptionOne, 1)
            R.id.text_view_option_two -> selectedOption(textViewOptionTwo, 2)
            R.id.text_view_option_three -> selectedOption(textViewOptionThree, 3)
            R.id.text_view_option_four -> selectedOption(textViewOptionFour, 4)

            R.id.button_check -> {
                if (!answered) {
                    checkAnswer()
                } else {
                    showNextQuestion()
                }
            }
        }
    }

    private fun selectedOption(textView: TextView, optionNumber: Int) {

        resetOptions()
        selectedAnswer = optionNumber

        textView.setTextColor("#363A43".toColorInt())
        textView.setTypeface(textView.typeface, Typeface.BOLD)
        textView.background = ContextCompat.getDrawable(
            this,
            R.drawable.selected_option_border_bg
        )
    }

    private fun checkAnswer() {

        if (selectedAnswer == 0) return

        answered = true

        if (selectedAnswer == currentQuestion.correctAnswer) {
            score++
            highlightAnswer(selectedAnswer)
        } else {

            when (selectedAnswer) {
                1 -> textViewOptionOne.background =
                    ContextCompat.getDrawable(this, R.drawable.wrong_option_border_bg)
                2 -> textViewOptionTwo.background =
                    ContextCompat.getDrawable(this, R.drawable.wrong_option_border_bg)
                3 -> textViewOptionThree.background =
                    ContextCompat.getDrawable(this, R.drawable.wrong_option_border_bg)
                4 -> textViewOptionFour.background =
                    ContextCompat.getDrawable(this, R.drawable.wrong_option_border_bg)
            }

            highlightAnswer(currentQuestion.correctAnswer)
        }

        checkButton.text = getString(R.string.next)
    }

    private fun highlightAnswer(answer: Int) {

        if (answer !in 1..4) return

        when (answer) {
            1 -> textViewOptionOne.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option_border_bg)
            2 -> textViewOptionTwo.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option_border_bg)
            3 -> textViewOptionThree.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option_border_bg)
            4 -> textViewOptionFour.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option_border_bg)
        }
    }
}
