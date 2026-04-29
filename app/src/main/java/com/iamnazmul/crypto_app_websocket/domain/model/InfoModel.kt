package com.iamnazmul.crypto_app_websocket.domain.model

import android.view.Gravity

data class InfoModel(
    val title: String,
    val subTitle: String,
    val gravity: Int = Gravity.START,
) {
    companion object {
        @JvmStatic
        fun create(title: String, subTitle: String, gravity: Int) =
            InfoModel(title, subTitle, gravity)
    }
}