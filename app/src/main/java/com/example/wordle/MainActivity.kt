package com.example.wordle

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var wordToGuess = ""
    private var guessCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize game
        wordToGuess = FourLetterWordList.getRandomFourLetterWord()
        val targetWordTextView = findViewById<TextView>(R.id.targetWord)
        targetWordTextView.text = wordToGuess

        val guessInput = findViewById<EditText>(R.id.guessInput)
        val guessButton = findViewById<Button>(R.id.guessButton)

        guessButton.setOnClickListener {
            val guess = guessInput.text.toString().uppercase()
            if (guess.length == 4) {
                guessCount++
                val result = checkGuess(guess)
                updateUI(guess, result)
                guessInput.text.clear()
            }
        }
    }

    /**
     * Parameters / Fields:
     *   wordToGuess : String - the target word the user is trying to guess
     *   guess : String - what the user entered as their guess
     *
     * Returns a String of 'O', '+', and 'X', where:
     *   'O' represents the right letter in the right place
     *   '+' represents the right letter in the wrong place
     *   'X' represents a letter not in the target word
     */
    private fun checkGuess(guess: String) : String {
        var result = ""
        for (i in 0..3) {
            if (guess[i] == wordToGuess[i]) {
                result += "O"
            }
            else if (guess[i] in wordToGuess) {
                result += "+"
            }
            else {
                result += "X"
            }
        }
        return result
    }

    private fun updateUI(guess: String, result: String) {
        when (guessCount) {
            1 -> {
                findViewById<TextView>(R.id.guess1Label).visibility = View.VISIBLE
                findViewById<TextView>(R.id.guess1Value).visibility = View.VISIBLE
                findViewById<TextView>(R.id.guess1CheckLabel).visibility = View.VISIBLE
                findViewById<TextView>(R.id.guess1CheckValue).visibility = View.VISIBLE

                findViewById<TextView>(R.id.guess1Value).text = guess
                findViewById<TextView>(R.id.guess1CheckValue).text = result
            }
            2 -> {
                findViewById<TextView>(R.id.guess2Label).visibility = View.VISIBLE
                findViewById<TextView>(R.id.guess2Value).visibility = View.VISIBLE
                findViewById<TextView>(R.id.guess2CheckLabel).visibility = View.VISIBLE
                findViewById<TextView>(R.id.guess2CheckValue).visibility = View.VISIBLE

                findViewById<TextView>(R.id.guess2Value).text = guess
                findViewById<TextView>(R.id.guess2CheckValue).text = result
            }
            3 -> {
                findViewById<TextView>(R.id.guess3Label).visibility = View.VISIBLE
                findViewById<TextView>(R.id.guess3Value).visibility = View.VISIBLE
                findViewById<TextView>(R.id.guess3CheckLabel).visibility = View.VISIBLE
                findViewById<TextView>(R.id.guess3CheckValue).visibility = View.VISIBLE

                findViewById<TextView>(R.id.guess3Value).text = guess
                findViewById<TextView>(R.id.guess3CheckValue).text = result
                // Show target word and disable input after 3 guesses
                findViewById<TextView>(R.id.targetWord).visibility = View.VISIBLE
                findViewById<Button>(R.id.guessButton).isEnabled = false
                Toast.makeText(this, "You've exceeded your 3 guesses!", Toast.LENGTH_LONG).show()
            }
        }

        // Optional: End game if guess is correct
        if (result == "OOOO") {
            findViewById<TextView>(R.id.targetWord).visibility = View.VISIBLE
            findViewById<Button>(R.id.guessButton).isEnabled = false
            Toast.makeText(this, "Correct! You won!", Toast.LENGTH_SHORT).show()
        }
    }
}