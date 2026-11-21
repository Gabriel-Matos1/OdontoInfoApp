package com.example.odontoinfo.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.odontoinfo.ui.theme.Button_Back_Foward_Color

@Composable
fun SessionTitle(
    title: String,
    onBackClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text_SubTitle_Style(title)

        Button_Comeback(
            "Voltar",
            Button_Back_Foward_Color,
            onClickFunction = onBackClick
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SessionTitlePreview() {
    SessionTitle(
        title = "Teste",
        onBackClick = {}
    )
}