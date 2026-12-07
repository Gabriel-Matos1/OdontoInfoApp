package com.example.odontoinfo.ui.screen

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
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
    onNavigate: (String) -> Unit
) {

    val buttonSession3D = listOf(
        ItemMenu(
            Text_Item = "Conjuntos Completos",
            Route_Item = "Model_ArcCompleteScreen"
        ),
        ItemMenu(
            Text_Item = "Cranio",
            Route_Item = "Model_SkullScreen"
        ),
        ItemMenu(
            Text_Item = "Mais modelos",
            Route_Item = "Model_ListScreen"
        )
    )

    val buttonSessionInformation = listOf(
        ItemMenu(
            Text_Item = "Informação sobre ICDAS",
            Route_Item = "Book_InformationScreen"
        ),
        ItemMenu(
            Text_Item = "Biblioteca",
            Route_Item = "Book_BibliotecaScreen"
        ),
        ItemMenu(
            Text_Item = "Mais informações",
            Route_Item = "Book_HomeScreen"
        )
    )

    val buttonSessionQuiz = listOf(
        ItemMenu(
            Text_Item = "Quiz Rápido",
            Route_Item = "Quiz_QuickHomeScreen"
        ),
        ItemMenu(
            Text_Item = "Mais jogos",
            Route_Item = "Quiz_HomeScreen"
        )
    )

    LazyColumn(
        modifier = Modifier.fillMaxWidth()
    ) {

        item {
            Header()
        }

        item {
            Text_SubTitle_Style(stringResource(R.string.sessao_Quiz))
        }

        item {
            MenuItemsContainer(
                buttonSessionQuiz,
                onNavigate = onNavigate
            )
        }
        item {
            Text_SubTitle_Style(stringResource(R.string.sessao_3D))
        }

        item {
            MenuItemsContainer(
                buttonSession3D,
                onNavigate = onNavigate
            )
        }

        item {
            Text_SubTitle_Style(stringResource(R.string.sessao_Book))
        }

        item {
            MenuItemsContainer(
                buttonSessionInformation,
                onNavigate = onNavigate
            )
        }


    }
}

@Preview(showBackground = true, widthDp = 400)
@Composable
fun HomeScreenPreview() {
    HomeScreen(
        onNavigate = {}
    )
}