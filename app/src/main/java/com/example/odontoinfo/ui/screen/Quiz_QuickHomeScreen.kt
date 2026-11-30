package com.example.odontoinfo.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.example.odontoinfo.ui.theme.BackgroundColors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun AnswerGrid(
    onRespostaSelecionada: (Int) -> Unit,
    habilitado: Boolean
) {

    val respostas = listOf(0, 1, 2, 3, 4, 5, 6)

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        respostas.chunked(4).forEach { linha ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {

                linha.forEach { resposta ->

                    Button(
                        onClick = {
                            onRespostaSelecionada(resposta)
                        },
                        enabled = habilitado,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 55.dp)
                            .border(
                                width = 1.dp,
                                color = BackgroundColors,
                                shape = RoundedCornerShape(12.dp)
                            ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color.Black,
                            disabledContainerColor = Color.White,
                            disabledContentColor = Color.Gray
                        ),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text_SubTitle_Style(resposta.toString())
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}

@Composable
fun Game(
    modifier: Modifier = Modifier,
    onNavigate: (String) -> Unit
) {

    var rounds by remember { mutableIntStateOf(15) }
    var rounds_current by remember { mutableIntStateOf(0) }
    var score_game by remember { mutableIntStateOf(0) }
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

    LaunchedEffect(Unit) {
        carregarNovaQuestao()
    }

    LaunchedEffect(Unit) {

        while (minutos > 0 || segundos > 0) {

            delay(1000)

            if (segundos > 0) {
                segundos--
            } else if (minutos > 0) {
                minutos--
                segundos = 59
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Cronômetro e número da questão
        Text_SubTitle_Style(
            "%02d:%02d      %02d/%02d   Score: %d".format(
                minutos,
                segundos,
                rounds_current,
                rounds,
                score_game
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Imagem do dente
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 150.dp, max = 350.dp),
            contentAlignment = Alignment.Center
        ) {

            if (carregando) {

                Text_Normal_Style("Carregando imagem...")

            } else {

                questao?.let { questaoAtual ->

                    Image(
                        bitmap = questaoAtual.imagemBitmap,
                        contentDescription = "Imagem de um dente",
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 350.dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Alternativas ou botão de próxima questão/finalização
        if (!respondida) {

            AnswerGrid(
                onRespostaSelecionada = { resposta ->

                    val correta = questao?.tooth?.respostaCorreta

                    if (resposta == correta) {
                        feedback = "Resposta correta!"
                        score_game += 100
                    } else {
                        feedback = "Resposta incorreta!"

                        if (score_game >= 10) {
                            score_game -= 10
                        } else {
                            score_game = 0
                        }
                    }

                    respondida = true
                },
                habilitado = !carregando && questao != null
            )
        }
        else {

            feedback?.let {
                Text_SubTitle_Style(it)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Próxima questãoo
            if (rounds_current < rounds) {

                Button(
                    onClick = {
                        scope.launch {
                            carregarNovaQuestao()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 55.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BackgroundColors
                    )
                ) {
                    Text_SubTitle_Style("Próxima questão")
                }

            } else {

                // Finalização do quiz
                Text_SubTitle_Style("Quiz finalizado!")

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        onNavigate("QuizHomeScreen")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 55.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BackgroundColors
                    )
                ) {
                    Text_SubTitle_Style("Voltar para a página inicial")
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
fun Quiz_QuickScreen(
    onNavigate: (String) -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Header()

        SessionTitle(
            title = "Quiz Rápido",
            onBackClick = {
                onNavigate("Quiz_HomeScreen")
            }
        )

        Game(
            modifier = Modifier.weight(1f),
            onNavigate = onNavigate
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Quiz_QuickScreenPreview() {

    Quiz_QuickScreen(
        onNavigate = {}
    )
}