package com.example.tictactoegame

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var buttons: Array<Button>
    var playerX = true

    var scoreX = 0
    var scoreO = 0

    lateinit var scoreBoard: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        scoreBoard = findViewById(R.id.score)

        buttons = arrayOf(
            findViewById(R.id.b1),
            findViewById(R.id.b2),
            findViewById(R.id.b3),
            findViewById(R.id.b4),
            findViewById(R.id.b5),
            findViewById(R.id.b6),
            findViewById(R.id.b7),
            findViewById(R.id.b8),
            findViewById(R.id.b9)
        )

        for (btn in buttons) {
            btn.setOnClickListener {
                buttonClick(btn)
            }
        }

        findViewById<Button>(R.id.reset).setOnClickListener {
            resetGame()
        }
    }

    fun buttonClick(btn: Button) {

        if (btn.text != "") return

        if (playerX) {
            btn.text = "X"
        } else {
            btn.text = "O"
        }

        playerX = !playerX

        checkWinner()
    }

    fun checkWinner() {

        val win = arrayOf(
            intArrayOf(0,1,2),
            intArrayOf(3,4,5),
            intArrayOf(6,7,8),
            intArrayOf(0,3,6),
            intArrayOf(1,4,7),
            intArrayOf(2,5,8),
            intArrayOf(0,4,8),
            intArrayOf(2,4,6)
        )

        for (w in win) {

            val s1 = buttons[w[0]].text.toString()
            val s2 = buttons[w[1]].text.toString()
            val s3 = buttons[w[2]].text.toString()

            if (s1 != "" && s1 == s2 && s2 == s3) {

                if (s1 == "X") {
                    scoreX++
                } else {
                    scoreO++
                }

                scoreBoard.text = "Player X: $scoreX   Player O: $scoreO"

                Toast.makeText(this, "$s1 Wins!", Toast.LENGTH_SHORT).show()

                disableButtons()
                return
            }
        }
    }

    fun disableButtons() {
        for (btn in buttons) {
            btn.isEnabled = false
        }
    }

    fun resetGame() {
        for (btn in buttons) {
            btn.text = ""
            btn.isEnabled = true
        }
        playerX = true
    }
}