package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.I18n
import com.example.model.ProductCategory
import com.example.ui.components.ArchitecturalTopBar
import com.example.ui.components.CartSheet
import com.example.ui.components.CatalogControlsBar
import com.example.ui.components.CheckoutDialog
import com.example.ui.components.HeroSection
import com.example.ui.components.LookbookCraftSection
import com.example.ui.components.MarqueeTicker
import com.example.ui.components.PaymentShowcaseBanner
import com.example.ui.components.ProductCard
import com.example.ui.components.QuickViewSheet
import com.example.ui.components.StoreFooter
import com.example.ui.theme.LocalBenzyColors
import com.example.viewmodel.StoreViewModel
import kotlinx.coroutines.launch

@Composable
fun StorefrontScreen(
    viewModel: StoreViewModel
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val strings = I18n.strings(state.language)
    val colors = LocalBenzyColors.current
    val gridState = rememberLazyGridState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(viewModel) {
        viewModel.toastEvents.collect { msg ->
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg)
        }
    }

    val scrollProgress by remember {
        derivedStateOf {
            val total = gridState.layoutInfo.totalItemsCount.coerceAtLeast(1)
            val first = gridState.firstVisibleItemIndex
            (first.toFloat() / total.toFloat()).coerceIn(0f, 1f)
        }
    }

    Scaffold(
        containerColor = colors.bg,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
            ) { data ->
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = colors.ink,
                    contentColor = colors.bg,
                    shadowElevation = 8.dp,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = data.visuals.message,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 11.dp)
                    )
                }
            }
        }
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(colors.bg)
        ) {
            val isWide = maxWidth >= 840.dp
            val columns = when {
                maxWidth >= 1080.dp -> 4
                maxWidth >= 720.dp -> 3
                else -> 2
            }

            LazyVerticalGrid(
                state = gridState,
                columns = GridCells.Fixed(columns),
                contentPadding = PaddingValues(top = 86.dp, bottom = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.navigationBars)
            ) {
                // Hero Editorial Section
                item(span = { GridItemSpan(columns) }, key = "hero") {
                    HeroSection(
                        strings = strings,
                        language = state.language,
                        currency = state.currency,
                        isWide = isWide,
                        onJumpCategory = { cat ->
                            viewModel.selectCategory(cat)
                            scope.launch { gridState.animateScrollToItem(2) }
                        },
                        onFeaturedClick = { product -> viewModel.openQuickView(product) }
                    )
                }

                // Animated Marquee Ticker
                item(span = { GridItemSpan(columns) }, key = "marquee") {
                    MarqueeTicker(
                        items = strings.marqueeItems,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                // Collection Header + Category Pills + Sort Menu
                item(span = { GridItemSpan(columns) }, key = "controls") {
                    CatalogControlsBar(
                        strings = strings,
                        selectedCategory = state.category,
                        selectedSort = state.sort,
                        allCount = state.allCount,
                        hoodiesCount = state.hoodiesCount,
                        shirtsCount = state.shirtsCount,
                        onSelectCategory = viewModel::selectCategory,
                        onSelectSort = viewModel::selectSort,
                        modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)
                    )
                }

                // Product Grid or Empty Search State
                if (state.filteredProducts.isEmpty()) {
                    item(span = { GridItemSpan(columns) }, key = "empty") {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp, vertical = 48.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Text(
                                text = strings.emptySearch,
                                style = MaterialTheme.typography.titleLarge,
                                color = colors.muted
                            )
                            OutlinedButton(
                                onClick = viewModel::resetFilters,
                                shape = RoundedCornerShape(999.dp),
                                border = BorderStroke(1.dp, colors.line),
                                modifier = Modifier.testTag("reset_filters_btn")
                            ) {
                                Text(text = strings.resetFilters, color = colors.ink)
                            }
                        }
                    }
                } else {
                    items(
                        items = state.filteredProducts,
                        key = { it.id }
                    ) { product ->
                        val colIdx = state.filteredProducts.indexOf(product) % columns
                        val startPad = if (colIdx == 0) 16.dp else 0.dp
                        val endPad = if (colIdx == columns - 1) 16.dp else 0.dp
                        ProductCard(
                            product = product,
                            strings = strings,
                            language = state.language,
                            currency = state.currency,
                            selectedColorIdx = state.selectedColorIndices[product.id] ?: 0,
                            isWishlisted = state.wishlistIds.contains(product.id),
                            onOpenQuickView = { viewModel.openQuickView(product) },
                            onQuickAdd = { viewModel.addToCart(product, size = "L") },
                            onToggleWishlist = { viewModel.toggleWishlist(product.id) },
                            onSelectColor = { cIdx -> viewModel.selectProductColor(product.id, cIdx) },
                            modifier = Modifier.padding(start = startPad, end = endPad)
                        )
                    }
                }

                // Lookbook & Atelier Craftsmanship Split
                item(span = { GridItemSpan(columns) }, key = "lookbook") {
                    LookbookCraftSection(
                        strings = strings,
                        isWide = isWide,
                        modifier = Modifier.padding(top = 24.dp)
                    )
                }

                // Seamless Payment Banner (KHQR + Card)
                item(span = { GridItemSpan(columns) }, key = "payment_banner") {
                    PaymentShowcaseBanner(
                        strings = strings,
                        currency = state.currency,
                        promoKhqrPayload = state.promoPreviewKhqrPayload,
                        isWide = isWide,
                        onTryCheckoutDemo = { viewModel.openCheckout(isDemo = true) },
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }

                // Footer & Early Access Newsletter
                item(span = { GridItemSpan(columns) }, key = "footer") {
                    StoreFooter(
                        strings = strings,
                        onJoinNewsletter = viewModel::joinNewsletter
                    )
                }
            }

            // Floating Glass Navbar + Scroll Progress Hairline
            Column(modifier = Modifier.align(Alignment.TopCenter)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(scrollProgress)
                        .height(2.5.dp)
                        .background(
                            Brush.horizontalGradient(listOf(colors.ink, colors.khqr))
                        )
                )
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    ArchitecturalTopBar(
                        strings = strings,
                        language = state.language,
                        currency = state.currency,
                        darkTheme = state.darkTheme,
                        isSearchOpen = state.isSearchOpen,
                        searchQuery = state.searchQuery,
                        bagCount = state.totals.itemCount,
                        onToggleLanguage = viewModel::toggleLanguage,
                        onSelectCurrency = viewModel::setCurrency,
                        onToggleTheme = viewModel::toggleTheme,
                        onToggleSearch = viewModel::toggleSearch,
                        onSearchQueryChange = viewModel::updateSearchQuery,
                        onClearSearch = viewModel::clearSearch,
                        onOpenCart = viewModel::openCart,
                        onBrandClick = {
                            viewModel.selectCategory(ProductCategory.ALL)
                            scope.launch { gridState.animateScrollToItem(0) }
                        },
                        modifier = Modifier.widthIn(max = 1080.dp)
                    )
                }
            }
        }
    }

    // Quick View Bottom Sheet
    state.quickViewProduct?.let { product ->
        QuickViewSheet(
            product = product,
            strings = strings,
            language = state.language,
            currency = state.currency,
            selectedSize = state.qvSize,
            selectedColorIdx = state.qvColorIndex,
            onSelectColor = viewModel::selectQvColor,
            onSelectSize = viewModel::selectQvSize,
            onAddToBag = viewModel::addQuickViewToCart,
            onDismiss = viewModel::closeQuickView
        )
    }

    // Shopping Bag Sheet
    if (state.isCartOpen) {
        CartSheet(
            strings = strings,
            language = state.language,
            currency = state.currency,
            cart = state.cart,
            totals = state.totals,
            promo = state.promo,
            promoInput = state.promoInput,
            onPromoInputChange = viewModel::updatePromoInput,
            onApplyPromo = viewModel::applyPromoCode,
            onRemovePromo = viewModel::removePromoCode,
            onUpdateQty = viewModel::updateCartQty,
            onRemoveItem = viewModel::removeCartItem,
            onCheckout = { viewModel.openCheckout(isDemo = false) },
            onBrowseCollection = {
                viewModel.closeCart()
                scope.launch { gridState.animateScrollToItem(2) }
            },
            onDismiss = viewModel::closeCart
        )
    }

    // Checkout Modal (KHQR + 3D Card + Receipt)
    if (state.isCheckoutOpen) {
        CheckoutDialog(
            state = state,
            strings = strings,
            onDismiss = viewModel::closeCheckout,
            onSelectCurrency = viewModel::setCurrency,
            onSelectPaymentMethod = viewModel::setPaymentMethod,
            onUpdateShipping = viewModel::updateShipping,
            onCopyKhqr = viewModel::copyKhqrPayload,
            onSaveKhqrImage = viewModel::saveKhqrImage,
            onConfirmKhqr = viewModel::confirmKhqrPayment,
            onUpdateCardHolder = viewModel::updateCardHolder,
            onUpdateCardNumber = viewModel::updateCardNumber,
            onUpdateCardExpiry = viewModel::updateCardExpiry,
            onUpdateCardCvv = viewModel::updateCardCvv,
            detectCardBrand = viewModel::detectCardBrand,
            onSubmitCard = viewModel::submitCardPayment
        )
    }
}
