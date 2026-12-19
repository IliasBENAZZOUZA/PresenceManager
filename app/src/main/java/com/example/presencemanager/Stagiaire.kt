
package com.example.presencemanager

data class Stagiaire(
    val id: Int,
    val nom: String,
    var estPresent: Boolean = false
)
