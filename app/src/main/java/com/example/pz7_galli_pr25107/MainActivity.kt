package com.example.pz7_galli_pr25107

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pz7_galli_pr25107.ui.theme.PZ7_Galli_PR25107Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            PZ7_Galli_PR25107Theme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    // Урок 9-10 - remember и mutableStateOf
    var textValue by remember { mutableStateOf("") }
    var isChecked by remember { mutableStateOf(false) }
    var counter by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Jetpack Compose (Уроки 6-10)",
            style = MaterialTheme.typography.titleLarge
        )

        // Урок 7 - TextField
        TextField(
            value = textValue,
            onValueChange = { newText ->
                textValue = newText
            },
            label = { Text("Введите текст") },
            modifier = Modifier.fillMaxWidth()
        )


        Text(text = "Вы ввели: $textValue")

        // Урок 7 - Checkbox
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(
                checked = isChecked,
                onCheckedChange = { isChecked = it }
            )
            Text(text = if (isChecked) "Чекбокс активен" else "Чекбокс не активен")
        }

        //Урок 8 - Recomposition
        Button(onClick = { counter++ }) {
            Text("Нажми меня (Счетчик: $counter)")
        }

        Spacer(modifier = Modifier.height(8.dp))


    }
}
