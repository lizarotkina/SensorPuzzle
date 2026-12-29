package com.example.sensorpuzzle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sensorpuzzle.ui.theme.SensorPuzzleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SensorPuzzleTheme {
                GameScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(viewModel: GameViewModel = viewModel()) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Sensor Puzzle") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Score: ${state.score}  |  Best: ${state.bestScore}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))

            Text(state.challenge.title, fontSize = 22.sp, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(16.dp))

            Canvas(modifier = Modifier.size(260.dp)) {
                val step = 40f
                for (x in 0..size.width.toInt() step step.toInt()) {
                    drawLine(Color(0xFF00E5FF), Offset(x.toFloat(), 0f), Offset(x.toFloat(), size.height), strokeWidth = 1f)
                }
                for (y in 0..size.height.toInt() step step.toInt()) {
                    drawLine(Color(0xFF00E5FF), Offset(0f, y.toFloat()), Offset(size.width, y.toFloat()), strokeWidth = 1f)
                }
                val r = size.minDimension / 2 * state.progress
                drawCircle(Color(0xFF00E5FF), radius = r, center = Offset(size.width / 2, size.height / 2))
            }

            Spacer(modifier = Modifier.height(16.dp))

            Slider(
                value = state.progress,
                onValueChange = { viewModel.setProgress(it) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { viewModel.solve() },
                enabled = state.progress >= 0.99f && !state.isSolved,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (state.isSolved) "Solved!" else "Solve")
            }
        }
    }
}