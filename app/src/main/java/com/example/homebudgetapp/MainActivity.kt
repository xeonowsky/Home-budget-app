package com.example.homebudgetapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.Navigator
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.homebudgetapp.BudgetViewModel.BudgetViewModel
import com.example.homebudgetapp.BudgetViewModel.ExpenseViewModelFactory
import com.example.homebudgetapp.data.ExpenseDatabase




import com.example.homebudgetapp.ui.theme.HomeBudgetAppTheme
import com.example.homebudgetapp.ui.theme.screens.NavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        val db = Room.databaseBuilder(
            applicationContext,
            ExpenseDatabase::class.java,
            "expenses_db"
        ).build()

        val dao = db.expenseDao()
        val factory = ExpenseViewModelFactory(dao)

        setContent {
            HomeBudgetAppTheme {
                val viewModel: BudgetViewModel = viewModel(factory = factory)
                NavGraph(viewModel = viewModel)
            }
        }
    }
}



