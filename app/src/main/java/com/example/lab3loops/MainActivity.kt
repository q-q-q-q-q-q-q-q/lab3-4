package com.example.lab3loops

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab3loops.ui.theme.Lab3loopsTheme

// --- Лабораторная «Циклы», Вариант 5: 1/1! + 1/2! + ... + 1/n! ---

// 1) Цикл for — количество повторений известно заранее
fun sumFor(n: Int): Double {
    var sum = 0.0
    var fact = 1L
    for (i in 1..n) {
        fact *= i
        sum += 1.0 / fact
    }
    return sum
}

// 2) Цикл while — условие проверяется перед каждой итерацией
fun sumWhile(n: Int): Double {
    var sum = 0.0
    var fact = 1L
    var i = 1
    while (i <= n) {
        fact *= i
        sum += 1.0 / fact
        i++
    }
    return sum
}

// 3) do-while — тело выполняется минимум один раз
fun sumDoWhile(n: Int): Double {
    var sum = 0.0
    var fact = 1L
    var k = 1
    do {
        fact *= k
        sum += 1.0 / fact
        k++
    } while (k <= n)
    return sum
}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab3loopsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoopsScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun LoopsScreen(modifier: Modifier = Modifier) {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("Введите n и нажмите «Вычислить»") }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Натуральное число n") },
            singleLine = true
        )
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            val n = input.toIntOrNull()
            result = when {
                n == null -> "Ошибка: введите целое число"
                n < 1 -> "Ошибка: n должно быть натуральным"
                else -> "for: ${sumFor(n)}\nwhile: ${sumWhile(n)}\ndo-while: ${sumDoWhile(n)}"
            }
        }) {
            Text("Вычислить")
        }
        Spacer(Modifier.height(24.dp))
        Text(result, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab3loopsTheme { LoopsScreen() }
}
