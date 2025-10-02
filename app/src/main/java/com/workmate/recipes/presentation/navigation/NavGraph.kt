package com.workmate.recipes.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.workmate.recipes.presentation.screens.details.DetailsScreen
import com.workmate.recipes.presentation.screens.home.HomeScreen

sealed interface Dest {
    data object Home {
        const val route = "home"
    }

    data object Details {
        const val route = "details/{id}"
    }
}

@Composable
fun AppNavHost() {
    val nav = rememberNavController()
    NavHost(nav, startDestination = Dest.Home.route) {
        composable(Dest.Home.route) {
            HomeScreen(onOpenDetails = { id -> nav.navigate("details/$id") })
        }
        composable(
            route = Dest.Details.route,
            arguments = listOf(navArgument("id") { type = NavType.LongType })
        ) {
            val id = it.arguments?.getLong("id")!!
            DetailsScreen(id = id, onBack = { nav.popBackStack() })
        }
    }
}
