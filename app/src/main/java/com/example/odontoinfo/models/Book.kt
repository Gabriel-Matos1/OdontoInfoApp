package com.example.odontoinfo.models

import kotlinx.serialization.Serializable

@Serializable
data class Book(
    val bookName: String,
    val bookFileName: String,
    val autores: String
)

@Serializable
data class BookCatalog(
    val Books: List<Book>
)