package com.example.diana132_30daysapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.diana132_30daysapp.model.HealthyData
import com.example.diana132_30daysapp.uii.HabitCard
import com.example.diana132_30daysapp.ui.theme.Diana132_30daysAppTheme
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Diana132_30daysAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    HabitList(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Preview
@Composable
fun HabitList(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {

        Text(
            text = "30 ДНЕЙ ПОЛЕЗНЫХ ПРИВЫЧЕК",
            modifier = Modifier
                .padding(24.dp)
        )

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(HealthyData.habits.withIndex().toList()) { (index, habit) ->
                HabitCard(
                    habit = habit,
                    index = index,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }
    }
}
