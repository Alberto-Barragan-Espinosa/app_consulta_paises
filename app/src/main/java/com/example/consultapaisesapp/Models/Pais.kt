package com.example.consultapaisesapp.Models

data class Pais(
    val names: Names?,
    val capitals: List<Capital>?,
    val region: String?,
    val subregion: String?,
    val flag: Flag?
)

data class Names(
    val common: String?,
    val official: String?
)

data class Capital(
    val name: String?
)

data class Flag(
    val url_png: String?,
    val emoji: String?
)
