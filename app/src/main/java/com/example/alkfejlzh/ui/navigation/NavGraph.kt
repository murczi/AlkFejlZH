package com.example.alkfejlzh.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.alkfejlzh.di.RetrofitClient
import com.example.alkfejlzh.local.AppDatabase
import com.example.alkfejlzh.repository.TrailRepository
import com.example.alkfejlzh.ui.TrailViewModel
import com.example.alkfejlzh.ui.TrailViewModelFactory
import com.example.alkfejlzh.ui.screens.TrailDetailsScreen
import com.example.alkfejlzh.ui.screens.TrailListScreen

@Composable
fun NavGraph(appDatabase: AppDatabase) {
    val navController = rememberNavController()
    val repository = TrailRepository(RetrofitClient.instance, appDatabase.trailDao())
    val viewModel: TrailViewModel = viewModel(factory = TrailViewModelFactory(repository))

    NavHost(navController = navController, startDestination = "trail_list") {
        composable("trail_list") {
            TrailListScreen(viewModel = viewModel, onTrailClick = { trailId ->
                navController.navigate("trail_detail/$trailId")
            })
        }
        composable(
            route = "trail_detail/{trailId}",
            arguments = listOf(navArgument("trailId") { type = NavType.LongType })
        ) { backStackEntry ->
            val trailId = backStackEntry.arguments?.getLong("trailId")
            trailId?.let {
                TrailDetailsScreen(trailId = it, viewModel = viewModel)
            }
        }
    }
}