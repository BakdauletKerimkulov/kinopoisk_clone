package com.example.domain.usecase

import com.example.domain.repository.StaffRepository
import javax.inject.Inject

class GetStaffUseCase @Inject constructor(
    private val repository: StaffRepository
) {
    suspend operator fun invoke(id: Int) = repository.getStaffById(id)
}