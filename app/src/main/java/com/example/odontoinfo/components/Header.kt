package com.example.odontoinfo.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.draw.shadow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.tooling.preview.Preview
import com.example.odontoinfo.R
import com.example.odontoinfo.ui.theme.BackgroundColors

@Composable
fun Header() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)

            .shadow(elevation = 3.dp)
            .background(BackgroundColors),
        contentAlignment = Alignment.CenterStart
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Absolute.Left,
            modifier = Modifier.padding(start = 15.dp)
        ) {

            Image(
                painter = painterResource(R.drawable.icon_dente_branco_azul),
                contentDescription = "Logo OdontoInfo",
                modifier = Modifier.size(38.dp)
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text_Title_Style(
                text_Title = androidx.compose.ui.res.stringResource(R.string.app_name)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HeaderPreview() {
    Header()
}