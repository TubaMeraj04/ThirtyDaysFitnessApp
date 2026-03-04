package com.example.thirtydaysfitness.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.thirtydaysfitness.data.FitnessRepository
import com.example.thirtydaysfitness.ui.theme.ThirtyDaysFitnessTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FitnessApp() {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("30 Days Of Fitness") }
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier.padding(paddingValues)
        ) {

            items(FitnessRepository.tips) { tip ->
                FitnessCard(tip)
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun FitnessAppPreview() {
    ThirtyDaysFitnessTheme {
        FitnessApp()
    }
}