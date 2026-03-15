package com.example.lab3_diary_app.ui.grid

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import com.example.lab3_diary_app.data.diaryEntries
import com.example.lab3_diary_app.model.DiaryEntry

@Composable
fun DiaryGridScreen(entries: List<DiaryEntry>){
    LazyVerticalGrid(
        columns = GridCells.Fixed(2)
    ) {
        items(entries) { entry ->
            DiaryGridItem(entry)
        }
    }
}