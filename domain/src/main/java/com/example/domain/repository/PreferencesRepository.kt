package com.example.domain.repository

interface PreferencesRepository {
    fun isOnboardingShown(): Boolean

    fun setOnboardingShown()
}