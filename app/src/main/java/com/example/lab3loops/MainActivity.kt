package com.example.lab3loops

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab3loops.ui.theme.Lab3loopsTheme

// --- Лабораторная «Разветвляющиеся вычислительные процессы», Вариант 5 ---
fun checkSymbol(ch: Char): String = when {
    ch !in 'a'..'z' -> "Это не латинская строчная буква"
    ch in "aeiou" -> "Это гласные буквы"
    else -> "Возможно, это согласные буквы"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab3loopsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BranchingScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun BranchingScreen(modifier: Modifier = Modifier) {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("Введите символ и нажмите «Проверить»") }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Один символ") },
            singleLine = true
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            val ch = input.firstOrNull()
            result = if (ch == null) {
                "Ошибка: введите один символ"
            } else {
                checkSymbol(ch)
            }
        }) {
            Text("Проверить")
        }


        Spacer(Modifier.height(24.dp))

        Text(
            text = result,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab3loopsTheme {
        BranchingScreen()
    }
}
