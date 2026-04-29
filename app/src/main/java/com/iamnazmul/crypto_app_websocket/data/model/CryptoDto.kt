package com.iamnazmul.crypto_app_websocket.data.model

import com.iamnazmul.crypto_app_websocket.domain.model.CryptoModel
import com.iamnazmul.crypto_app_websocket.presentation.util.AppConstants.CURRENCY_UI
import com.google.gson.annotations.SerializedName

data class CryptoDto(
    val id: String,
    val symbol: String,
    val name: String,
    val image: String,
    val ath: Double,
    val atl: Double,
    val roi: RoiDto,

    @SerializedName("ath_change_percentage")
    val athChangePercentage: Double,

    @SerializedName("ath_date")
    val athDate: String,

    @SerializedName("atl_change_percentage")
    val atlChangePercentage: Double,

    @SerializedName("atl_date")
    val atlDate: String,

    @SerializedName("circulating_supply")
    val circulatingSupply: Double,

    @SerializedName("current_price")
    val currentPrice: Double,

    @SerializedName("fully_diluted_valuation")
    val fullyDilutedValuation: Double,

    @SerializedName("high_24h")
    val high24h: Double,

    @SerializedName("last_updated")
    val lastUpdated: String,

    @SerializedName("low_24h")
    val low24h: Double,

    @SerializedName("market_cap")
    val marketCap: Double,

    @SerializedName("market_cap_change_24h")
    val marketCapChange24h: Double,

    @SerializedName("market_cap_change_percentage_24h")
    val marketCapChangePercentage24h: Double,

    @SerializedName("market_cap_rank")
    val marketCapRank: Double,

    @SerializedName("max_supply")
    val maxSupply: Double,

    @SerializedName("price_change_24h")
    val priceChange24h: Double,

    @SerializedName("price_change_percentage_24h")
    val priceChangePercentage24h: Double,

    @SerializedName("total_supply")
    val totalSupply: Double,

    @SerializedName("total_volume")
    val totalVolume: Double
)

fun ArrayList<CryptoDto>.toCryptoModelList(): ArrayList<CryptoModel> {
    return ArrayList(this.filter { it.symbol.uppercase() != CURRENCY_UI.uppercase() }
        .map { cryptoDto -> cryptoDto.toCryptoModel() }.toList())
}

fun CryptoDto.toCryptoModel(): CryptoModel {
    return CryptoModel(
        id = this.id,
        symbol = this.symbol,
        symbolWithCurrency = "${symbol.uppercase()}/${CURRENCY_UI.uppercase()}",
        socketSymbol = "${symbol.lowercase()}${CURRENCY_UI.lowercase()}",
        name = this.name,
        image = this.image,
        price = this.currentPrice.toString(),
        change = this.priceChange24h.toString(),
        changePercentage = this.priceChangePercentage24h.toString(),
        high = this.high24h.toString(),
        low = this.low24h.toString(),
        volume = this.totalVolume.toString(),
        marketCap = this.marketCap.toString()
    )
}
