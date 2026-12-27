package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.StoreStrings
import com.example.model.AppLanguage
import com.example.model.CurrencyCode
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalBenzyColors
import com.example.util.QrEncoder

@Composable
fun AvengerShopWordmark(
    style: TextStyle,
    baseColor: Color = LocalBenzyColors.current.ink,
    modifier: Modifier = Modifier
) {
    val red = LocalBenzyColors.current.khqr
    Text(
        text = buildAnnotatedString {
            withStyle(SpanStyle(color = baseColor)) {
                append("AVENGER ")
            }
            withStyle(SpanStyle(color = red)) {
                append("SHOP")
            }
        },
        style = style,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier
    )
}

@Composable
fun BenzyBrandLogo(
    modifier: Modifier = Modifier,
    size: Dp = 32.dp
) {
    val colors = LocalBenzyColors.current
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val s = w / 36f
        drawRoundRect(
            color = colors.ink,
            topLeft = Offset(2f * s, 2f * s),
            size = Size(32f * s, 32f * s),
            cornerRadius = CornerRadius(9f * s, 9f * s)
        )
        val aPath = Path().apply {
            moveTo(10.5f * s, 26f * s)
            lineTo(17.5f * s, 10f * s)
            lineTo(24.5f * s, 26f * s)
        }
        drawPath(
            path = aPath,
            color = colors.bg,
            style = Stroke(width = 2.5f * s, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
        drawLine(
            color = colors.bg,
            start = Offset(13.2f * s, 20.5f * s),
            end = Offset(21.8f * s, 20.5f * s),
            strokeWidth = 2.3f * s,
            cap = StrokeCap.Round
        )
        drawCircle(
            color = colors.khqr,
            radius = 2.3f * s,
            center = Offset(26.0f * s, 11.2f * s)
        )
    }
}

@Composable
fun ArchitecturalTopBar(
    strings: StoreStrings,
    language: AppLanguage,
    currency: CurrencyCode,
    darkTheme: Boolean,
    isSearchOpen: Boolean,
    searchQuery: String,
    bagCount: Int,
    onToggleLanguage: () -> Unit,
    onSelectCurrency: (CurrencyCode) -> Unit,
    onToggleTheme: () -> Unit,
    onToggleSearch: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onOpenCart: () -> Unit,
    onBrandClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalBenzyColors.current
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        shape = RoundedCornerShape(if (isSearchOpen) 26.dp else 999.dp),
        color = colors.glass,
        border = BorderStroke(1.dp, colors.glassBorder),
        shadowElevation = 10.dp
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(999.dp))
                        .clickable(onClick = onBrandClick)
                        .padding(horizontal = 4.dp, vertical = 4.dp)
                        .testTag("brand_logo_button"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BenzyBrandLogo(size = 30.dp)
                    AvengerShopWordmark(
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-0.5).sp
                        ),
                        baseColor = colors.ink
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    // Language Chip (EN / ខ្មែរ)
                    Surface(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(999.dp))
                            .clickable(role = Role.Button, onClick = onToggleLanguage)
                            .testTag("language_toggle_button"),
                        shape = RoundedCornerShape(999.dp),
                        color = colors.surface,
                        border = BorderStroke(1.dp, colors.line)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Language,
                                contentDescription = stringResource(R.string.cd_toggle_language),
                                tint = colors.ink,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = strings.langToggleChip,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.ink,
                                maxLines = 1
                            )
                        }
                    }

                    // Currency Chip ($ / ៛)
                    val nextCurr = if (currency == CurrencyCode.USD) CurrencyCode.KHR else CurrencyCode.USD
                    Surface(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(999.dp))
                            .clickable(role = Role.Button) { onSelectCurrency(nextCurr) }
                            .testTag("currency_toggle_button"),
                        shape = RoundedCornerShape(999.dp),
                        color = colors.surface,
                        border = BorderStroke(1.dp, colors.line)
                    ) {
                        Text(
                            text = if (currency == CurrencyCode.USD) "$ USD" else "៛ KHR",
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = colors.ink,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            maxLines = 1
                        )
                    }

                    // Theme Toggle
                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier.testTag("theme_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (darkTheme) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                            contentDescription = stringResource(R.string.cd_toggle_theme),
                            tint = colors.ink,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    // Search Toggle
                    IconButton(
                        onClick = onToggleSearch,
                        modifier = Modifier.testTag("search_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (isSearchOpen) Icons.Rounded.Close else Icons.Outlined.Search,
                            contentDescription = stringResource(R.string.cd_search),
                            tint = colors.ink,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    // Bag Pill Button
                    Surface(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(999.dp))
                            .clickable(role = Role.Button, onClick = onOpenCart)
                            .testTag("bag_button"),
                        shape = RoundedCornerShape(999.dp),
                        color = colors.ink
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ShoppingBag,
                                contentDescription = stringResource(R.string.cd_bag),
                                tint = colors.bg,
                                modifier = Modifier.size(16.dp)
                            )
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(colors.bg)
                                    .padding(horizontal = 6.dp, vertical = 2.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = bagCount.toString(),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = colors.ink
                                )
                            }
                        }
                    }
                }
            }

            // Expandable Search Bar
            AnimatedVisibility(
                visible = isSearchOpen,
                enter = expandVertically(spring()) + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column {
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(colors.line)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 6.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = null,
                            tint = colors.muted,
                            modifier = Modifier.size(18.dp)
                        )
                        Box(modifier = Modifier.weight(1f)) {
                            if (searchQuery.isEmpty()) {
                                Text(
                                    text = strings.searchPlaceholder,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = colors.muted,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            BasicTextField(
                                value = searchQuery,
                                onValueChange = onSearchQueryChange,
                                singleLine = true,
                                textStyle = MaterialTheme.typography.bodyMedium.copy(color = colors.ink),
                                cursorBrush = SolidColor(colors.ink),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("search_input")
                            )
                        }
                        if (searchQuery.isNotEmpty()) {
                            Text(
                                text = strings.clearBtn,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.muted,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable(onClick = onClearSearch)
                                    .padding(horizontal = 8.dp, vertical = 6.dp)
                                    .testTag("clear_search_button")
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MarqueeTicker(
    items: List<String>,
    modifier: Modifier = Modifier
) {
    val colors = LocalBenzyColors.current
    val scrollState = rememberScrollState()
    val infinite = rememberInfiniteTransition(label = "marquee")
    val shift by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 22000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "marquee_shift"
    )

    val repeated = remember(items) { items + items + items }
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = colors.bannerBg,
        border = BorderStroke(1.dp, colors.line)
    ) {
        Row(
            modifier = Modifier
                .horizontalScroll(scrollState, enabled = false)
                .padding(vertical = 13.dp)
                .padding(start = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            val offsetIndex = (shift * items.size).toInt()
            val rotated = repeated.drop(offsetIndex)
            rotated.forEach { text ->
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontFamily = JetBrainsMonoFamily,
                        letterSpacing = 1.6.sp
                    ),
                    color = colors.bannerInk,
                    maxLines = 1
                )
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(colors.khqr)
                )
            }
        }
    }
}

@Composable
fun QrCodeCanvas(
    payload: String,
    currencySymbol: String,
    size: Dp,
    modifier: Modifier = Modifier
) {
    val matrix = remember(payload) { QrEncoder.encode(payload) }
    val colors = LocalBenzyColors.current
    Box(
        modifier = modifier
            .size(size)
            .background(Color.White, RoundedCornerShape(10.dp))
            .padding(6.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val count = matrix.size
            val cell = this.size.width / count.toFloat()
            for (r in 0 until count) {
                for (c in 0 until count) {
                    if (matrix[r][c]) {
                        drawRect(
                            color = Color(0xFF111111),
                            topLeft = Offset(c * cell, r * cell),
                            size = Size(cell + 0.5f, cell + 0.5f)
                        )
                    }
                }
            }
        }

        // Center Currency Emblem ($) or (៛)
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(2.dp, Color(0xFF111111), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = currencySymbol,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontFamily = JetBrainsMonoFamily
                ),
                color = Color(0xFF111111)
            )
        }
    }
}
