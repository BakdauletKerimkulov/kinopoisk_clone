package com.example.network.mappers

import com.example.domain.models.Staff
import com.example.network.models.StaffDto

fun StaffDto.toStaff() : Staff {
    return Staff(staffId, nameRu, nameEn, description, posterUrl, professionText, professionKey)
}