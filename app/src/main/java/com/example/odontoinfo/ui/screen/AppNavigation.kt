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

                // Home
// Home
                NavigationBarItem(
                    selected = currentRoute == "HomeScreen",
                    onClick = {
                        val voltouParaHome = navController.popBackStack(
                            route = "HomeScreen",
                            inclusive = false
                        )

                        if (!voltouParaHome) {
                            navController.navigate("HomeScreen") {
                                launchSingleTop = true
                            }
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
                            contentDescription = "Informações em geraç"
                        )
                    }
                )
                // Explorar
                NavigationBarItem(
                    selected = currentRoute == "DentalModelScreen",
                    onClick = {
                        navController.navigate("DentalModelScreen") {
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

                // Quiz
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

            composable("EmConstrucaoScreen") {
                EmConstrucaoScreen(
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }


            composable("HomeScreen") {
                HomeScreen(
                    onHomeClick = {},
                    onBookClick = { navController.navigate("BookScreen") },
                    onQuizHomeClick = { navController.navigate("QuizHomeScreen") },
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }


            // Modelo 3D
            composable("DentalModelScreen") {
                DentalModelScreen()
            }

            // Livro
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
                TabelaIcdasScreen(
                    OnClickBackInformation = {
                        navController.navigate("Book_InformationScreen")
                    },
                    onClickNextCards = {
                        navController.navigate("Book_CardScreen")
                    }
                )
            }
            // Menu do Quiz
            composable("QuizHomeScreen") {
                QuizHomeScreen(
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }

            // Quiz rápido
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

@Preview(showBackground = true)
@Composable
fun AppNavigationPreview() {
    AppNavigation()
}