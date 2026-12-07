package com.example.odontoinfo.models

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.LruCache
import androidx.compose.ui.graphics.asImageBitmap
import org.json.JSONObject

class QuizRepository(private val context: Context) {

    private val dentes: List<Tooth> by lazy {
        carregarDentes()
    }

    private val tamanhoCache =
        (Runtime.getRuntime().maxMemory() / 1024 / 8).toInt()
    private val imagensCache = object : LruCache<String, Bitmap>(tamanhoCache) {

        override fun sizeOf(key: String, bitmap: Bitmap): Int {
            return bitmap.byteCount / 1024
        }
    }

    private fun carregarDentes(): List<Tooth> {

        val json = context.assets
            .open("quiz/teeth.json")
            .bufferedReader()
            .use { it.readText() }

        val jsonObject = JSONObject(json)
        val dentesJson = jsonObject.getJSONArray("dentes")

        if (dentesJson.length() == 0) {
            throw Exception("Nenhum dente encontrado no JSON.")
        }

        val lista = mutableListOf<Tooth>()

        for (i in 0 until dentesJson.length()) {

            val item = dentesJson.getJSONObject(i)

            lista.add(
                Tooth(
                    imagem = item.getString("imagem"),
                    respostaCorreta = item.getInt("respostaCorreta")
                )
            )
        }

        return lista
    }

    fun carregarDenteAleatorio(): QuizQuestion {

        val denteEscolhido = dentes.random()

        val caminhoImagem = "quiz/imagens/${denteEscolhido.imagem}"

        var bitmap = imagensCache.get(caminhoImagem)

        if (bitmap == null) {

            bitmap = context.assets
                .open(caminhoImagem)
                .use { BitmapFactory.decodeStream(it) }
                ?: throw Exception("Não foi possível decodificar: $caminhoImagem")

            imagensCache.put(caminhoImagem, bitmap)
        }

        return QuizQuestion(
            tooth = denteEscolhido,
            imagemBitmap = bitmap.asImageBitmap()
        )
    }
}