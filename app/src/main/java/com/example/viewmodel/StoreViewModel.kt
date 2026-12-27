package com.example.viewmodel

import android.app.Application
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CatalogData
import com.example.data.I18n
import com.example.data.PersistedPrefs
import com.example.data.StorePreferencesRepository
import com.example.model.AppLanguage
import com.example.model.CartItem
import com.example.model.CartTotals
import com.example.model.CurrencyCode
import com.example.model.MoneyFormatter
import com.example.model.OrderReceipt
import com.example.model.PaymentMethod
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.model.PromoCode
import com.example.model.SortOption
import com.example.util.KhqrGenerator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.random.Random

data class StoreTransientState(
    val category: ProductCategory = ProductCategory.ALL,
    val sort: SortOption = SortOption.FEATURED,
    val searchQuery: String = "",
    val isSearchOpen: Boolean = false,
    val selectedColorIndices: Map<String, Int> = emptyMap(),
    val promo: PromoCode? = null,
    val promoInput: String = "",
    val quickViewProduct: Product? = null,
    val qvSize: String = "L",
    val qvColorIndex: Int = 0,
    val isCartOpen: Boolean = false,
    val isCheckoutOpen: Boolean = false,
    val paymentMethod: PaymentMethod = PaymentMethod.KHQR,
    val orderBillNo: String = "",
    val khqrSecondsLeft: Int = 180,
    val khqrPayload: String = "",
    val isVerifyingPayment: Boolean = false,
    val receipt: OrderReceipt? = null,
    val shipName: String = "Sokha Dara",
    val shipPhone: String = "+855 12 345 678",
    val shipAddress: String = "No. 18, Street 240, BKK1",
    val shipCity: String = "Phnom Penh",
    val cardHolder: String = "",
    val cardNumber: String = "",
    val cardExpiry: String = "",
    val cardCvv: String = "",
    val cardError: String? = null
)

data class StoreUiState(
    val language: AppLanguage = AppLanguage.EN,
    val darkTheme: Boolean = false,
    val currency: CurrencyCode = CurrencyCode.USD,
    val cart: List<CartItem> = emptyList(),
    val wishlistIds: Set<String> = emptySet(),
    val category: ProductCategory = ProductCategory.ALL,
    val sort: SortOption = SortOption.FEATURED,
    val searchQuery: String = "",
    val isSearchOpen: Boolean = false,
    val selectedColorIndices: Map<String, Int> = emptyMap(),
    val filteredProducts: List<Product> = CatalogData.products,
    val allCount: Int = CatalogData.products.size,
    val hoodiesCount: Int = CatalogData.products.count { it.category == ProductCategory.HOODIES },
    val shirtsCount: Int = CatalogData.products.count { it.category == ProductCategory.SHIRTS },
    val promo: PromoCode? = null,
    val promoInput: String = "",
    val totals: CartTotals = CartTotals(0.0, 0.0, 0.0, 0.0, 0),
    val quickViewProduct: Product? = null,
    val qvSize: String = "L",
    val qvColorIndex: Int = 0,
    val isCartOpen: Boolean = false,
    val isCheckoutOpen: Boolean = false,
    val paymentMethod: PaymentMethod = PaymentMethod.KHQR,
    val orderBillNo: String = "",
    val khqrSecondsLeft: Int = 180,
    val khqrPayload: String = "",
    val promoPreviewKhqrPayload: String = KhqrGenerator.buildKhqrPayload(64.0, CurrencyCode.USD, "AVENGER-PREVIEW"),
    val isVerifyingPayment: Boolean = false,
    val receipt: OrderReceipt? = null,
    val shipName: String = "Sokha Dara",
    val shipPhone: String = "+855 12 345 678",
    val shipAddress: String = "No. 18, Street 240, BKK1",
    val shipCity: String = "Phnom Penh",
    val cardHolder: String = "",
    val cardNumber: String = "",
    val cardExpiry: String = "",
    val cardCvv: String = "",
    val cardError: String? = null
)

class StoreViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = StorePreferencesRepository(application.applicationContext)
    private val transient = MutableStateFlow(StoreTransientState())
    private val _toastEvents = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val toastEvents: SharedFlow<String> = _toastEvents.asSharedFlow()

    private var timerJob: Job? = null

    private val currentPrefs = prefsRepo.prefsFlow.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        PersistedPrefs()
    )

    val uiState: StateFlow<StoreUiState> = combine(currentPrefs, transient) { prefs, tr ->
        val filtered = filterAndSortProducts(tr.category, tr.sort, tr.searchQuery)
        val totals = computeTotals(prefs.cart, tr.promo)
        val payload = if (tr.isCheckoutOpen && tr.receipt == null) {
            KhqrGenerator.buildKhqrPayload(
                totals.totalUsd,
                prefs.currency,
                tr.orderBillNo.ifBlank { "AVG-ORDER" }
            )
        } else {
            tr.khqrPayload
        }

        StoreUiState(
            language = prefs.language,
            darkTheme = prefs.darkTheme,
            currency = prefs.currency,
            cart = prefs.cart,
            wishlistIds = prefs.wishlistIds,
            category = tr.category,
            sort = tr.sort,
            searchQuery = tr.searchQuery,
            isSearchOpen = tr.isSearchOpen,
            selectedColorIndices = tr.selectedColorIndices,
            filteredProducts = filtered,
            allCount = CatalogData.products.size,
            hoodiesCount = CatalogData.products.count { it.category == ProductCategory.HOODIES },
            shirtsCount = CatalogData.products.count { it.category == ProductCategory.SHIRTS },
            promo = tr.promo,
            promoInput = tr.promoInput,
            totals = totals,
            quickViewProduct = tr.quickViewProduct,
            qvSize = tr.qvSize,
            qvColorIndex = tr.qvColorIndex,
            isCartOpen = tr.isCartOpen,
            isCheckoutOpen = tr.isCheckoutOpen,
            paymentMethod = tr.paymentMethod,
            orderBillNo = tr.orderBillNo,
            khqrSecondsLeft = tr.khqrSecondsLeft,
            khqrPayload = payload,
            promoPreviewKhqrPayload = KhqrGenerator.buildKhqrPayload(64.0, prefs.currency, "AVENGER-PREVIEW"),
            isVerifyingPayment = tr.isVerifyingPayment,
            receipt = tr.receipt,
            shipName = tr.shipName,
            shipPhone = tr.shipPhone,
            shipAddress = tr.shipAddress,
            shipCity = tr.shipCity,
            cardHolder = tr.cardHolder,
            cardNumber = tr.cardNumber,
            cardExpiry = tr.cardExpiry,
            cardCvv = tr.cardCvv,
            cardError = tr.cardError
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), StoreUiState())

    private fun strings() = I18n.strings(currentPrefs.value.language)

    private fun emitToast(msg: String) {
        _toastEvents.tryEmit(msg)
    }

    private fun filterAndSortProducts(
        category: ProductCategory,
        sort: SortOption,
        search: String
    ): List<Product> {
        var list = CatalogData.products
        if (category != ProductCategory.ALL) {
            list = list.filter { it.category == category }
        }
        val q = search.trim().lowercase()
        if (q.isNotEmpty()) {
            list = list.filter { p ->
                p.name.lowercase().contains(q) ||
                    p.nameKm.lowercase().contains(q) ||
                    p.category.name.lowercase().contains(q) ||
                    p.gsm.lowercase().contains(q) ||
                    p.description.lowercase().contains(q)
            }
        }
        return when (sort) {
            SortOption.FEATURED -> list
            SortOption.PRICE_ASC -> list.sortedBy { it.priceUsd }
            SortOption.PRICE_DESC -> list.sortedByDescending { it.priceUsd }
            SortOption.RATING -> list.sortedByDescending { it.rating }
        }
    }

    private fun computeTotals(cart: List<CartItem>, promo: PromoCode?): CartTotals {
        val subtotal = cart.sumOf { it.priceUsd * it.qty }
        val discount = if (promo != null) subtotal * (promo.percent / 100.0) else 0.0
        val afterDiscount = (subtotal - discount).coerceAtLeast(0.0)
        val shipping = if (subtotal == 0.0 || subtotal >= MoneyFormatter.FREE_SHIP_THRESHOLD_USD) {
            0.0
        } else {
            MoneyFormatter.SHIPPING_FEE_USD
        }
        val total = afterDiscount + shipping
        val count = cart.sumOf { it.qty }
        return CartTotals(subtotal, discount, shipping, total, count)
    }

    fun toggleTheme() {
        val next = !currentPrefs.value.darkTheme
        viewModelScope.launch {
            prefsRepo.saveDarkTheme(next)
            emitToast(I18n.strings(currentPrefs.value.language).toastTheme(next))
        }
    }

    fun toggleLanguage() {
        val next = if (currentPrefs.value.language == AppLanguage.EN) AppLanguage.KM else AppLanguage.EN
        viewModelScope.launch {
            prefsRepo.saveLanguage(next)
            emitToast(I18n.strings(next).toastLangSwitched)
        }
    }

    fun setCurrency(currency: CurrencyCode) {
        if (currentPrefs.value.currency == currency) return
        viewModelScope.launch {
            prefsRepo.saveCurrency(currency)
            emitToast(strings().toastCurrency(currency.name))
        }
    }

    fun selectCategory(category: ProductCategory) {
        transient.update { it.copy(category = category) }
    }

    fun selectSort(sort: SortOption) {
        transient.update { it.copy(sort = sort) }
    }

    fun toggleSearch() {
        transient.update { it.copy(isSearchOpen = !it.isSearchOpen) }
    }

    fun updateSearchQuery(query: String) {
        transient.update { it.copy(searchQuery = query) }
    }

    fun clearSearch() {
        transient.update { it.copy(searchQuery = "") }
    }

    fun resetFilters() {
        transient.update { it.copy(category = ProductCategory.ALL, searchQuery = "") }
    }

    fun selectProductColor(productId: String, colorIdx: Int) {
        transient.update {
            it.copy(selectedColorIndices = it.selectedColorIndices + (productId to colorIdx))
        }
    }

    fun toggleWishlist(productId: String) {
        val current = currentPrefs.value.wishlistIds
        val added = !current.contains(productId)
        val next = if (added) current + productId else current - productId
        viewModelScope.launch {
            prefsRepo.saveWishlist(next)
            emitToast(if (added) strings().toastSaved else strings().toastUnsaved)
        }
    }

    fun addToCart(product: Product, size: String = "L", colorIdx: Int? = null) {
        val resolvedColorIdx = colorIdx ?: (transient.value.selectedColorIndices[product.id] ?: 0)
        val colorObj = product.colors.getOrElse(resolvedColorIdx) { product.colors.first() }
        val key = "${product.id}_${colorObj.name}_$size"
        val existingList = currentPrefs.value.cart.toMutableList()
        val existingIndex = existingList.indexOfFirst { it.key == key }
        if (existingIndex >= 0) {
            val existing = existingList[existingIndex]
            existingList[existingIndex] = existing.copy(qty = existing.qty + 1)
        } else {
            existingList.add(
                CartItem(
                    key = key,
                    productId = product.id,
                    imageRes = product.imageRes,
                    priceUsd = product.priceUsd,
                    colorName = colorObj.name,
                    size = size,
                    qty = 1
                )
            )
        }
        viewModelScope.launch {
            prefsRepo.saveCart(existingList)
            val s = strings()
            emitToast(s.toastAdded(product.localizedName(currentPrefs.value.language), size))
        }
    }

    fun updateCartQty(key: String, delta: Int) {
        val list = currentPrefs.value.cart.mapNotNull { item ->
            if (item.key != key) item
            else {
                val nextQty = item.qty + delta
                if (nextQty <= 0) null else item.copy(qty = nextQty)
            }
        }
        viewModelScope.launch { prefsRepo.saveCart(list) }
    }

    fun removeCartItem(key: String) {
        val list = currentPrefs.value.cart.filterNot { it.key == key }
        viewModelScope.launch { prefsRepo.saveCart(list) }
    }

    fun updatePromoInput(value: String) {
        transient.update { it.copy(promoInput = value) }
    }

    fun applyPromoCode() {
        val code = transient.value.promoInput.trim().uppercase()
        val match = CatalogData.promoCodes[code]
        if (match != null) {
            transient.update { it.copy(promo = match, promoInput = "") }
            emitToast(strings().toastPromoOk(code))
        } else {
            emitToast(strings().toastPromoBad)
        }
    }

    fun removePromoCode() {
        transient.update { it.copy(promo = null) }
        emitToast(strings().toastPromoRemoved)
    }

    fun openQuickView(product: Product) {
        val colorIdx = transient.value.selectedColorIndices[product.id] ?: 0
        transient.update {
            it.copy(
                quickViewProduct = product,
                qvSize = "L",
                qvColorIndex = colorIdx
            )
        }
    }

    fun closeQuickView() {
        transient.update { it.copy(quickViewProduct = null) }
    }

    fun selectQvSize(size: String) {
        transient.update { it.copy(qvSize = size) }
    }

    fun selectQvColor(index: Int) {
        val p = transient.value.quickViewProduct ?: return
        transient.update {
            it.copy(
                qvColorIndex = index,
                selectedColorIndices = it.selectedColorIndices + (p.id to index)
            )
        }
    }

    fun addQuickViewToCart() {
        val state = transient.value
        val product = state.quickViewProduct ?: return
        addToCart(product, state.qvSize, state.qvColorIndex)
        transient.update { it.copy(quickViewProduct = null, isCartOpen = true) }
    }

    fun openCart() {
        transient.update { it.copy(isCartOpen = true, quickViewProduct = null) }
    }

    fun closeCart() {
        transient.update { it.copy(isCartOpen = false) }
    }

    fun openCheckout(isDemo: Boolean = false) {
        viewModelScope.launch {
            var cart = currentPrefs.value.cart
            if (cart.isEmpty() && isDemo) {
                val heroProduct = CatalogData.products.first()
                val item = CartItem(
                    key = "${heroProduct.id}_${heroProduct.colors.first().name}_L",
                    productId = heroProduct.id,
                    imageRes = heroProduct.imageRes,
                    priceUsd = heroProduct.priceUsd,
                    colorName = heroProduct.colors.first().name,
                    size = "L",
                    qty = 1
                )
                cart = listOf(item)
                prefsRepo.saveCart(cart)
                emitToast(strings().toastAdded(heroProduct.localizedName(currentPrefs.value.language), "L"))
            }
            if (cart.isEmpty()) {
                emitToast(strings().toastAddFirst)
                return@launch
            }

            val billNo = generateBillNo()
            val totals = computeTotals(cart, transient.value.promo)
            val payload = KhqrGenerator.buildKhqrPayload(totals.totalUsd, currentPrefs.value.currency, billNo)
            transient.update {
                it.copy(
                    isCartOpen = false,
                    isCheckoutOpen = true,
                    orderBillNo = billNo,
                    khqrPayload = payload,
                    khqrSecondsLeft = 180,
                    isVerifyingPayment = false,
                    receipt = null,
                    cardError = null
                )
            }
            startKhqrCountdown()
        }
    }

    fun closeCheckout() {
        timerJob?.cancel()
        transient.update {
            it.copy(
                isCheckoutOpen = false,
                isVerifyingPayment = false,
                receipt = null,
                cardError = null
            )
        }
    }

    fun setPaymentMethod(method: PaymentMethod) {
        transient.update { it.copy(paymentMethod = method, cardError = null) }
    }

    fun updateShipping(
        name: String? = null,
        phone: String? = null,
        address: String? = null,
        city: String? = null
    ) {
        transient.update {
            it.copy(
                shipName = name ?: it.shipName,
                shipPhone = phone ?: it.shipPhone,
                shipAddress = address ?: it.shipAddress,
                shipCity = city ?: it.shipCity
            )
        }
    }

    fun updateCardHolder(value: String) {
        transient.update { it.copy(cardHolder = value, cardError = null) }
    }

    fun updateCardNumber(raw: String) {
        val digits = raw.filter { it.isDigit() }.take(16)
        val formatted = digits.chunked(4).joinToString(" ")
        transient.update { it.copy(cardNumber = formatted, cardError = null) }
    }

    fun updateCardExpiry(raw: String) {
        val digits = raw.filter { it.isDigit() }.take(4)
        val formatted = if (digits.length >= 3) "${digits.take(2)}/${digits.drop(2)}" else digits
        transient.update { it.copy(cardExpiry = formatted, cardError = null) }
    }

    fun updateCardCvv(raw: String) {
        val digits = raw.filter { it.isDigit() }.take(4)
        transient.update { it.copy(cardCvv = digits, cardError = null) }
    }

    fun detectCardBrand(number: String): String {
        val d = number.filter { it.isDigit() }
        return when {
            d.startsWith("4") -> "VISA"
            d.length >= 2 && (d.take(2).toIntOrNull() in 51..55 || d.take(2).toIntOrNull() in 22..27) -> "MASTERCARD"
            d.startsWith("34") || d.startsWith("37") -> "AMEX"
            else -> "VISA"
        }
    }

    fun copyKhqrPayload() {
        val payload = uiState.value.khqrPayload
        if (payload.isBlank()) return
        val cm = getApplication<Application>().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        cm.setPrimaryClip(ClipData.newPlainText("AVENGER KHQR", payload))
        emitToast(strings().toastKhqrCopied)
    }

    fun saveKhqrImage() {
        val payload = uiState.value.khqrPayload
        val billNo = transient.value.orderBillNo
        if (payload.isBlank()) return
        viewModelScope.launch {
            val ok = withContext(Dispatchers.IO) {
                KhqrGenerator.saveQrPngToGallery(getApplication(), payload, billNo)
            }
            emitToast(if (ok) strings().toastQrSaved else strings().toastQrSaveFailed)
        }
    }

    fun confirmKhqrPayment() {
        if (transient.value.isVerifyingPayment) return
        transient.update { it.copy(isVerifyingPayment = true) }
        viewModelScope.launch {
            delay(1050L)
            val curr = currentPrefs.value.currency
            val ref = "BK-${Random.nextInt(10000000, 99999999)}"
            completeOrder("Bakong KHQR (${curr.name})", ref)
        }
    }

    fun submitCardPayment() {
        if (transient.value.isVerifyingPayment) return
        val tr = transient.value
        val s = strings()
        val digits = tr.cardNumber.filter { it.isDigit() }
        val expRegex = Regex("""^\d{2}/\d{2}$""")

        val error = when {
            tr.cardHolder.trim().length < 2 -> s.errName
            digits.length < 13 -> s.errNum
            !expRegex.matches(tr.cardExpiry) -> s.errExp
            tr.cardCvv.length < 3 -> s.errCvv
            else -> null
        }

        if (error != null) {
            transient.update { it.copy(cardError = error) }
            return
        }

        transient.update { it.copy(isVerifyingPayment = true, cardError = null) }
        viewModelScope.launch {
            delay(1250L)
            val brand = detectCardBrand(digits)
            val last4 = digits.takeLast(4)
            val authRef = "AUTH-${Random.nextInt(100000, 999999)}"
            completeOrder("$brand •••• $last4", authRef)
        }
    }

    private suspend fun completeOrder(methodLabel: String, ref: String) {
        timerJob?.cancel()
        val tr = transient.value
        val prefs = currentPrefs.value
        val s = I18n.strings(prefs.language)
        val totals = computeTotals(prefs.cart, tr.promo)
        val paidFormatted = MoneyFormatter.formatMoney(totals.totalUsd, prefs.currency)
        val receipt = OrderReceipt(
            orderId = tr.orderBillNo,
            methodLabel = methodLabel,
            reference = ref,
            amountFormatted = paidFormatted,
            deliverTo = "${tr.shipName.trim().ifEmpty { "Customer" }} · ${tr.shipCity}",
            phone = tr.shipPhone.trim().ifEmpty { "—" },
            status = s.recPreparing
        )

        prefsRepo.saveCart(emptyList())
        transient.update {
            it.copy(
                isVerifyingPayment = false,
                promo = null,
                receipt = receipt,
                cardHolder = "",
                cardNumber = "",
                cardExpiry = "",
                cardCvv = ""
            )
        }
        emitToast(s.toastOrderOk(receipt.orderId))
    }

    fun joinNewsletter(email: String) {
        if (email.isNotBlank()) {
            emitToast(strings().toastWelcome)
        }
    }

    private fun startKhqrCountdown() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (transient.value.khqrSecondsLeft > 0 && transient.value.isCheckoutOpen && transient.value.receipt == null) {
                delay(1000L)
                transient.update { st ->
                    if (st.khqrSecondsLeft > 0) st.copy(khqrSecondsLeft = st.khqrSecondsLeft - 1) else st
                }
            }
        }
    }

    private fun generateBillNo(): String {
        val chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
        val suffix = (1..6).map { chars[Random.nextInt(chars.length)] }.joinToString("")
        return "AVG-$suffix"
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
