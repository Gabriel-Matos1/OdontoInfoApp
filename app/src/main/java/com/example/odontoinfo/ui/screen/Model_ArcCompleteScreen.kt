package com.example.odontoinfo.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import com.example.odontoinfo.components.Header

import io.github.sceneview.SceneView
import io.github.sceneview.rememberCameraManipulator
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberModelInstance
import io.github.sceneview.rememberModelLoader

@Composable
fun Model_ArcCompleteScreen() {

    val engine = rememberEngine()
    val modelLoader = rememberModelLoader(engine)

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Header()

        SceneView(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f),

            engine = engine,
            modelLoader = modelLoader,
            cameraManipulator = rememberCameraManipulator()
        ) {

            rememberModelInstance(
                modelLoader,
                "models/arcada_dentaria_completa.glb"
            )?.let { model ->

                ModelNode(
                    modelInstance = model,
                    scaleToUnits = 1.0f
                )
            }
        }
    }
}