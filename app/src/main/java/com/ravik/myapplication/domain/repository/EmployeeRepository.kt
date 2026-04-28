package com.ravik.myapplication.domain.repository

import com.ravik.myapplication.domain.model.Employee

interface EmployeeRepository {
    suspend fun getEmployees(): List<Employee>
}