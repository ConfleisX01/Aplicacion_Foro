package com.example.foro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.foro.classes.Route
import com.example.foro.screens.ForumsScreen
import com.example.foro.screens.HomeScreen
import com.example.foro.screens.InformationScreen
import com.example.foro.ui.theme.ForoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            ForoTheme {
                Scaffold (
                    bottomBar = {
                        NavigationTab(modifier = Modifier.padding(2.dp), navController)
                    }
                ) { paddingValues ->
                    AppNavigation(navController, modifier = Modifier.padding(paddingValues))
                }
            }
        }
    }
}

@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier) {
    NavHost(navController = navController, startDestination = Route.Home.route, modifier = Modifier.padding(top = 20.dp)) {
        composable (Route.Home.route) {
            HomeScreen()
        }

        composable (Route.Forums.route) {
            ForumsScreen()
        }

        composable (Route.Information.route) {
            InformationScreen()
        }
    }
}

@Composable
fun NavigationTab(modifier: Modifier = Modifier, navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    NavigationBar(modifier) {
        NavigationBarItem(
            selected = currentDestination == Route.Home.route,
            onClick = {
                if (currentDestination != Route.Home.route) {
                    navController.navigate(Route.Home.route) {
                        // Evita múltiples copias de la misma ruta en el back stack
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            },
            icon = {
                Route.Home.icon?.let {
                    Icon(it, contentDescription = "Home")
                }
            },
            label = { Text(Route.Home.name) }
        )

        NavigationBarItem(
            selected = currentDestination == Route.Forums.route,
            onClick = {
                if (currentDestination != Route.Forums.route) {
                    navController.navigate(Route.Forums.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            },
            icon = {
                Route.Forums.icon?.let {
                    Icon(it, contentDescription = "Forums")
                }
            },
            label = { Text(Route.Forums.name) }
        )

        NavigationBarItem(
            selected = currentDestination == Route.Information.route,
            onClick = {
                if (currentDestination != Route.Information.route) {
                    navController.navigate(Route.Information.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            },
            icon = {
                Route.Information.icon?.let {
                    Icon(it, contentDescription = "Information")
                }
            },
            label = { Text(Route.Information.name) }
        )
    }
}