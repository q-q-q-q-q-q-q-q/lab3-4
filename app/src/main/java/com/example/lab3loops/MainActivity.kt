package com.example.lab3loops

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.lab3loops.ui.theme.Lab3loopsTheme

// --- Лабораторная «Разветвляющиеся вычислительные процессы», Вариант 5 ---
// when  ch - то же что и switch case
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

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab3loopsTheme {
        BranchingScreen()
    }
}
