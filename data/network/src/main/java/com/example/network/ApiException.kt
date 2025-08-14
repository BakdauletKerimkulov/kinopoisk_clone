package com.example.network

sealed class ApiException(message: String? = null) : Exception(message) {
    object MovieNotFound : ApiException("Movie not found") {
        @Suppress("unused")
        @JvmStatic
        private fun readResolve(): Any = MovieNotFound
    }

    object RequestLimitExceeded : ApiException("Request limit exceeded") {
        @Suppress("unused")
        @JvmStatic
        private fun readResolve(): Any = RequestLimitExceeded
    }

    data class Generic(val errorMessage: String?, val code: Int) : ApiException(errorMessage)
    data class Network(override val cause: Throwable) : ApiException(cause.message)
}