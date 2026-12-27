package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.CatalogData
import com.example.data.StoreStrings
import com.example.model.AppLanguage
import com.example.model.CurrencyCode
import com.example.model.MoneyFormatter
import com.example.model.OrderReceipt
import com.example.model.PaymentMethod
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalBenzyColors
import com.example.viewmodel.StoreUiState
import java.util.Locale

@Composable
fun CheckoutDialog(
    state: StoreUiState,
    strings: StoreStrings,
    onDismiss: () -> Unit,
    onSelectCurrency: (CurrencyCode) -> Unit,
    onSelectPaymentMethod: (PaymentMethod) -> Unit,
    onUpdateShipping: (String?, String?, String?, String?) -> Unit,
    onCopyKhqr: () -> Unit,
    onSaveKhqrImage: () -> Unit,
    onConfirmKhqr: () -> Unit,
    onUpdateCardHolder: (String) -> Unit,
    onUpdateCardNumber: (String) -> Unit,
    onUpdateCardExpiry: (String) -> Unit,
    onUpdateCardCvv: (String) -> Unit,
    detectCardBrand: (String) -> String,
    onSubmitCard: () -> Unit
) {
    val colors = LocalBenzyColors.current

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        BackHandler(onBack = onDismiss)

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = colors.bg,
            contentColor = colors.ink
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = strings.secureCheckout,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.muted
                        )
                        Text(
                            text = if (state.receipt != null) strings.orderConfirmedTitle else strings.completeOrder,
                            style = MaterialTheme.typography.headlineMedium,
                            color = colors.ink
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("checkout_close_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = stringResource(R.string.cd_close),
                            tint = colors.ink
                        )
                    }
                }

                HorizontalDivider(color = colors.line)

                val receipt = state.receipt
                if (receipt != null) {
                    ReceiptView(
                        receipt = receipt,
                        strings = strings,
                        onContinueShopping = onDismiss
                    )
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp, vertical = 18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Column(
                            modifier = Modifier.widthIn(max = 720.dp),
                            verticalArrangement = Arrangement.spacedBy(22.dp)
                        ) {
                            // Step 1: Delivery Details
                            DeliveryDetailsSection(
                                state = state,
                                strings = strings,
                                onSelectCurrency = onSelectCurrency,
                                onUpdateShipping = onUpdateShipping
                            )

                            // Step 2: Payment Method
                            PaymentMethodSection(
                                state = state,
                                strings = strings,
                                onSelectPaymentMethod = onSelectPaymentMethod,
                                onCopyKhqr = onCopyKhqr,
                                onSaveKhqrImage = onSaveKhqrImage,
                                onConfirmKhqr = onConfirmKhqr,
                                onUpdateCardHolder = onUpdateCardHolder,
                                onUpdateCardNumber = onUpdateCardNumber,
                                onUpdateCardExpiry = onUpdateCardExpiry,
                                onUpdateCardCvv = onUpdateCardCvv,
                                detectCardBrand = detectCardBrand,
                                onSubmitCard = onSubmitCard
                            )

                            // Order Summary Card
                            OrderSummaryCard(
                                state = state,
                                strings = strings
                            )

                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StepTitle(number: String, title: String) {
    val colors = LocalBenzyColors.current
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(CircleShape)
                .background(colors.ink),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number,
                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                color = colors.bg
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = colors.ink
        )
    }
}

