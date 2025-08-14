package com.example.network.remote_repository_impl

import android.util.Log
import com.example.network.apiservice.KinopoiskStaffApi
import com.example.network.models.PersonDto
import com.example.network.models.StaffDto
import com.example.network.remote_repository_api.IRemoteStaffRepository
import javax.inject.Inject

class RemoteStaffRepositoryImpl @Inject constructor(
    private val api: KinopoiskStaffApi
) : IRemoteStaffRepository {
    override suspend fun getStaffById(id: Int): List<StaffDto> {
        return try {
            val response = api.getStaffById(id)
            if (response.isSuccessful) {
                response.body() ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            Log.d("RemoteStaffRepositoryImpl", "getStaffById: ${e.message}")
            emptyList()
        }
    }

    override suspend fun getPersonById(id: Int): Result<PersonDto> = runCatching {
        val response = api.getPersonById(id)
        if (response.isSuccessful) {
            response.body()?.let { person ->
                return@runCatching person
            } ?: throw when(response.code()) {
                404 -> Exception("Person not found")
                else -> Exception("Error ${response.code()}: ${response.message()}")
            }
        } else {
            throw Exception("Error ${response.code()}: ${response.message()}")
        }
    }
}