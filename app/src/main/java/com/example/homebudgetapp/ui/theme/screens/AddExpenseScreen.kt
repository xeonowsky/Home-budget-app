package com.example.homebudgetapp.ui.theme.screens

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.homebudgetapp.BudgetViewModel.BudgetViewModel
import com.example.homebudgetapp.R
import com.example.homebudgetapp.data.Expenses

@SuppressLint("LocalContextGetResourceValueCall")
@Composable
fun AddExpenseScreen(
    viewModel: BudgetViewModel,
    navController: NavController,
    expenseId: Int? = null
) {
    var title by rememberSaveable { mutableStateOf("") }
    var amount by rememberSaveable { mutableStateOf("") }
    val context = LocalContext.current

    // Jeśli jesteśmy w trybie edycji – ładujemy dane
    LaunchedEffect(expenseId) {
        if (expenseId != null) {
            val expense = viewModel.expenses.value.first { it.id == expenseId }
            title = expense.name
            amount = expense.amount.toString()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TextField(
            value = title,
            onValueChange = { title = it },
            label = { Text(stringResource(R.string.expense_name_hint)) }
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text(stringResource(R.string.amount_hint)) }
        )

        Button(onClick = {
            val amountDouble = amount.toDoubleOrNull()
            if (title.isBlank()) {
                Toast.makeText(
                    context,
                    context.getString(R.string.empty_fields_error),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (amountDouble == null) {
                Toast.makeText(
                    context,
                    context.getString(R.string.error_invalid_amount),
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                if (expenseId == null) {
                    viewModel.addExpense(title, amountDouble)
                    Toast.makeText(context, context.getString(R.string.toast_added), Toast.LENGTH_SHORT).show()
                } else {
                    viewModel.updateExpense(
                        Expenses(expenseId, title, amountDouble)
                    )
                    Toast.makeText(context, context.getString(R.string.toast_updated), Toast.LENGTH_SHORT).show()
                }

                navController.navigate("list")
            }
        }) {
            Text(
                stringResource(
                    if (expenseId == null) R.string.button_add else R.string.button_save
                )
            )
        }
    }
}
