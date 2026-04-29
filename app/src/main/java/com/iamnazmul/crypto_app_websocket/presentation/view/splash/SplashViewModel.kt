package com.iamnazmul.crypto_app_websocket.presentation.view.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.iamnazmul.crypto_app_websocket.domain.model.State
import com.iamnazmul.crypto_app_websocket.domain.store.CryptoStore
import com.iamnazmul.crypto_app_websocket.presentation.util.AppConstants.ERROR_MSG
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val cryptoStore: CryptoStore
) : ViewModel() {

    private var _state: MutableStateFlow<State> = MutableStateFlow(State.Loading)
    val state: StateFlow<State>
        get() = _state

    init {
        getData()
    }

    fun getData() = viewModelScope.launch {
        try {
            _state.value = State.Loading
            cryptoStore.setCryptos()
            _state.value = State.Success
        } catch (e: Exception) {
            _state.value = State.Error(e.localizedMessage ?: ERROR_MSG)
        }
    }
}