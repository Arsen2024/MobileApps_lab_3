package com.example.lab3_diary_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab3_diary_app.data.diaryEntries
import com.example.lab3_diary_app.data.emotionColors
import com.example.lab3_diary_app.data.happyEntries
import com.example.lab3_diary_app.data.sortedEntries
import com.example.lab3_diary_app.data.tags
import com.example.lab3_diary_app.ui.grid.DiaryGridScreen
import com.example.lab3_diary_app.ui.list.DiaryListScreen
import com.example.lab3_diary_app.ui.theme.Lab3_diary_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab3_diary_appTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab3_diary_appTheme {
        Greeting("Android")
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(20.dp)
    ) {
        Text(
            text = "Diary List",
            style = MaterialTheme.typography.titleLarge
        )

        Row {
            tags.forEach { tag ->
                Text(
                    text = tag,
                    modifier = Modifier.padding(8.dp)
                )

            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        DiaryListScreen(diaryEntries = diaryEntries, emotionColors = emotionColors)

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Diary List (Happy Entries)",
            style = MaterialTheme.typography.titleLarge
        )

        DiaryListScreen(
            diaryEntries = happyEntries,
            emotionColors = emotionColors
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Diary Grid",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        DiaryGridScreen(entries = sortedEntries)
    }
}