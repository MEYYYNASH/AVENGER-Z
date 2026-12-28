package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CatalogData
import com.example.data.StoreStrings
import com.example.model.AppLanguage
import com.example.model.CartItem
import com.example.model.CartTotals
import com.example.model.CurrencyCode
import com.example.model.MoneyFormatter
import com.example.model.Product
import com.example.model.PromoCode
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.KantumruyProFamily
import com.example.ui.theme.LocalBenzyColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickViewSheet(
    product: Product,
    strings: StoreStrings,
    language: AppLanguage,
    currency: CurrencyCode,
    selectedSize: String,
    selectedColorIdx: Int,
    onSelectColor: (Int) -> Unit,
    onSelectSize: (String) -> Unit,
    onAddToBag: () -> Unit,
    onDismiss: () -> Unit
) {
    val colors = LocalBenzyColors.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val selectedColor = product.colors.getOrElse(selectedColorIdx) { product.colors.first() }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = colors.card,
        contentColor = colors.ink
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                Image(
                    painter = painterResource(id = product.imageRes),
                    contentDescription = product.localizedName(language),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(4f / 4.3f)
                        .clip(RoundedCornerShape(22.dp))
                )
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .testTag("qv_close_btn")
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(colors.glass),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = stringResource(R.string.cd_close),
                            tint = colors.ink,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Text(
                text = "${product.sku} · ${product.gsm} · ${product.reviews} ${strings.qvReviews}",
                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                color = colors.muted
            )

            Text(
                text = product.localizedName(language),
                style = MaterialTheme.typography.headlineMedium,
                color = colors.ink
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = MoneyFormatter.formatMoney(product.priceUsd, currency),
                    style = MaterialTheme.typography.titleLarge.copy(fontFamily = JetBrainsMonoFamily),
                    color = colors.ink
                )
                product.compareAtUsd?.let { compare ->
                    Text(
                        text = MoneyFormatter.formatMoney(compare, currency),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontFamily = JetBrainsMonoFamily,
                            textDecoration = TextDecoration.LineThrough
                        ),
                        color = colors.muted
                    )
                }
            }

            Text(
                text = product.localizedDescription(language),
                style = MaterialTheme.typography.bodyMedium,
                color = colors.muted
            )

            // Color Selector
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "${strings.qvColor} — ${selectedColor.name}",
                    style = MaterialTheme.typography.labelLarge,
                    color = colors.ink
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    product.colors.forEachIndexed { idx, pColor ->
                        val active = idx == selectedColorIdx
                        Box(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(38.dp)
                                .clip(CircleShape)
                                .clickable { onSelectColor(idx) }
                                .testTag("qv_color_$idx"),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(26.dp)
                                    .clip(CircleShape)
                                    .background(Color(pColor.hex))
                                    .border(
                                        width = if (active) 2.5.dp else 1.dp,
                                        color = if (active) colors.ink else colors.line,
                                        shape = CircleShape
                                    )
                            )
                        }
                    }
                }
            }

            // Size Selector
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = strings.qvSize,
                    style = MaterialTheme.typography.labelLarge,
                    color = colors.ink
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    product.sizes.forEach { size ->
                        val active = size == selectedSize
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onSelectSize(size) }
                                .testTag("qv_size_$size"),
                            shape = RoundedCornerShape(14.dp),
                            color = if (active) colors.ink else colors.surface,
                            border = BorderStroke(1.dp, if (active) colors.ink else colors.line)
                        ) {
                            Box(
                                modifier = Modifier.padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = size,
                                    style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFamily),
                                    color = if (active) colors.bg else colors.ink
                                )
                            }
                        }
                    }
                }
            }

            Button(
                onClick = onAddToBag,
                shape = RoundedCornerShape(999.dp),
                colors = ButtonDefaults.buttonColors(containerColor = colors.ink, contentColor = colors.bg),
                contentPadding = PaddingValues(vertical = 16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("qv_add_to_bag_btn")
            ) {
                Text(
                    text = strings.qvAdd(MoneyFormatter.formatMoney(product.priceUsd, currency)),
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                product.details.forEach { detail ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = colors.success,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(text = detail, style = MaterialTheme.typography.bodySmall, color = colors.muted)
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartSheet(
    strings: StoreStrings,
    language: AppLanguage,
    currency: CurrencyCode,
    cart: List<CartItem>,
    totals: CartTotals,
    promo: PromoCode?,
    promoInput: String,
    onPromoInputChange: (String) -> Unit,
    onApplyPromo: () -> Unit,
    onRemovePromo: () -> Unit,
    onUpdateQty: (String, Int) -> Unit,
    onRemoveItem: (String) -> Unit,
    onCheckout: () -> Unit,
    onBrowseCollection: () -> Unit,
    onDismiss: () -> Unit
) {
    val colors = LocalBenzyColors.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val remainingUsd = (MoneyFormatter.FREE_SHIP_THRESHOLD_USD - totals.subtotalUsd).coerceAtLeast(0.0)
    val progress = (totals.subtotalUsd / MoneyFormatter.FREE_SHIP_THRESHOLD_USD).toFloat().coerceIn(0f, 1f)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = colors.card,
        contentColor = colors.ink
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = strings.cartTitle, style = MaterialTheme.typography.headlineMedium, color = colors.ink)
                    val unit = if (totals.itemCount == 1) strings.itemsSingular else strings.itemsPlural
                    Text(
                        text = "${totals.itemCount} $unit",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.muted
                    )
                }
                IconButton(onClick = onDismiss, modifier = Modifier.testTag("cart_close_btn")) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = stringResource(R.string.cd_close),
                        tint = colors.ink
                    )
                }
            }

            // Free Shipping Meter
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = colors.surface
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (remainingUsd == 0.0 && totals.subtotalUsd > 0.0) {
                            strings.freeShipUnlocked
                        } else {
                            strings.freeShipMore(MoneyFormatter.formatMoney(remainingUsd, currency))
                        },
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = colors.ink
                    )
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(999.dp)),
                        color = if (progress >= 1f) colors.success else colors.ink,
                        trackColor = colors.line
                    )
                }
            }

            if (cart.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ShoppingBag,
                        contentDescription = null,
                        tint = colors.muted,
                        modifier = Modifier.size(44.dp)
                    )
                    Text(text = strings.cartEmpty, style = MaterialTheme.typography.bodyLarge, color = colors.muted)
                    OutlinedButton(
                        onClick = onBrowseCollection,
                        shape = RoundedCornerShape(999.dp),
                        border = BorderStroke(1.dp, colors.line),
                        modifier = Modifier.testTag("cart_browse_btn")
                    ) {
                        Text(text = strings.browseCollection, color = colors.ink)
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    cart.forEach { item ->
                        val prod = CatalogData.products.find { it.id == item.productId }
                        val title = prod?.localizedName(language) ?: item.productId
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = colors.surface.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, colors.line)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(10.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(id = item.imageRes),
                                    contentDescription = title,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(width = 72.dp, height = 88.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = title,
                                                style = MaterialTheme.typography.titleMedium,
                                                color = colors.ink,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = "${item.colorName} · ${item.size}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = colors.muted
                                            )
                                        }
                                        Text(
                                            text = strings.removeBtn,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = colors.muted,
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .clip(RoundedCornerShape(8.dp))
                                                .clickable { onRemoveItem(item.key) }
                                                .padding(horizontal = 6.dp, vertical = 4.dp)
                                        )
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(999.dp),
                                            color = colors.card,
                                            border = BorderStroke(1.dp, colors.line)
                                        ) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                IconButton(onClick = { onUpdateQty(item.key, -1) }) {
                                                    Icon(
                                                        imageVector = Icons.Rounded.Remove,
                                                        contentDescription = stringResource(R.string.cd_decrease_qty),
                                                        tint = colors.ink,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                }
                                                Text(
                                                    text = item.qty.toString(),
                                                    style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFamily),
                                                    color = colors.ink
                                                )
                                                IconButton(onClick = { onUpdateQty(item.key, 1) }) {
                                                    Icon(
                                                        imageVector = Icons.Rounded.Add,
                                                        contentDescription = stringResource(R.string.cd_increase_qty),
                                                        tint = colors.ink,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                }
                                            }
                                        }
                                        Text(
                                            text = MoneyFormatter.formatMoney(item.priceUsd * item.qty, currency),
                                            style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
                                            color = colors.ink
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Promo Code Box
                if (promo == null) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = promoInput,
                            onValueChange = onPromoInputChange,
                            placeholder = { Text(strings.promoPlaceholder, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = colors.ink,
                                unfocusedBorderColor = colors.line
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("promo_input")
                        )
                        Button(
                            onClick = onApplyPromo,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = colors.ink, contentColor = colors.bg),
                            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 15.dp),
                            modifier = Modifier.testTag("promo_apply_btn")
                        ) {
                            Text(text = strings.applyBtn, style = MaterialTheme.typography.labelLarge)
                        }
                    }
                } else {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = colors.success.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, colors.success.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = promo.label(language),
                                style = MaterialTheme.typography.labelLarge,
                                color = colors.success
                            )
                            Text(
                                text = strings.removeBtn,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.ink,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clickable(onClick = onRemovePromo)
                                    .padding(horizontal = 8.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = colors.khqr.copy(alpha = 0.06f),
                    border = BorderStroke(1.dp, colors.khqr.copy(alpha = 0.22f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("cart_charity_badge")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 9.dp),
                        horizontalArrangement = Arrangement.spacedBy(9.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.VolunteerActivism,
                            contentDescription = null,
                            tint = colors.khqr,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = stringResource(id = R.string.charity_impact_badge_km),
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontFamily = KantumruyProFamily,
                                fontWeight = FontWeight.Medium,
                                fontSize = 12.5.sp,
                                lineHeight = 21.sp
                            ),
                            color = colors.ink,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                HorizontalDivider(color = colors.line)

                SummaryLine(strings.subtotalLabel, MoneyFormatter.formatMoney(totals.subtotalUsd, currency))
                if (promo != null) {
                    SummaryLine(
                        strings.discountLabel,
                        "-${MoneyFormatter.formatMoney(totals.discountUsd, currency)}",
                        valueColor = colors.success
                    )
                }
                SummaryLine(
                    strings.deliveryLabel,
                    if (totals.shippingUsd == 0.0) strings.freeLabel else MoneyFormatter.formatMoney(totals.shippingUsd, currency)
                )
                HorizontalDivider(color = colors.line)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = strings.totalLabel, style = MaterialTheme.typography.titleLarge, color = colors.ink)
                    Text(
                        text = MoneyFormatter.formatMoney(totals.totalUsd, currency),
                        style = MaterialTheme.typography.titleLarge.copy(fontFamily = JetBrainsMonoFamily),
                        color = colors.ink
                    )
                }

                Button(
                    onClick = onCheckout,
                    shape = RoundedCornerShape(999.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = colors.ink, contentColor = colors.bg),
                    contentPadding = PaddingValues(vertical = 16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("proceed_checkout_btn")
                ) {
                    Text(text = strings.checkoutCta, style = MaterialTheme.typography.labelLarge)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun SummaryLine(
    label: String,
    value: String,
    valueColor: Color? = null
) {
    val colors = LocalBenzyColors.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = colors.muted)
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFamily),
            color = valueColor ?: colors.ink
        )
    }
}
