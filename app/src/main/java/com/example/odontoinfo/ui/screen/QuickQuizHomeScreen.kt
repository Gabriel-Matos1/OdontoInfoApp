package com.example.odontoinfo.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.odontoinfo.components.Header
import com.example.odontoinfo.components.SessionTitle
import com.example.odontoinfo.components.Text_Normal_Style
import com.example.odontoinfo.components.Text_SubTitle_Style
import com.example.odontoinfo.models.QuizQuestion
import com.example.odontoinfo.models.QuizRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun AnswerGrid(
    onRespostaSelecionada: (Int) -> Unit,
    habilitado: Boolean
) {

    val respostas = listOf(0, 1, 2, 3, 4, 5)
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp),
        contentPadding = PaddingValues(4.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items(respostas) { resposta ->

            Button(
                onClick = {
                    onRespostaSelecionada(resposta)
                },
                enabled = habilitado,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                Text_SubTitle_Style(resposta.toString())
            }
        }
    }
}

@Composable
fun Game(
    modifier: Modifier = Modifier
) {

    var rounds by remember { mutableIntStateOf(15) }
    var rounds_current by remember { mutableIntStateOf(0) }

    val context = LocalContext.current
    val repository = remember { QuizRepository(context) }
    val scope = rememberCoroutineScope()

    var segundos by remember { mutableIntStateOf(0) }
    var minutos by remember { mutableIntStateOf(4) }

    var questao by remember {
        mutableStateOf<QuizQuestion?>(null)
    }

    var feedback by remember {
        mutableStateOf<String?>(null)
    }

    var respondida by remember {
        mutableStateOf(false)
    }

    var carregando by remember {
        mutableStateOf(true)
    }

    suspend fun carregarNovaQuestao() {

        if (rounds_current >= rounds) return

        rounds_current++
        carregando = true
        feedback = null
        respondida = false

        try {
            questao = withContext(Dispatchers.IO) {
                repository.carregarDenteAleatorio()
            }
        } catch (e: Exception) {
            feedback = "Erro ao carregar imagem: ${e.message}"
        } finally {
            carregando = false
        }
    }

    // Carregar primeira questão
    LaunchedEffect(Unit) {
        carregarNovaQuestao()
    }

    // Temporizador
    LaunchedEffect(Unit) {

        while (minutos > 0 || segundos > 0) {

            delay(1000)

            if (segundos > 0) {
                segundos--
            } else {
                minutos--
                segundos = 59
            }
        }
    }
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {

        // Cronômetro
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text_SubTitle_Style(
                "%02d:%02d      %02d/%02d".format(
                    minutos,
                    segundos,
                    rounds_current,
                    rounds
                )
            )
        }

        // Imagem
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {

            if (carregando) {
                Text_Normal_Style("Carregando imagem...")
            } else {
                questao?.let { questaoAtual ->
                    Image(
                        bitmap = questaoAtual.imagemBitmap,
                        contentDescription = "Imagem de um dente",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )
                }
            }
        }

        // Respostas
        AnswerGrid(
            onRespostaSelecionada = { resposta ->

                val correta = questao?.tooth?.respostaCorreta

                feedback = if (resposta == correta) {
                    "Resposta correta!"
                } else {
                    "Resposta incorreta!"
                }

                respondida = true
            },
            habilitado = !respondida && !carregando && questao != null
        )

        // Rodapé: feedback e próxima questão
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(90.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            feedback?.let {
                Text_SubTitle_Style(it)
            }

            if (respondida && rounds_current < rounds) {
                Button(
                    onClick = {
                        scope.launch {
                            carregarNovaQuestao()
                        }
                    }
                ) {
                    Text_SubTitle_Style("Próxima questão")
                }
            }

            if (respondida && rounds_current >= rounds) {
                Text_SubTitle_Style("Quiz finalizado!")
            }
        }
    }
}

@Composable
fun QuickQuizScreen(
    onNavigate: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Header()

        SessionTitle(
            title = "Quiz Rápido",
            onBackClick = {
                onNavigate("QuizHomeScreen")
            }
        )

        Game(
            modifier = Modifier.weight(1f)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun QuickQuizScreenPreview() {

    QuickQuizScreen(
        onNavigate = {}
    )
}