@Composable
private fun DeliveryDetailsSection(
    state: StoreUiState,
    strings: StoreStrings,
    onSelectCurrency: (CurrencyCode) -> Unit,
    onUpdateShipping: (String?, String?, String?, String?) -> Unit
) {
    val colors = LocalBenzyColors.current
    var cityExpanded by remember { mutableStateOf(false) }
    var currExpanded by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        StepTitle("1", strings.stepDelivery)

        val fieldColors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = colors.ink,
            unfocusedBorderColor = colors.line
        )

        OutlinedTextField(
            value = state.shipName,
            onValueChange = { onUpdateShipping(it, null, null, null) },
            label = { Text(strings.fieldFullName) },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = fieldColors,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("ship_name_input")
        )

        OutlinedTextField(
            value = state.shipPhone,
            onValueChange = { onUpdateShipping(null, it, null, null) },
            label = { Text(strings.fieldPhone) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            shape = RoundedCornerShape(14.dp),
            colors = fieldColors,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("ship_phone_input")
        )

        OutlinedTextField(
            value = state.shipAddress,
            onValueChange = { onUpdateShipping(null, null, it, null) },
            label = { Text(strings.fieldAddress) },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = fieldColors,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("ship_address_input")
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // City Selector
            Box(modifier = Modifier.weight(1f)) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { cityExpanded = true },
                    shape = RoundedCornerShape(14.dp),
                    color = colors.card,
                    border = BorderStroke(1.dp, colors.line)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.fieldCity,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.muted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = state.shipCity,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                color = colors.ink,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(
                            imageVector = Icons.Rounded.ExpandMore,
                            contentDescription = null,
                            tint = colors.muted
                        )
                    }
                }
                DropdownMenu(
                    expanded = cityExpanded,
                    onDismissRequest = { cityExpanded = false },
                    containerColor = colors.card
                ) {
                    CatalogData.cambodiaCities.forEach { city ->
                        DropdownMenuItem(
                            text = { Text(city, color = colors.ink) },
                            onClick = {
                                onUpdateShipping(null, null, null, city)
                                cityExpanded = false
                            }
                        )
                    }
                }
            }

            // Currency Selector
            Box(modifier = Modifier.weight(1f)) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { currExpanded = true },
                    shape = RoundedCornerShape(14.dp),
                    color = colors.card,
                    border = BorderStroke(1.dp, colors.line)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.fieldCurrency,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.muted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = if (state.currency == CurrencyCode.USD) "USD ($)" else "KHR (៛)",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                color = colors.ink,
                                maxLines = 1
                            )
                        }
                        Icon(
                            imageVector = Icons.Rounded.ExpandMore,
                            contentDescription = null,
                            tint = colors.muted
                        )
                    }
                }
                DropdownMenu(
                    expanded = currExpanded,
                    onDismissRequest = { currExpanded = false },
                    containerColor = colors.card
                ) {
                    DropdownMenuItem(
                        text = { Text("USD ($) — US Dollar", color = colors.ink) },
                        onClick = {
                            onSelectCurrency(CurrencyCode.USD)
                            currExpanded = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("KHR (៛) — Khmer Riel", color = colors.ink) },
                        onClick = {
                            onSelectCurrency(CurrencyCode.KHR)
                            currExpanded = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun PaymentMethodSection(
    state: StoreUiState,
    strings: StoreStrings,
    onSelectPaymentMethod: (PaymentMethod) -> Unit,
    onCopyKhqr: () -> Unit,
    onSaveKhqrImage: () -> Unit,
    onConfirmKhqr: () -> Unit,
    onUpdateCardHolder: (String) -> Unit,
    onUpdateCardNumber: (String) -> Unit,
    onUpdateCardExpiry: (String) -> Unit,
    onUpdateCardCvv: (String) -> Unit,
    detectCardBrand: (String) -> String,
    onSubmitCard: () -> Unit
) {
    val colors = LocalBenzyColors.current

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        StepTitle("2", strings.stepPayment)

        // Payment Method Tabs
        Surface(
            shape = RoundedCornerShape(999.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.line)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                PayTabButton(
                    selected = state.paymentMethod == PaymentMethod.KHQR,
                    onClick = { onSelectPaymentMethod(PaymentMethod.KHQR) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("tab_khqr")
                ) { fg ->
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = colors.khqr
                    ) {
                        Text(
                            text = "KHQR",
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = strings.tabKhqr,
                        style = MaterialTheme.typography.labelLarge,
                        color = fg,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                PayTabButton(
                    selected = state.paymentMethod == PaymentMethod.CARD,
                    onClick = { onSelectPaymentMethod(PaymentMethod.CARD) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("tab_card")
                ) { fg ->
                    Icon(
                        imageVector = Icons.Outlined.CreditCard,
                        contentDescription = null,
                        tint = fg,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = strings.tabCard,
                        style = MaterialTheme.typography.labelLarge,
                        color = fg,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        if (state.paymentMethod == PaymentMethod.KHQR) {
            KhqrPaymentPanel(
                state = state,
                strings = strings,
                onCopyKhqr = onCopyKhqr,
                onSaveKhqrImage = onSaveKhqrImage,
                onConfirmKhqr = onConfirmKhqr
            )
        } else {
            CardPaymentPanel(
                state = state,
                strings = strings,
                onUpdateCardHolder = onUpdateCardHolder,
                onUpdateCardNumber = onUpdateCardNumber,
                onUpdateCardExpiry = onUpdateCardExpiry,
                onUpdateCardCvv = onUpdateCardCvv,
                detectCardBrand = detectCardBrand,
                onSubmitCard = onSubmitCard
            )
        }
    }
}

@Composable
private fun PayTabButton(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable (Color) -> Unit
) {
    val colors = LocalBenzyColors.current
    val bg = if (selected) colors.ink else Color.Transparent
    val fg = if (selected) colors.bg else colors.muted
    Surface(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(999.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(999.dp),
        color = bg
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 11.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                content(fg)
            }
        }
    }
}

@Composable
private fun KhqrPaymentPanel(
    state: StoreUiState,
    strings: StoreStrings,
    onCopyKhqr: () -> Unit,
    onSaveKhqrImage: () -> Unit,
    onConfirmKhqr: () -> Unit
) {
    val colors = LocalBenzyColors.current
    val mins = String.format(Locale.US, "%02d", state.khqrSecondsLeft / 60)
    val secs = String.format(Locale.US, "%02d", state.khqrSecondsLeft % 60)
    val pulse = rememberInfiniteTransition(label = "radar")
    val radarScale by pulse.animateFloat(
        initialValue = 1f,
        targetValue = 1.6f,
        animationSpec = infiniteRepeatable(tween(1100), RepeatMode.Reverse),
        label = "radar_scale"
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Always-white scannable KHQR Card
        Surface(
            modifier = Modifier.widthIn(max = 310.dp).fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = Color.White,
            shadowElevation = 10.dp,
            border = BorderStroke(1.dp, colors.line)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(colors.khqr)
                        .padding(horizontal = 18.dp, vertical = 14.dp)
                ) {
                    Text(
                        text = "KHQR",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color.White,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "BENZY SHOP",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFF111111)
                    )
                    Text(
                        text = MoneyFormatter.formatMoney(state.totals.totalUsd, state.currency),
                        style = MaterialTheme.typography.headlineMedium.copy(fontFamily = JetBrainsMonoFamily),
                        color = Color(0xFF111111)
                    )
                    HorizontalDivider(color = Color(0x1A111111), modifier = Modifier.padding(vertical = 4.dp))
                    QrCodeCanvas(
                        payload = state.khqrPayload.ifBlank { state.promoPreviewKhqrPayload },
                        currencySymbol = if (state.currency == CurrencyCode.KHR) "៛" else "$",
                        size = 190.dp
                    )
                    Text(
                        text = "Scan with ABA · ACLEDA · Wing · Bakong",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF6B6964)
                    )
                }
            }
        }

        // Live Radar Status & Countdown
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = colors.card,
            border = BorderStroke(1.dp, colors.line)
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(18.dp)) {
                    Box(
                        modifier = Modifier
                            .size(14.dp)
                            .scale(radarScale)
                            .clip(CircleShape)
                            .background(colors.khqr.copy(alpha = 0.25f))
                    )
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(colors.khqr)
                    )
                }
                Column {
                    Text(
                        text = strings.awaitingScan,
                        style = MaterialTheme.typography.labelLarge,
                        color = colors.ink
                    )
                    Text(
                        text = "${strings.expiresIn} $mins:$secs",
                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                        color = colors.muted
                    )
                }
            }
        }

        Text(
            text = strings.khqrTip,
            style = MaterialTheme.typography.bodySmall,
            color = colors.muted
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onCopyKhqr,
                shape = RoundedCornerShape(999.dp),
                border = BorderStroke(1.dp, colors.line),
                modifier = Modifier
                    .weight(1f)
                    .testTag("copy_khqr_btn")
            ) {
                Icon(
                    imageVector = Icons.Outlined.ContentCopy,
                    contentDescription = null,
                    tint = colors.ink,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = strings.copyKhqr,
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.ink,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            OutlinedButton(
                onClick = onSaveKhqrImage,
                shape = RoundedCornerShape(999.dp),
                border = BorderStroke(1.dp, colors.line),
                modifier = Modifier
                    .weight(1f)
                    .testTag("save_khqr_btn")
            ) {
                Icon(
                    imageVector = Icons.Outlined.Download,
                    contentDescription = null,
                    tint = colors.ink,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = strings.saveQrImg,
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.ink,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Button(
            onClick = onConfirmKhqr,
            enabled = !state.isVerifyingPayment,
            shape = RoundedCornerShape(999.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colors.khqr, contentColor = Color.White),
            contentPadding = PaddingValues(vertical = 16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("confirm_khqr_btn")
        ) {
            Text(
                text = if (state.isVerifyingPayment) strings.verifyingKhqr else strings.confirmKhqrBtn,
                style = MaterialTheme.typography.labelLarge
            )
        }

        Text(
            text = strings.sandboxNote,
            style = MaterialTheme.typography.bodySmall,
            color = colors.muted
        )
    }
}

@Composable
private fun CardPaymentPanel(
    state: StoreUiState,
    strings: StoreStrings,
    onUpdateCardHolder: (String) -> Unit,
    onUpdateCardNumber: (String) -> Unit,
    onUpdateCardExpiry: (String) -> Unit,
    onUpdateCardCvv: (String) -> Unit,
    detectCardBrand: (String) -> String,
    onSubmitCard: () -> Unit
) {
    val colors = LocalBenzyColors.current
    var isCvvFocused by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(
        targetValue = if (isCvvFocused) 180f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "card_flip"
    )
    val density = LocalDensity.current.density
    val brand = detectCardBrand(state.cardNumber)

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Interactive 3D Flipping Virtual Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(198.dp)
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                },
            contentAlignment = Alignment.Center
        ) {
            if (rotation <= 90f) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RoundedCornerShape(22.dp),
                    color = Color(0xFF16181F),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
                    shadowElevation = 10.dp
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.linearGradient(
                                    listOf(Color(0xFF1A1D26), Color(0xFF0E1015))
                                )
                            )
                            .padding(20.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.TopCenter),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(width = 36.dp, height = 26.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color(0xFFD6B265))
                            )
                            Text(
                                text = brand,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = Color.White
                            )
                        }

                        Text(
                            text = state.cardNumber.ifBlank { "••••  ••••  ••••  ••••" },
                            style = MaterialTheme.typography.titleLarge.copy(fontFamily = JetBrainsMonoFamily),
                            color = Color.White,
                            modifier = Modifier.align(Alignment.CenterStart)
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomCenter),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = strings.cardHolderShort,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.6f)
                                )
                                Text(
                                    text = state.cardHolder.trim().uppercase().ifBlank { "YOUR NAME" },
                                    style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFamily),
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = strings.cardExpiryShort,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.6f)
                                )
                                Text(
                                    text = state.cardExpiry.ifBlank { "MM/YY" },
                                    style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFamily),
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            } else {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer { rotationY = 180f },
                    shape = RoundedCornerShape(22.dp),
                    color = Color(0xFF171921),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
                    shadowElevation = 10.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(vertical = 22.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(42.dp)
                                .background(Color(0xFF070709))
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Authorized Signature",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.65f)
                            )
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Color.White
                            ) {
                                Text(
                                    text = state.cardCvv.ifBlank { "•••" },
                                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
                                    color = Color(0xFF111111),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                        Text(
                            text = "256-bit TLS Encrypted Checkout · BENZY SHOP",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White.copy(alpha = 0.5f),
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                    }
                }
            }
        }

        val fieldColors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = colors.ink,
            unfocusedBorderColor = colors.line
        )

        OutlinedTextField(
            value = state.cardHolder,
            onValueChange = onUpdateCardHolder,
            label = { Text(strings.fieldCardName) },
            placeholder = { Text("SOKHA DARA") },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = fieldColors,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("card_holder_input")
        )

        OutlinedTextField(
            value = state.cardNumber,
            onValueChange = onUpdateCardNumber,
            label = { Text(strings.fieldCardNumber) },
            placeholder = { Text("4242 4242 4242 4242") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            shape = RoundedCornerShape(14.dp),
            colors = fieldColors,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("card_number_input")
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedTextField(
                value = state.cardExpiry,
                onValueChange = onUpdateCardExpiry,
                label = { Text(strings.fieldExpiry) },
                placeholder = { Text("08/29") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                shape = RoundedCornerShape(14.dp),
                colors = fieldColors,
                modifier = Modifier
                    .weight(1f)
                    .testTag("card_expiry_input")
            )

            OutlinedTextField(
                value = state.cardCvv,
                onValueChange = onUpdateCardCvv,
                label = { Text(strings.fieldCvv) },
                placeholder = { Text("123") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                shape = RoundedCornerShape(14.dp),
                colors = fieldColors,
                modifier = Modifier
                    .weight(1f)
                    .onFocusChanged { isCvvFocused = it.isFocused }
                    .testTag("card_cvv_input")
            )
        }

        state.cardError?.let { err ->
            Text(
                text = err,
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                color = colors.khqr
            )
        }

        Button(
            onClick = onSubmitCard,
            enabled = !state.isVerifyingPayment,
            shape = RoundedCornerShape(999.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colors.ink, contentColor = colors.bg),
            contentPadding = PaddingValues(vertical = 16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("pay_card_btn")
        ) {
            val formattedTotal = MoneyFormatter.formatMoney(state.totals.totalUsd, state.currency)
            Text(
                text = if (state.isVerifyingPayment) strings.authorizingCard else strings.payNow(formattedTotal),
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Composable
private fun OrderSummaryCard(
    state: StoreUiState,
    strings: StoreStrings
) {
    val colors = LocalBenzyColors.current
    val altCurr = if (state.currency == CurrencyCode.USD) CurrencyCode.KHR else CurrencyCode.USD

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = colors.card,
        border = BorderStroke(1.dp, colors.line)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = strings.orderSummaryTitle,
                style = MaterialTheme.typography.titleLarge,
                color = colors.ink
            )

            state.cart.forEach { item ->
                val prod = CatalogData.products.find { it.id == item.productId }
                val title = prod?.localizedName(state.language) ?: item.productId
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = item.imageRes),
                        contentDescription = title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(10.dp))
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = colors.ink,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${item.colorName} · ${item.size} × ${item.qty}",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.muted
                        )
                    }
                    Text(
                        text = MoneyFormatter.formatMoney(item.priceUsd * item.qty, state.currency),
                        style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFamily),
                        color = colors.ink
                    )
                }
            }

            HorizontalDivider(color = colors.line)
            SummaryLine(strings.subtotalLabel, MoneyFormatter.formatMoney(state.totals.subtotalUsd, state.currency))
            if (state.promo != null) {
                SummaryLine(
                    strings.discountLabel,
                    "-${MoneyFormatter.formatMoney(state.totals.discountUsd, state.currency)}",
                    valueColor = colors.success
                )
            }
            SummaryLine(
                strings.deliveryLabel,
                if (state.totals.shippingUsd == 0.0) strings.freeLabel else MoneyFormatter.formatMoney(state.totals.shippingUsd, state.currency)
            )
            HorizontalDivider(color = colors.line)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = strings.totalDueLabel, style = MaterialTheme.typography.titleLarge, color = colors.ink)
                Text(
                    text = MoneyFormatter.formatMoney(state.totals.totalUsd, state.currency),
                    style = MaterialTheme.typography.titleLarge.copy(fontFamily = JetBrainsMonoFamily),
                    color = colors.ink
                )
            }
            Text(
                text = strings.altRate(MoneyFormatter.formatMoney(state.totals.totalUsd, altCurr)),
                style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                color = colors.muted
            )
        }
    }
}

