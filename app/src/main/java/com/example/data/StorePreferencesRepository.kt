package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.CartItem
import com.example.model.CurrencyCode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.benzyDataStore: DataStore<Preferences> by preferencesDataStore(name = "benzy_store_prefs")

data class PersistedPrefs(
    val language: AppLanguage = AppLanguage.EN,
    val darkTheme: Boolean = false,
    val currency: CurrencyCode = CurrencyCode.USD,
    val cart: List<CartItem> = emptyList(),
    val wishlistIds: Set<String> = emptySet()
)

class StorePreferencesRepository(private val context: Context) {

    private object Keys {
        val LANG = stringPreferencesKey("kroma_lang_v1")
        val DARK_THEME = booleanPreferencesKey("kroma_dark_v1")
        val CURRENCY = stringPreferencesKey("kroma_curr_v1")
        val CART_JSON = stringPreferencesKey("kroma_cart_v1")
        val WISHLIST = stringSetPreferencesKey("kroma_wishlist_v1")
    }

    val prefsFlow: Flow<PersistedPrefs> = context.benzyDataStore.data.map { prefs ->
        val lang = if (prefs[Keys.LANG] == "km") AppLanguage.KM else AppLanguage.EN
        val dark = prefs[Keys.DARK_THEME] ?: false
        val currency = if (prefs[Keys.CURRENCY] == "KHR") CurrencyCode.KHR else CurrencyCode.USD
        val cart = decodeCart(prefs[Keys.CART_JSON])
        val wishlist = prefs[Keys.WISHLIST] ?: emptySet()
        PersistedPrefs(
            language = lang,
            darkTheme = dark,
            currency = currency,
            cart = cart,
            wishlistIds = wishlist
        )
    }

    suspend fun saveLanguage(language: AppLanguage) {
        context.benzyDataStore.edit { it[Keys.LANG] = language.code }
    }

    suspend fun saveDarkTheme(isDark: Boolean) {
        context.benzyDataStore.edit { it[Keys.DARK_THEME] = isDark }
    }

    suspend fun saveCurrency(currency: CurrencyCode) {
        context.benzyDataStore.edit { it[Keys.CURRENCY] = currency.name }
    }

    suspend fun saveCart(items: List<CartItem>) {
        context.benzyDataStore.edit { it[Keys.CART_JSON] = encodeCart(items) }
    }

    suspend fun saveWishlist(ids: Set<String>) {
        context.benzyDataStore.edit { it[Keys.WISHLIST] = ids }
    }

    private fun encodeCart(items: List<CartItem>): String {
        val arr = JSONArray()
        items.forEach { item ->
            arr.put(
                JSONObject().apply {
                    put("key", item.key)
                    put("productId", item.productId)
                    put("colorName", item.colorName)
                    put("size", item.size)
                    put("qty", item.qty)
                }
            )
        }
        return arr.toString()
    }

    private fun decodeCart(raw: String?): List<CartItem> {
        if (raw.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            val result = mutableListOf<CartItem>()
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val productId = obj.getString("productId")
                val product = CatalogData.products.find { it.id == productId } ?: continue
                result.add(
                    CartItem(
                        key = obj.getString("key"),
                        productId = productId,
                        imageRes = product.imageRes,
                        priceUsd = product.priceUsd,
                        colorName = obj.getString("colorName"),
                        size = obj.getString("size"),
                        qty = obj.getInt("qty").coerceAtLeast(1)
                    )
                )
            }
            result
        } catch (_: Exception) {
            emptyList()
        }
    }
}
