package com.example.network.di

import com.example.network.BuildConfig
import com.example.network.apiservice.KinopoiskFilmApi
import com.example.network.apiservice.KinopoiskStaffApi
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideMoshi(): Moshi {
        return Moshi.Builder()
            .add(KotlinJsonAdapterFactory()) // Поддержка Kotlin-классов
            .build()
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY // Логирование запросов и ответов
        }
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor) // Добавляем логирование (можно убрать в релизе)
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("X-API-KEY", BuildConfig.API_KEY)
                    .build()
                chain.proceed(request)
            }
            .build()
    }

    @Singleton
    @Provides
    fun provideRetrofit(moshi: Moshi, okHttpClient: OkHttpClient) : Retrofit {
        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    @Singleton
    @Provides
    fun provideFilmApi(retrofit: Retrofit) : KinopoiskFilmApi {
        return retrofit.create(KinopoiskFilmApi::class.java)
    }

    @Singleton
    @Provides
    fun provideStaffApi(retrofit: Retrofit) : KinopoiskStaffApi {
        return retrofit.create(KinopoiskStaffApi::class.java)
    }
}