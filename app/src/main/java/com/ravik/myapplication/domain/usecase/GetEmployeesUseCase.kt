package com.ravik.myapplication.domain.usecase

import com.ravik.myapplication.domain.repository.EmployeeRepository

class GetEmployeesUseCase(
    private val repository: EmployeeRepository
) {
    suspend operator fun invoke() = repository.getEmployees()
}