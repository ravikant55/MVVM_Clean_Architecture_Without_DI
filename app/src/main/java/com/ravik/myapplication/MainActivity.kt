package com.ravik.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ravik.myapplication.data.repository.EmployeeRepositoryImpl
import com.ravik.myapplication.data.source.EmployeeDataSource
import com.ravik.myapplication.domain.usecase.GetEmployeesUseCase
import com.ravik.myapplication.presentation.EmployeeScreen
import com.ravik.myapplication.presentation.EmployeeViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Manual Dependency Injection
        val dataSource = EmployeeDataSource()
        val repository = EmployeeRepositoryImpl(dataSource)
        val useCase = GetEmployeesUseCase(repository)
        val viewModel = EmployeeViewModel(useCase)

        setContent {
            EmployeeScreen(viewModel)
        }
    }
}