package com.example.thirtydaysfitness

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.thirtydaysfitness.ui.FitnessApp
import com.example.thirtydaysfitness.ui.theme.ThirtyDaysFitnessTheme

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ThirtyDaysFitnessTheme {
                FitnessApp()
            }
        }
    }


}

@Preview(showBackground = true)
@Composable
fun MainActivityPreview() {
    ThirtyDaysFitnessTheme {
        FitnessApp()
    }
}
