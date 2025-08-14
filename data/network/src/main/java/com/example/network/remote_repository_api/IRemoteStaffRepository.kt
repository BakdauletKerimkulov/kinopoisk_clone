package com.example.network.remote_repository_api

import com.example.network.models.PersonDto
import com.example.network.models.StaffDto

interface IRemoteStaffRepository {
    suspend fun getStaffById(id: Int): List<StaffDto>

    suspend fun getPersonById(id: Int): Result<PersonDto>
}