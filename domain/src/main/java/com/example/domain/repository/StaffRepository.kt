package com.example.domain.repository

import com.example.domain.models.Staff
import com.example.domain.models.Person

interface StaffRepository {
    suspend fun getStaffById(id: Int) : List<Staff>

    suspend fun getPersonById(id: Int) : Result<Person>
}