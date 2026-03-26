package com.example.lab3mobile.util

import com.example.lab3mobile.R
import com.example.lab3mobile.data.Tip

object DataGenerator {

    fun generate30Tips(): List<Tip> {

        val images = listOf(
            R.drawable.day1, R.drawable.day2, R.drawable.day3, R.drawable.day4, R.drawable.day5,
            R.drawable.day6, R.drawable.day7, R.drawable.day8, R.drawable.day9, R.drawable.day10,
            R.drawable.day11, R.drawable.day12, R.drawable.day13, R.drawable.day14, R.drawable.day15,
            R.drawable.day16, R.drawable.day17, R.drawable.day18, R.drawable.day19, R.drawable.day20,
            R.drawable.day21, R.drawable.day22, R.drawable.day23, R.drawable.day24, R.drawable.day25,
            R.drawable.day26, R.drawable.day27, R.drawable.day28, R.drawable.day29, R.drawable.day30
        )

        return (1..30).map { day ->
            Tip(
                day,
                R.string::class.java.getField("day${day}_title").getInt(null),
                R.string::class.java.getField("day${day}_short").getInt(null),
                R.string::class.java.getField("day${day}_long").getInt(null),
                images[day-1]
            )
        }
    }
}