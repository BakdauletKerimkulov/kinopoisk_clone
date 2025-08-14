package com.example.local.entity

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromGenreList(value: List<GenreEntity>?) : String {
        return gson.toJson(value)
    }

    @TypeConverter
    fun toGenreList(value: String) : List<GenreEntity> {
        val listType = object : TypeToken<List<GenreEntity>>() {}.type
        return gson.fromJson(value, listType)
    }

    @TypeConverter
    fun fromCountryList(value: List<CountryEntity>?) : String {
        return gson.toJson(value)
    }

    @TypeConverter
    fun toCountryList(value: String) : List<CountryEntity> {
        val listType = object : TypeToken<List<CountryEntity>>() {}.type
        return gson.fromJson(value, listType)
    }
}