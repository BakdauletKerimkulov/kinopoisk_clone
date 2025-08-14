package com.example.ui_home.utils


sealed class MovieError : Exception() {
    object NetworkError : MovieError() {
        @Suppress("unused")
        private fun readResolve(): Any = NetworkError
    }

    object ServerError : MovieError() {
        @Suppress("unused")
        private fun readResolve(): Any = ServerError
    }

    data class CustomError(override val message: String) : MovieError()
}