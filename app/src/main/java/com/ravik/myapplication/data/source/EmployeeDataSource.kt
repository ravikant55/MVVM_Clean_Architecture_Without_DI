package com.ravik.myapplication.data.source

import com.ravik.myapplication.domain.Model.Employee

class EmployeeDataSource {

    suspend fun fetchEmployees(): List<Employee> {
        return listOf(
            Employee(1, "Ravi Kumar", "Android Developer", 60000.0),
            Employee(2, "Anita Sharma", "UI/UX Designer", 55000.0),
            Employee(3, "Mohit Singh", "Backend Developer", 65000.0),
            Employee(4, "Priya Verma", "Project Manager", 80000.0),
            Employee(5, "Amit Patel", "QA Engineer", 50000.0),
            Employee(6, "Sneha Gupta", "HR Manager", 52000.0),
            Employee(7, "Rahul Mehta", "DevOps Engineer", 75000.0),
            Employee(8, "Kavita Joshi", "Business Analyst", 68000.0),
            Employee(9, "Suresh Yadav", "Software Architect", 95000.0),
            Employee(10, "Neha Kapoor", "Product Manager", 90000.0),
            Employee(11, "Arjun Reddy", "Frontend Developer", 62000.0),
            Employee(12, "Pooja Nair", "Data Analyst", 70000.0),
            Employee(13, "Vikas Sharma", "Cybersecurity Engineer", 88000.0),
            Employee(14, "Ritika Singh", "Mobile App Developer", 67000.0),
            Employee(15, "Manish Tiwari", "Cloud Engineer", 92000.0),
            Employee(16, "Shreya Das", "UI Developer", 58000.0),
            Employee(17, "Deepak Chauhan", "System Administrator", 54000.0),
            Employee(18, "Anjali Mishra", "Technical Writer", 48000.0),
            Employee(19, "Rohit Jain", "AI Engineer", 99000.0),
            Employee(20, "Meera Iyer", "Scrum Master", 85000.0)
        )
    }
}