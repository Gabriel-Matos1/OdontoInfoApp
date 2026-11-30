package com.example.odontoinfo.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import com.example.odontoinfo.models.ItemMenu
import com.example.odontoinfo.ui.theme.CinzaMuitoClaro
import com.example.odontoinfo.ui.theme.DetailsColors
import com.example.odontoinfo.ui.theme.ScreenColors

@Composable
fun MenuItemsContainer(
    itens: List<ItemMenu>,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(color = ScreenColors)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        itens.forEach { itemMenu ->
            Button(
                onClick = {
                    onNavigate(itemMenu.Route_Item)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .background(color = CinzaMuitoClaro),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                ),
                border = BorderStroke(1.dp, DetailsColors)
            ) {
                Text(text = itemMenu.Text_Item)
            }
        }
    }
}

@Preview(
    name = "Menu - Celular",
    showBackground = true,
    widthDp = 200,
    heightDp = 400
)
@Composable
fun MenuItensContainerPreview() {
    val itensPreview = listOf(
        ItemMenu(
            Text_Item = "Página 3D",
            Route_Item = "Home3D"
        ),
        ItemMenu(
            Text_Item = "Informações",
            Route_Item = "ExplorarScreen"
        ),
        ItemMenu(
            Text_Item = "Quiz",
            Route_Item = "QuizHomeScreen"
        )
    )

    MenuItemsContainer(
        itens = itensPreview,
        onNavigate = {}
    )
}