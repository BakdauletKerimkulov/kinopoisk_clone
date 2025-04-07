package com.example.data.repository

import com.example.domain.models.Staff
import com.example.domain.repository.StaffRepository
import com.example.data.remoterepository.IRemoteStaffRepository
import javax.inject.Inject

class StaffRepositoryImpl @Inject constructor(
    private val repository: IRemoteStaffRepository
) : StaffRepository {
    override suspend fun getStaffById(id: Int): List<Staff> {
        TODO("Not yet implemented")
    }
}