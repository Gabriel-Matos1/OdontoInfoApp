package com.example.odontoinfo.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview

import com.example.odontoinfo.R
import com.example.odontoinfo.components.Header
import com.example.odontoinfo.components.MenuItemsContainer
import com.example.odontoinfo.components.Text_SubTitle_Style
import com.example.odontoinfo.models.ItemMenu

@Composable
fun HomeScreen(
    onHomeClick: () -> Unit,
    onBookClick: () -> Unit,
    onQuizHomeClick: () -> Unit,
    onNavigate: (String) -> Unit
) {

    val buttonSession3D = listOf(
        ItemMenu(
            Text_Item = "Conjuntos Completos",
            Route_Item = "DentalModelScreen"
        ),
        ItemMenu(
            Text_Item = "Dentes Unitários",
            Route_Item = "DentalModelScreen"
        )
    )

    val buttonSessionInformation = listOf(
        ItemMenu(
            Text_Item = "Informação sobre ICDAS",
            Route_Item = "BookScreen"
        ),
        ItemMenu(
            Text_Item = "Informação sobre Cáries Geral",
            Route_Item = "Book_InformationScreen"
        )
    )

    val buttonSessionQuiz = listOf(
        ItemMenu(
            Text_Item = "Quiz Rápido",
            Route_Item = "QuickQuizHomeScreen"
        )
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        Header()

        Text_SubTitle_Style(stringResource(R.string.sessao_3D))
        MenuItemsContainer(buttonSession3D, onNavigate = onNavigate)

        Text_SubTitle_Style(stringResource(R.string.sessao_Book))
        MenuItemsContainer(buttonSessionInformation, onNavigate = onNavigate)

        Text_SubTitle_Style(stringResource(R.string.sessao_Quiz))
        MenuItemsContainer(buttonSessionQuiz, onNavigate = onNavigate)
        Text_SubTitle_Style("\n\n")

    }
}

@Preview(showBackground = true, widthDp = 400)
@Composable
fun HomeScreenPreview() {
    HomeScreen(
        onHomeClick = {},
        onBookClick = {},
        onQuizHomeClick = {},
        onNavigate = {}
    )
}