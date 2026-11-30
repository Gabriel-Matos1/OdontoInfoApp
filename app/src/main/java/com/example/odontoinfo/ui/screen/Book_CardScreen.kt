package com.example.odontoinfo.ui.screen


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.odontoinfo.components.Card

import com.example.odontoinfo.components.Header
import com.example.odontoinfo.ui.theme.CinzaClaro
import com.example.odontoinfo.ui.theme.Verde
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.odontoinfo.R
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.navigation.Navigator
import com.example.odontoinfo.components.Button_Comeback
import com.example.odontoinfo.components.Button_Foward
import com.example.odontoinfo.components.SessionTitle
import com.example.odontoinfo.ui.theme.Button_Back_Foward_Color


@Composable
fun Carrosel_Cards() {

    BoxWithConstraints(
        modifier = Modifier.fillMaxWidth()
    ) {
        val larguraCard = 280.dp
        val paddingLateral = ((maxWidth - larguraCard) / 2).coerceAtLeast(0.dp)

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = paddingLateral)
        ) {

            item {
                Card(
                    Text_card = stringResource(R.string.icdas_carie_0),
                    Color_Card = Color(0xFF4CAF50),
                    Title_Card = "0 - Saudável"
                )
            }

            item {
                Card(
                    Text_card = stringResource(R.string.icdas_carie_1),
                    Color_Card = Color(0xFFFFD600),
                    Title_Card = "1 - Alteração Inicial"
                )
            }

            item {
                Card(
                    Text_card = stringResource(R.string.icdas_carie_2),
                    Color_Card = Color(0xFFFFB300),
                    Title_Card = "2 - Alteração Distinta"
                )
            }

            item {
                Card(
                    Text_card = stringResource(R.string.icdas_carie_3),
                    Color_Card = Color(0xFFFF8F00),
                    Title_Card = "3 - Ruptura Localizada"
                )
            }

            item {
                Card(
                    Text_card = stringResource(R.string.icdas_carie_4),
                    Color_Card = Color(0xFFFF7043),
                    Title_Card = "4 - Sombra de Dentina"
                )
            }

            item {
                Card(
                    Text_card = stringResource(R.string.icdas_carie_5),
                    Color_Card = Color(0xFFE53935),
                    Title_Card = "5 - Cavidade"
                )
            }

            item {
                Card(
                    Text_card = stringResource(R.string.icdas_carie_6),
                    Color_Card = Color(0xFFB71C1C),
                    Title_Card = "6 - Cavidade Extensa"
                )
            }
        }
    }
}
@Composable
fun Book_CardScreen(
    onClickMenuInformation: () -> Unit,
    onNavigate: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Header()

        SessionTitle(
            title = "ICDAS",
            onBackClick = {
                onNavigate("Book_InformationScreen")
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Classificação Visual de Cárie",
            style = MaterialTheme.typography.titleLarge,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Deslize para explorar os códigos ICDAS",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        Carrosel_Cards()

        Spacer(modifier = Modifier.height(24.dp))

        Button_Foward(
            "Informações Unificadas",
            Button_Back_Foward_Color,
            onClickFunction = {
                onNavigate("Book_TabelaIcdasScreen")
            }
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}
@Preview(showBackground = true, widthDp = 280, heightDp = 400)
@Composable
fun Book_CardScreenPreview() {
    Book_CardScreen(
        onClickMenuInformation = {},
        onNavigate = {}
    )
}