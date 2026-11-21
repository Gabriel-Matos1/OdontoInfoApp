
package com.example.odontoinfo.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.odontoinfo.R
import com.example.odontoinfo.components.Header
import com.example.odontoinfo.components.SessionTitle

@Composable
fun EmConstrucaoScreen(
    onNavigate: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Header()

        SessionTitle(
            title = "Em construção",
            onBackClick = {
                onNavigate("HomeScreen")
            }
        )

        Image(
            painter = painterResource(id = R.drawable.em_construao),
            contentDescription = "Página em construção",
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .padding(16.dp),
            contentScale = ContentScale.Fit
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EmConstrucaoScreenPreview() {
    EmConstrucaoScreen(onNavigate = {})
}