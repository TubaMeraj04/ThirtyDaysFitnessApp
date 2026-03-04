package com.example.thirtydaysfitness.data

import com.example.thirtydaysfitness.R
import com.example.thirtydaysfitness.model.FitnessTip

object FitnessRepository {

    val tips = listOf(

        FitnessTip(
            1,
            "Morning Stretch",
            "Stretch your body for 5 minutes to start the day.",
            R.drawable.day1
        ),

        FitnessTip(
            2,
            "Drink Water",
            "Drink at least 8 glasses of water today.",
            R.drawable.day2
        ),

        FitnessTip(
            3,
            "Go For Walk",
            "Walk for 20 minutes to stay active.",
            R.drawable.day3
        ),

        FitnessTip(
            4,
            "Push Ups",
            "Do 10 push-ups to strengthen your arms.",
            R.drawable.day4
        ),

        FitnessTip(
            5,
            "Healthy Breakfast",
            "Eat fruits and protein for a healthy start.",
            R.drawable.day5
        )
    )
}