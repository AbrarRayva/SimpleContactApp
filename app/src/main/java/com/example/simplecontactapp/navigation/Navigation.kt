package com.example.simplecontactapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.simplecontactapp.ui.screens.AddContactScreen
import com.example.simplecontactapp.ui.screens.DetailScreen
import com.example.simplecontactapp.ui.screens.ListScreen
import com.example.simplecontactapp.ui.screens.ProfileScreen

@Composable
fun Navigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = NavRoute.List.route,
        modifier = modifier
    ) {
        composable(NavRoute.List.route) {
            ListScreen(navController)
        }
        composable(
            route = "${NavRoute.Detail.route}/{${NavRoute.Detail.CONTACT_ID}}",
            arguments = listOf(
                navArgument(NavRoute.Detail.CONTACT_ID) { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getInt(NavRoute.Detail.CONTACT_ID) ?: 0
            DetailScreen(navController, contactId)
        }
        composable(NavRoute.Add.route) {
            AddContactScreen(navController)
        }
        composable(NavRoute.Profile.route) {
            ProfileScreen(navController)
        }
    }
}
