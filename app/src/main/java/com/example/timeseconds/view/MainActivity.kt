package com.example.timeseconds.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.timeseconds.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen(viewModel: MainViewModel = viewModel()) {
    Column(modifier = Modifier.padding(24.dp)) {

        Text("Поле 1 — количество минут:")
        TextField(
            value = viewModel.minutes,
            onValueChange = { viewModel.minutes = it },
            label = { Text("минуты") }
        )

        Text("Поле 2 — количество секунд:", modifier = Modifier.padding(top = 16.dp))
        TextField(
            value = viewModel.seconds,
            onValueChange = { viewModel.seconds = it },
            label = { Text("секунды") }
        )

        Button(
            onClick = { viewModel.calculate() },
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text("Вычислить")
        }

        Text(text = viewModel.result, modifier = Modifier.padding(top = 24.dp))
    }
}
