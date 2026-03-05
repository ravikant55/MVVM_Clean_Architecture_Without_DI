package com.ravik.myapplication.domain.repository

import com.ravik.myapplication.domain.Model.Employee

interface EmployeeRepository {
    suspend fun getEmployees(): List<Employee>
}