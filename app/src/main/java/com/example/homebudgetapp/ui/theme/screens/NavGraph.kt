package com.example.homebudgetapp.ui.theme.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homebudgetapp.BudgetViewModel.BudgetViewModel

@Composable
fun NavGraph(viewModel: BudgetViewModel) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "list") {
        composable("list") { ExpenseListScreen(viewModel, navController) }
        composable("add") { AddExpenseScreen(viewModel, navController) }
        composable("edit/{id}") {
            val id = it.arguments?.getString("id")!!.toInt()
            AddExpenseScreen(viewModel, navController, id)
        }
    }
}