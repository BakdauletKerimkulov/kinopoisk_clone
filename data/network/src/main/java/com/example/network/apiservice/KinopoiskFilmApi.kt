package com.example.network.apiservice

import com.example.network.models.ImageResponseDto
import com.example.network.models.MovieDetailsDto
import com.example.network.models.MovieResponseDto
import com.example.network.models.SeasonResponseDto
import com.example.network.models.SimilarResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

private const val VERSION = "api/v2.2/films"

interface KinopoiskFilmApi {

    @GET("$VERSION/{id}")
    suspend fun getMovieById(
        @Path("id") id: Int
    ) : Response<MovieDetailsDto>

    @GET("$VERSION/{id}/similars")
    suspend fun getSimilarMovies(
        @Path("id") id: Int
    ) : Response<SimilarResponseDto>

    @GET("$VERSION/collections")
    suspend fun getCollections(
        @Query("type") type: String,
        @Query("page") page: Int = 1
    ) : Response<MovieResponseDto>

    @GET("$VERSION/premieres")
    suspend fun getPremieres(
        @Query("year") year: Int,
        @Query("month") month: String
    ) : Response<MovieResponseDto>

    @GET("api/v2.2/films")
    suspend fun getMoviesByFilters(
        @Query("countries") countries: Int? = null,
        @Query("genres") genres: Int? = null,
        @Query("order") order: String = "RATING",
        @Query("type") type: String = "ALL",
        @Query("ratingFrom") ratingFrom: Double = 0.0,
        @Query("ratingTo") ratingTo: Double = 10.0,
        @Query("yearFrom") yearFrom: Int = 1000,
        @Query("yearTo") yearTo: Int = 3000,
        @Query("imdbId") imdbId: String? = null,
        @Query("keyword") keyword: String? = null,
        @Query("page") page: Int
    ) : Response<MovieResponseDto>

    @GET("$VERSION/{id}/seasons")
    suspend fun getSeasons(
        @Path("id") id: Int
    ) : Response<SeasonResponseDto>

    @GET("$VERSION/{id}/images")
    suspend fun getImages(
        @Path("id") id: Int,
        @Query("type") type: String,
        @Query("page") page: Int = 1
    ) : Response<ImageResponseDto>
}

