package com.example.data.repository

import android.content.Context
import com.example.domain.repository.PreferencesRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class PreferencesRepositoryImpl @Inject constructor(
    @ApplicationContext context: Context
) : PreferencesRepository {
    private val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    override fun isOnboardingShown() : Boolean {
        return sharedPreferences.getBoolean(KEY_ONBOARDING_SHOWN, false)
    }

    override fun setOnboardingShown() {
        with(sharedPreferences.edit()) {
            putBoolean(KEY_ONBOARDING_SHOWN, true)
            apply()
        }
    }

    companion object {
        private const val PREF_NAME = "MyPrefs"
        private const val KEY_ONBOARDING_SHOWN = "isOnboardingShown"
    }
}