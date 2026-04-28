package com.ravik.myapplication.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ravik.myapplication.domain.model.Employee

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeScreen(viewModel: EmployeeViewModel) {

    val employees by viewModel.employees.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Employee List") }
            )
        }
    ) { padding ->

        LazyColumn(
            contentPadding = padding,
            modifier = Modifier.padding(8.dp)
        ) {
            items(employees) { employee ->
                EmployeeItem(employee)
            }
        }
    }
}

@Composable
fun EmployeeItem(employee: Employee) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = employee.name, style = MaterialTheme.typography.titleMedium)
            Text(text = employee.position)
            Text(text = "₹ ${employee.salary}")
        }
    }
}