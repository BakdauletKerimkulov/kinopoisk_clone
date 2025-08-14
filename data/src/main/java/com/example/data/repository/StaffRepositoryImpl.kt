package com.example.data.repository

import com.example.data.mappers.toPerson
import com.example.data.mappers.toStaff
import com.example.domain.models.Staff
import com.example.domain.repository.StaffRepository
import com.example.network.remote_repository_api.IRemoteStaffRepository
import com.example.domain.models.Person
import javax.inject.Inject

class StaffRepositoryImpl @Inject constructor(
    private val repository: IRemoteStaffRepository
) : StaffRepository {
    override suspend fun getStaffById(id: Int): List<Staff> {
        return repository.getStaffById(id).map { staffDto -> staffDto.toStaff() }
    }

    override suspend fun getPersonById(id: Int): Result<Person> {
        return repository.getPersonById(id).map { personDto -> personDto.toPerson() }
    }
}