package com.iamnazmul.crypto_app_websocket.domain.model

sealed class State {
    data object Success : State()
    data class Error(val message: String) : State()
    data object Loading : State()
}