package com.example.odontoinfo.ui.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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

    var mostrarSplash by remember { mutableStateOf(true) }

    val navController = rememberNavController()

    if (mostrarSplash) {

        Inicial (
            onAnimationFinished = {
                mostrarSplash = false
            }
        )

    } else {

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
                        selected = currentRoute == "Book_HomeScreen",
                        onClick = {
                            navController.navigate("Book_HomeScreen") {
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
                        selected = currentRoute == "Model_ListScreen",
                        onClick = {
                            navController.navigate("Model_ListScreen") {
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
                        selected = currentRoute == "Quiz_HomeScreen",
                        onClick = {
                            navController.navigate("Quiz_HomeScreen") {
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

                    NavigationBarItem(
                        selected = currentRoute == "Profile_HomeScreen",
                        onClick = {
                            navController.navigate("Profile_HomeScreen") {
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.icon_profile),
                                contentDescription = "Profile icon"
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

                composable("HomeScreen") {
                    HomeScreen(
                        onNavigate = { route ->
                            navController.navigate(route)
                        }
                    )
                }

                composable("EmConstrucaoScreen") {
                    EmConstrucaoScreen(
                        onNavigate = { route ->
                            navController.navigate(route)
                        }
                    )
                }

                composable("Model_ListScreen") {
                    Model_ListScreen(
                        onNavigate = { route ->
                            navController.navigate(route)
                        }
                    )
                }

                composable("Model_SkullScreen") {
                    Model_SkullScreen()
                }

                composable("Model_ArcCompleteScreen") {
                    Model_ArcCompleteScreen()
                }

                composable("Model_ArcSupScreen") {
                    Model_ArcSupScreen()
                }

                composable("Model_ArcInfScreen") {
                    Model_ArcInfScreen()
                }

                composable("Book_HomeScreen") {
                    Book_HomeScreen(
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

                composable("Quiz_HomeScreen") {
                    Quiz_HomeScreen(
                        onNavigate = { route ->
                            navController.navigate(route)
                        }
                    )
                }

                composable("Quiz_QuickHomeScreen") {
                    Quiz_QuickScreen(
                        onNavigate = { route ->
                            navController.navigate(route)
                        }
                    )
                }

                composable("Profile_HomeScreen") {
                    Profile_HomeScreen(
                        onNavigate = { route ->
                            navController.navigate(route)
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppNavigatorScreenPreview() {
    AppNavigation()
}