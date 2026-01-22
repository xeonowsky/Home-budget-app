package com.example.homebudgetapp.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.homebudgetapp.BudgetViewModel.BudgetViewModel
import com.example.homebudgetapp.R
import com.example.homebudgetapp.data.Expenses

@Composable
fun ExpenseListScreen(viewModel: BudgetViewModel, navController: NavController) {
    val expenses by viewModel.expenses.collectAsState()
    val sum = expenses.sumOf { it.amount }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.total_balance, sum),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(expenses) { expense ->
                ExpenseItem(
                    expense = expense,
                    onDeleteClick = { viewModel.deleteExpense(expense) },
                    onEditClick = {
                        navController.navigate("edit/${expense.id}")
                    }
                )
            }

        }

        Button(
            onClick = { navController.navigate("add") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text(stringResource(R.string.button_add))
        }
    }
}

@Composable
fun ExpenseItem(
    expense: Expenses,
    onDeleteClick: () -> Unit,
    onEditClick: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = expense.name,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "${"%.2f".format(expense.amount)} PLN",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Row {
                Text(
                    text = "✏️",
                    modifier = Modifier
                        .clickable { onEditClick() }
                        .padding(end = 12.dp)
                )
                Text(
                    text = "🗑️",
                    modifier = Modifier
                        .clickable { onDeleteClick() }
                )
            }
        }

        HorizontalDivider(
            thickness = 0.5.dp,
            color = MaterialTheme.colorScheme.outlineVariant
        )
    }
}