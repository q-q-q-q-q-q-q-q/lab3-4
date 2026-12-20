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

