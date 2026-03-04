package com.example.thirtydaysfitness.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.thirtydaysfitness.R
import com.example.thirtydaysfitness.model.FitnessTip
import com.example.thirtydaysfitness.ui.theme.ThirtyDaysFitnessTheme

@Composable
fun FitnessCard(tip: FitnessTip) {

    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Day ${tip.day}",
                style = MaterialTheme.typography.labelLarge
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = tip.title,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(10.dp))

            Image(
                painter = painterResource(tip.imageRes),
                contentDescription = tip.title,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = tip.description
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FitnessCardPreview() {

    val sampleTip = FitnessTip(
        1,
        "Morning Stretch",
        "Stretch your body for 5 minutes to start the day.",
        R.drawable.day1
    )

    ThirtyDaysFitnessTheme {
        FitnessCard(sampleTip)
    }
}