package com.example.odontoinfo.models

import android.content.Context
import kotlinx.serialization.json.Json

class BookRepository(private val context: Context) {

    fun carregarLivros(): List<Book> {

        val json = context.assets
            .open("books/BookList.json")
            .bufferedReader()
            .use { it.readText() }

        val catalogo = Json.decodeFromString<BookCatalog>(json)

        return catalogo.Books
    }
}