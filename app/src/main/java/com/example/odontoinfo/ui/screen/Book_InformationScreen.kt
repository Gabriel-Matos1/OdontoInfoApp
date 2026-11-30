package com.example.odontoinfo.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

import com.example.odontoinfo.components.Header
import com.example.odontoinfo.components.MenuItemsContainer
import com.example.odontoinfo.components.SessionTitle
import com.example.odontoinfo.models.ItemMenu

@Composable
fun Book_InformationScreen(
    onBookInformationClick: () -> Unit,
    onNavigate: (String) -> Unit
) {

    val buttonList = listOf(
        ItemMenu(
            "Cards",
            "Book_CardScreen"
        ),
        ItemMenu(
            "Tabelas gerais",
            "Book_TabelaIcdasScreen"
        )
        )

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Header()

        SessionTitle(
            title = "Informações",
            onBackClick = {
                onNavigate("Book_HomeScreen")
            }
        )

        MenuItemsContainer(
            itens = buttonList,
            onNavigate = { route ->
                onNavigate(route)
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Book_InformationScreenPreview() {

    Book_InformationScreen(
        onBookInformationClick = {},
        onNavigate = {}
    )
}