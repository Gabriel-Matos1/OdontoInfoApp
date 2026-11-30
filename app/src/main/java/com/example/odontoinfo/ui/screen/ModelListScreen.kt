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
fun ModelListScreen(
    onNavigate: (String) -> Unit
) {
    val buttonList = listOf(
        ItemMenu(
            "Cranio",
            "ModelSkulScreen"
        ),
        ItemMenu(
            "Arcada dentária Completa",
            "ModelArcCompleteScreen"
        ),
        ItemMenu(
            "Arcada dentária Superior",
            "ModelArcSupScreen"
        ),
        ItemMenu(
            "Arcada dentária Inferior",
            "ModelArcInfScreen"
        ),
        ItemMenu(
            "Dentes",
            "EmConstrucaoScreen"
        )
    )

    Column (modifier = Modifier.fillMaxSize()) {
        Header()
        SessionTitle(
            title = "Modelos 3D",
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
fun ModelListScreenPreview() {
    ModelListScreen(
        onNavigate = {}
    )
}