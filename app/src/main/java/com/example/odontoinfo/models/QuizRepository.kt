package com.example.odontoinfo.models

import android.content.Context
import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.asImageBitmap
import org.json.JSONObject

class QuizRepository(private val context: Context) {

    fun carregarDenteAleatorio(): QuizQuestion {

        // Lê o arquivo JSON
        val json = context.assets
            .open("quiz/teeth.json")
            .bufferedReader()
            .use { it.readText() }

        // Obtém a lista de dentes
        val jsonObject = JSONObject(json)
        val dentesJson = jsonObject.getJSONArray("dentes")

        if (dentesJson.length() == 0) {
            throw Exception("Nenhum dente encontrado no JSON.")
        }

        // Converte o JSON em uma lista de objetos Tooth
        val dentes = mutableListOf<Tooth>()

        for (i in 0 until dentesJson.length()) {

            val item = dentesJson.getJSONObject(i)

            val tooth = Tooth(
                imagem = item.getString("imagem"),
                respostaCorreta = item.getInt("respostaCorreta")
            )

            dentes.add(tooth)
        }

        // Escolhe um dente aleatório
        val denteEscolhido = dentes.random()

        // Carrega a imagem correspondente
        val caminhoImagem = "quiz/imagens/${denteEscolhido.imagem}"

        val bitmap = context.assets
            .open(caminhoImagem)
            .use { BitmapFactory.decodeStream(it) }
            ?: throw Exception("Não foi possível decodificar: $caminhoImagem")

        // Retorna a questão com a imagem pronta para exibição
        return QuizQuestion(
            tooth = denteEscolhido,
            imagemBitmap = bitmap.asImageBitmap()
        )
    }
}