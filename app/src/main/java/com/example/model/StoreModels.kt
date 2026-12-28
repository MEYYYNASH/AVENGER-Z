package com.example.model

import androidx.annotation.DrawableRes
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToLong

enum class ProductCategory { ALL, HOODIES, SHIRTS }

enum class SortOption { FEATURED, PRICE_ASC, PRICE_DESC, RATING }

enum class AppLanguage(val code: String) { EN("en"), KM("km") }

enum class CurrencyCode { USD, KHR }

enum class PaymentMethod { KHQR, CARD }

data class ProductColor(
    val name: String,
    val hex: Long
)

data class Product(
    val id: String,
    val sku: String,
    val name: String,
    val nameKm: String,
    val category: ProductCategory,
    val priceUsd: Double,
    val compareAtUsd: Double? = null,
    val badge: String? = null,
    val badgeKm: String? = null,
    val gsm: String,
    val fit: String,
    val fitKm: String,
    @DrawableRes val imageRes: Int,
    val description: String,
    val descriptionKm: String,
    val details: List<String>,
    val colors: List<ProductColor>,
    val sizes: List<String> = listOf("S", "M", "L", "XL"),
    val rating: Double,
    val reviews: Int
) {
    fun localizedName(lang: AppLanguage): String = if (lang == AppLanguage.KM) nameKm else name
    fun localizedBadge(lang: AppLanguage): String? = if (lang == AppLanguage.KM) badgeKm else badge
    fun localizedFit(lang: AppLanguage): String = if (lang == AppLanguage.KM) fitKm else fit
    fun localizedDescription(lang: AppLanguage): String = if (lang == AppLanguage.KM) descriptionKm else description
}

data class CartItem(
    val key: String,
    val productId: String,
    @DrawableRes val imageRes: Int,
    val priceUsd: Double,
    val colorName: String,
    val size: String,
    val qty: Int
)

data class PromoCode(
    val code: String,
    val percent: Int,
    val labelEn: String,
    val labelKm: String
) {
    fun label(lang: AppLanguage): String = if (lang == AppLanguage.KM) labelKm else labelEn
}

data class CartTotals(
    val subtotalUsd: Double,
    val discountUsd: Double,
    val shippingUsd: Double,
    val totalUsd: Double,
    val itemCount: Int
)

data class OrderReceipt(
    val orderId: String,
    val methodLabel: String,
    val reference: String,
    val amountFormatted: String,
    val deliverTo: String,
    val phone: String,
    val status: String
)

object MoneyFormatter {
    const val KHR_RATE = 4100.0
    const val FREE_SHIP_THRESHOLD_USD = 30.0
    const val SHIPPING_FEE_USD = 2.0

    fun formatMoney(usd: Double, currency: CurrencyCode): String {
        return if (currency == CurrencyCode.KHR) {
            val riel = ((usd * KHR_RATE) / 100.0).roundToLong() * 100L
            val formatted = NumberFormat.getNumberInstance(Locale.US).format(riel)
            "$formatted ៛"
        } else {
            String.format(Locale.US, "$%.2f", usd)
        }
    }

    fun khrIntegerString(usd: Double): String {
        val riel = ((usd * KHR_RATE) / 100.0).roundToLong() * 100L
        return riel.toString()
    }
}
