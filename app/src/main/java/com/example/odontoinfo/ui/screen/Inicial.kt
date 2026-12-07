package com.example.odontoinfo.ui.screen

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.odontoinfo.R
import com.example.odontoinfo.ui.theme.BackgroundColors
import kotlinx.coroutines.delay

@Composable
fun Inicial(
    onAnimationFinished: () -> Unit
) {

    val alpha = remember { Animatable(0f) }
    val scale = remember { Animatable(0.5f) }

    LaunchedEffect(Unit) {

        alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(1000)
        )

        scale.animateTo(
            targetValue = 1f,
            animationSpec = tween(800)
        )

        delay(1000)

        onAnimationFinished()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColors),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(R.drawable.icon_dente_branco_azul),
            contentDescription = "Logo OdontoInfo",
            modifier = Modifier
                .size(160.dp)
                .scale(scale.value)
                .alpha(alpha.value)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "OdontoInfo",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.alpha(alpha.value)
        )
    }
}

