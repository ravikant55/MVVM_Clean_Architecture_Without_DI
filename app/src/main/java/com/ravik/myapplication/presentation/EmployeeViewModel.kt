package com.ravik.myapplication.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ravik.myapplication.domain.model.Employee
import com.ravik.myapplication.domain.usecase.GetEmployeesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class EmployeeViewModel(
    private val getEmployeesUseCase: GetEmployeesUseCase
) : ViewModel() {

    private val _employees = MutableStateFlow<List<Employee>>(emptyList())
    val employees: StateFlow<List<Employee>> = _employees

    init {
        loadEmployees()
    }

    private fun loadEmployees() {
        viewModelScope.launch {
            _employees.value = getEmployeesUseCase()
        }
    }
}