package com.example.hasiruusiru.utils

object MockSpeciesIdentifier {
    private val species = listOf("Neem", "Honge", "Peepal")

    fun identify(): String = species.random()
}
