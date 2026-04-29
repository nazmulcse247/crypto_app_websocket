package com.iamnazmul.crypto_app_websocket.domain.model

sealed class Resource<T> {
    data class Success<T>(val data: T) : Resource<T>()
    class Loading<T> : Resource<T>()
    data class Error<T>(val message: String) : Resource<T>()
}
