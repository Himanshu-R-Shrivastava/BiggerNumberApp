package com.example.biggernumberdemo

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
//import kotlinx.android.synthetic.main.activity_main.*
//import java.util.*
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    lateinit var btnLeft: Button
    lateinit var btnRight: Button
    lateinit var backgroundView: ConstraintLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnLeft = findViewById(R.id.btnLeft)
        btnRight = findViewById(R.id.btnRight)
        backgroundView = findViewById(R.id.backgroundView)

        // Setting random numbers to buttons when app is launched
        assignNumbersToButtons()

        btnLeft.setOnClickListener {
            checkAnswer(true)
            assignNumbersToButtons()
        }

        btnRight.setOnClickListener {
            checkAnswer(false)
            assignNumbersToButtons()
        }
    }

    private fun assignNumbersToButtons() {
        val r = Random
        val leftNum = r.nextInt(10)
        /*var rightNum = leftNum       // Rahul Pandey wrote this while loop which is hard to understand
        while (rightNum == leftNum) {
            rightNum = r.nextInt(10)
        }*/
        //val a = return Unit
        var rightNum: Int       // I change while loop to this do-while loop which is easy to understand
        do {
            rightNum = r.nextInt(10)
        } while (rightNum == leftNum)

        /*var rightNum = r.nextInt(10)
        if (rightNum == leftNum) {
            rightNum = r.nextInt(10)    // In this way if again the generated random number will be the same as leftNum
                                        // then the checkAnswer function will show wrong as toast and screen color well become red.
        }*/

        btnLeft.text = "$leftNum"
        btnRight.text = "$rightNum"
    }

    fun checkAnswer(isLeftButtonClicked: Boolean) {
        val n1 = btnLeft.text.toString().toInt()
        val n2 = btnRight.text.toString().toInt()
        val isAnswerCorrect = if (isLeftButtonClicked) n1 > n2 else n2 > n1    // Ternary statement
        val toastMessage: String
        val backgroundColor: Int
        if (isAnswerCorrect) {
            toastMessage = "Correct!!"
            backgroundColor = Color.GREEN
        } else {
            toastMessage = "Wrong"
            backgroundColor = Color.RED
        }
        Toast.makeText(this, toastMessage, Toast.LENGTH_SHORT).show()
        backgroundView.setBackgroundColor(backgroundColor)
    }
}