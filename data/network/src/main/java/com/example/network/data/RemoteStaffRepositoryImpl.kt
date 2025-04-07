package com.example.network.data

import android.util.Log
import com.example.network.apiservice.KinopoiskStaffApi
import com.example.data.remoterepository.IRemoteStaffRepository
import com.example.domain.models.Staff
import com.example.network.mappers.toStaff
import javax.inject.Inject

class RemoteStaffRepositoryImpl @Inject constructor(
    private val api: KinopoiskStaffApi
) : IRemoteStaffRepository {
    override suspend fun getStaffById(id: Int): List<Staff> {
        return try {
            val response = api.getStaffById(id)
            if (response.isSuccessful) {
                response.body()?.map { it.toStaff() } ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            Log.d("RemoteStaffRepositoryImpl", "getStaffById: ${e.message}")
            emptyList()
        }
    }
}