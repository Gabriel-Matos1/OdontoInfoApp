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
fun Model_ListScreen(
    onNavigate: (String) -> Unit
) {
    val buttonList = listOf(
        ItemMenu(
            "Cranio",
            "Model_SkullScreen"
        ),
        ItemMenu(
            "Arcada dentária Completa",
            "Model_ArcCompleteScreen"
        ),
        ItemMenu(
            "Arcada dentária Superior",
            "Model_ArcSupScreen"
        ),
        ItemMenu(
            "Arcada dentária Inferior",
            "Model_ArcInfScreen"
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
    Model_ListScreen(
        onNavigate = {}
    )
}