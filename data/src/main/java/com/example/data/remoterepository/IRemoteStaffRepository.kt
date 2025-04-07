package com.example.data.remoterepository

import com.example.domain.models.Staff

interface IRemoteStaffRepository {
    suspend fun getStaffById(id: Int): List<Staff>
}