package com.example.hasiruusiru.utils

object OxygenCalculator {
    fun calculate(girth: Double, species: String?): Double {
        val factor = when (species) {
            "Neem" -> 1.5
            "Honge" -> 1.7
            "Peepal" -> 2.0
            else -> 1.0
        }
        return girth * factor
    }
}
