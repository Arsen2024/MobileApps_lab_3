package com.example.lab3_diary_app.ui.grid

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.lab3_diary_app.model.DiaryEntry

@Composable
fun DiaryGridItem(entry: DiaryEntry) {
    Column(modifier = Modifier
        .padding(8.dp)
        .background(Color.Gray)
        .padding(16.dp)
    ) {
        Text(entry.title)
        Text(entry.emotion)
    }
}