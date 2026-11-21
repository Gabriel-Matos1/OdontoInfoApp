package com.example.odontoinfo.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.odontoinfo.components.Header
import com.example.odontoinfo.components.MenuItemsContainer
import com.example.odontoinfo.components.SessionTitle
import com.example.odontoinfo.components.Text_SubTitle_Style
import com.example.odontoinfo.models.ItemMenu

@Composable
fun QuizHomeScreen(
    onNavigate: (String) -> Unit
) {

    val buttonList = listOf(
        ItemMenu("Quiz rápido", "QuickQuizHomeScreen"),
        ItemMenu("Ranking Tentativas", "EmConstrucaoScreen")
    )

    Column {
        Header()
        SessionTitle(title = "Quiz", onBackClick = {onNavigate("HomeScreen") })

        MenuItemsContainer(
            itens = buttonList,
            onNavigate = onNavigate
        )
    }
}

@Preview(showBackground = true)
@Composable
fun QuizHomeScreenPreview() {
    QuizHomeScreen(
        onNavigate = {}
    )
}