@Composable
private fun ReceiptView(
    receipt: OrderReceipt,
    strings: StoreStrings,
    onContinueShopping: () -> Unit
) {
    val colors = LocalBenzyColors.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Rounded.CheckCircle,
            contentDescription = null,
            tint = colors.success,
            modifier = Modifier.size(64.dp)
        )
        Spacer(modifier = Modifier.height(14.dp))
        Text(text = strings.receiptEyebrow, style = MaterialTheme.typography.labelSmall, color = colors.muted)
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = strings.receiptHeading, style = MaterialTheme.typography.headlineMedium, color = colors.ink)
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = strings.receiptSub, style = MaterialTheme.typography.bodyMedium, color = colors.muted)
        Spacer(modifier = Modifier.height(22.dp))

        Surface(
            modifier = Modifier.widthIn(max = 520.dp).fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = colors.card,
            border = BorderStroke(1.dp, colors.line)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ReceiptRow(strings.recOrderId, receipt.orderId)
                ReceiptRow(strings.recMethod, receipt.methodLabel)
                if (receipt.reference.isNotBlank()) ReceiptRow(strings.recRef, receipt.reference)
                ReceiptRow(strings.recAmount, receipt.amountFormatted)
                ReceiptRow(strings.recDeliver, receipt.deliverTo)
                ReceiptRow(strings.recPhone, receipt.phone)
                ReceiptRow(strings.recStatus, receipt.status, valueColor = colors.success)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onContinueShopping,
            shape = RoundedCornerShape(999.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colors.ink, contentColor = colors.bg),
            contentPadding = PaddingValues(horizontal = 28.dp, vertical = 15.dp),
            modifier = Modifier.testTag("continue_shopping_btn")
        ) {
            Text(text = strings.continueShopping, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun ReceiptRow(label: String, value: String, valueColor: Color? = null) {
    val colors = LocalBenzyColors.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, style = MaterialTheme.typography.bodySmall, color = colors.muted)
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.SemiBold,
                fontFamily = JetBrainsMonoFamily
            ),
            color = valueColor ?: colors.ink
        )
    }
}
