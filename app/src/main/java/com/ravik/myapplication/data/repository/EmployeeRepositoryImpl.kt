package com.ravik.myapplication.data.repository

import com.ravik.myapplication.domain.model.Employee
import com.ravik.myapplication.data.source.EmployeeDataSource
import com.ravik.myapplication.domain.repository.EmployeeRepository

class EmployeeRepositoryImpl(
    private val dataSource: EmployeeDataSource
) : EmployeeRepository {

    override suspend fun getEmployees(): List<Employee> {
        return dataSource.fetchEmployees()
    }
}
