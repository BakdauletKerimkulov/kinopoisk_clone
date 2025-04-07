package com.example.network.apiservice

import com.example.network.models.StaffDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface KinopoiskStaffApi {
    @GET("api/v1/staff/")
    suspend fun getStaffById(
        @Query("id") id: Int
    ) : Response<List<StaffDto>>

}