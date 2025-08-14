package com.example.network.apiservice

import com.example.network.models.PersonDto
import com.example.network.models.StaffDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface KinopoiskStaffApi {
    @GET("api/v1/staff")
    suspend fun getStaffById(
        @Query("filmId") id: Int
    ) : Response<List<StaffDto>>

    @GET("api/v1/staff/{id}")
    suspend fun getPersonById(
        @Path("id") id: Int
    ) : Response<PersonDto>
}