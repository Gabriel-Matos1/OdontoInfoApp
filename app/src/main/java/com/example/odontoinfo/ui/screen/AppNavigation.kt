package com.example.odontoinfo.ui.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

import com.example.odontoinfo.R
import com.example.odontoinfo.ui.theme.Branco

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        containerColor = Branco,

        bottomBar = {
            NavigationBar {

                NavigationBarItem(
                    selected = currentRoute == "HomeScreen",
                    onClick = {
                        navController.navigate("HomeScreen") {
                            popUpTo("HomeScreen") {
                                inclusive = false
                            }
                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.icon_home),
                            contentDescription = "Home"
                        )
                    }
                )

                NavigationBarItem(
                    selected = currentRoute == "BookScreen",
                    onClick = {
                        navController.navigate("BookScreen") {
                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.icon_book),
                            contentDescription = "Informações"
                        )
                    }
                )

                NavigationBarItem(
                    selected = currentRoute == "ModelListScreen",
                    onClick = {
                        navController.navigate("ModelListScreen") {
                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.icon_3d),
                            contentDescription = "Modelos 3D"
                        )
                    }
                )

                NavigationBarItem(
                    selected = currentRoute == "QuizHomeScreen",
                    onClick = {
                        navController.navigate("QuizHomeScreen") {
                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.icon_game),
                            contentDescription = "Quiz"
                        )
                    }
                )
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "HomeScreen",
            modifier = Modifier.padding(innerPadding)
        ) {

            // Home
            composable("HomeScreen") {
                HomeScreen(
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }

            // Em construção
            composable("EmConstrucaoScreen") {
                EmConstrucaoScreen(
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }

            // Modelos 3D
            composable("ModelListScreen") {
                ModelListScreen(
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }

            composable("ModelSkulScreen") {
                ModelSkulScreen()
            }

            composable("ModelArcCompleteScreen") {
                ModelArcCompleteScreen()
            }

            composable("ModelArcSupScreen") {
                ModelArcSupScreen()
            }

            composable("ModelArcInfScreen") {
                ModelArcInfScreen()
            }

            // Informações
            composable("BookScreen") {
                BookScreen(
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }

            composable("Book_InformationScreen") {
                Book_InformationScreen(
                    onBookInformationClick = {
                        navController.navigate("Book_InformationScreen")
                    },
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }

            composable("Book_CardScreen") {
                Book_CardScreen(
                    onClickMenuInformation = {
                        navController.navigate("Book_InformationScreen")
                    },
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }

            composable("Book_TabelaIcdasScreen") {
                Book_TabelaIcdasScreen(
                    OnClickBackInformation = {
                        navController.navigate("Book_InformationScreen")
                    },
                    onClickNextCards = {
                        navController.navigate("Book_CardScreen")
                    }
                )
            }

            composable("Book_BibliotecaScreen") {
                Book_BibliotecaScreen(
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }

            composable("QuizHomeScreen") {
                QuizHomeScreen(
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }

            composable("QuickQuizHomeScreen") {
                QuickQuizScreen(
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }
        }
    }
}

