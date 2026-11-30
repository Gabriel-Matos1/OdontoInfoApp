package com.example.odontoinfo.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.odontoinfo.components.Header
import com.example.odontoinfo.components.MenuItemsContainer
import com.example.odontoinfo.models.ItemMenu
import androidx.compose.foundation.layout.fillMaxSize
import com.example.odontoinfo.components.SessionTitle

@Composable
fun Book_HomeScreen(
    onNavigate: (String) -> Unit
) {
    val buttonList = listOf(
        ItemMenu(
            "Classificação CDAS",
            "Book_InformationScreen"
        ),
        ItemMenu(
            "Biblioteca",
            "Book_BibliotecaScreen"
        )
    )

    Column (modifier = Modifier.fillMaxSize()) {
        Header()
        SessionTitle(
            title = "Informações",
            onBackClick = {
                onNavigate("HomeScreen")
            }
        )
        MenuItemsContainer(
            itens = buttonList,
            onNavigate = onNavigate
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Book_HomeScreenPreview() {
    Book_HomeScreen(
        onNavigate = {}
    )
}