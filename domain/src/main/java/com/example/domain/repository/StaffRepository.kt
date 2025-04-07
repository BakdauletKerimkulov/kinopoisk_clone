package com.example.domain.repository

import com.example.domain.models.Staff

interface StaffRepository {
    suspend fun getStaffById(id: Int) : List<Staff>
}