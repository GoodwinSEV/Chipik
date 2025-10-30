package com.example.chipik

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color


class MainActivity : AppCompatActivity() {

    private lateinit var tvTitle: TextView
    private lateinit var tvInfo: TextView
    private lateinit var etInput: EditText
    private lateinit var bControl: Button
    private lateinit var layout: ConstraintLayout

    private var guess = 0
    private var gameFinished = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvInfo = findViewById(R.id.tvInfo)
        etInput = findViewById(R.id.etInput)
        bControl = findViewById(R.id.bControl)
        layout = findViewById(R.id.mainLayout)

        newGame()

        bControl.setOnClickListener { onClick(it) }
    }

    private fun onClick(v: View) {
        if (!gameFinished) {
            val inputText = etInput.text.toString()
            if (inputText.isEmpty()) {
                tvInfo.text = "Введите число!"
                return
            }

            val input = inputText.toInt()
            when {
                input < 1 || input > 100 -> tvInfo.text = "Введите число от 1 до 100!"
                input == guess -> {
                    tvInfo.text = "🎉 Победа! Ты угадал! 🎉"
                    bControl.text = "Сыграть снова"
                    gameFinished = true
                }
                input > guess -> tvInfo.text = "📉 Меньше!"
                else -> tvInfo.text = "📈 Больше!"
            }
        } else {
            newGame()
        }
        etInput.setText("")
    }

    private fun newGame() {
        guess = (1..100).random()
        gameFinished = false
        bControl.text = "Проверить"
        tvInfo.text = "Попробуй угадать число от 1 до 100!"
    }
}

// Compose Preview section
@Preview(showBackground = true)
@Composable
fun GuessNumberPreview() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF8E2DE2)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Угадай число!",
                fontSize = 32.sp,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Попробуй угадать число от 1 до 100!",
                fontSize = 18.sp,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(24.dp))
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Введите число") },
                singleLine = true,
                modifier = Modifier.width(200.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF4081))
            ) {
                Text(text = "Проверить", color = Color.White)
            }
        }
    }
}

