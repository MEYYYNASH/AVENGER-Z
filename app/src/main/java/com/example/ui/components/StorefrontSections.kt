package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.SouthEast
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.VolunteerActivism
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CatalogData
import com.example.data.StoreStrings
import com.example.model.AppLanguage
import com.example.model.CurrencyCode
import com.example.model.MoneyFormatter
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.model.SortOption
import com.example.ui.theme.KantumruyProFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalBenzyColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HeroSection(
    strings: StoreStrings,
    language: AppLanguage,
    currency: CurrencyCode,
    isWide: Boolean,
    onJumpCategory: (ProductCategory) -> Unit,
    onFeaturedClick: (Product) -> Unit,
    modifier: Modifier = Modifier
) {
    val featuredProduct = CatalogData.products.first()
    if (isWide) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(28.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HeroCopyBlock(
                strings = strings,
                onJumpCategory = onJumpCategory,
                modifier = Modifier.weight(1.02f)
            )
            HeroVisualCard(
                strings = strings,
                language = language,
                currency = currency,
                featuredProduct = featuredProduct,
                onFeaturedClick = { onFeaturedClick(featuredProduct) },
                modifier = Modifier
                    .weight(0.98f)
                    .height(480.dp)
            )
        }
    } else {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            HeroCopyBlock(
                strings = strings,
                onJumpCategory = onJumpCategory
            )
            HeroVisualCard(
                strings = strings,
                language = language,
                currency = currency,
                featuredProduct = featuredProduct,
                onFeaturedClick = { onFeaturedClick(featuredProduct) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp)
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HeroCopyBlock(
    strings: StoreStrings,
    onJumpCategory: (ProductCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalBenzyColors.current
    val pulse = rememberInfiniteTransition(label = "live_dot")
    val dotScale by pulse.animateFloat(
        initialValue = 1f,
        targetValue = 0.72f,
        animationSpec = infiniteRepeatable(tween(1100), RepeatMode.Reverse),
        label = "dot_scale"
    )

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(18.dp)) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = colors.card.copy(alpha = 0.75f),
                border = BorderStroke(1.dp, colors.line)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .scale(dotScale)
                            .clip(CircleShape)
                            .background(colors.live)
                    )
                    Text(
                        text = strings.heroStatus,
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.ink
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(999.dp),
                color = colors.khqr.copy(alpha = 0.12f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.QrCode2,
                        contentDescription = null,
                        tint = colors.khqr,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = strings.heroKhqrBadge,
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.khqr
                    )
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = strings.heroLine1,
                style = MaterialTheme.typography.displayLarge,
                color = colors.ink
            )
            Text(
                text = strings.heroLine2,
                style = MaterialTheme.typography.displayLarge,
                color = colors.muted
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = strings.heroLine3,
                    style = MaterialTheme.typography.displayLarge,
                    color = colors.ink
                )
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .border(1.dp, colors.line, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.SouthEast,
                        contentDescription = null,
                        tint = colors.ink,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        Text(
            text = strings.heroDesc,
            style = MaterialTheme.typography.bodyLarge,
            color = colors.muted
        )

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = { onJumpCategory(ProductCategory.HOODIES) },
                shape = RoundedCornerShape(999.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.ink,
                    contentColor = colors.bg
                ),
                contentPadding = PaddingValues(horizontal = 22.dp, vertical = 14.dp),
                modifier = Modifier.testTag("hero_shop_hoodies_btn")
            ) {
                Text(text = strings.ctaShopHoodies, style = MaterialTheme.typography.labelLarge)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            }

            OutlinedButton(
                onClick = { onJumpCategory(ProductCategory.SHIRTS) },
                shape = RoundedCornerShape(999.dp),
                border = BorderStroke(1.dp, colors.line),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = colors.card.copy(alpha = 0.6f),
                    contentColor = colors.ink
                ),
                contentPadding = PaddingValues(horizontal = 22.dp, vertical = 14.dp),
                modifier = Modifier.testTag("hero_explore_shirts_btn")
            ) {
                Text(text = strings.ctaExploreShirts, style = MaterialTheme.typography.labelLarge)
            }
        }

        CharityImpactBanner(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("hero_charity_banner")
        )

        HorizontalDivider(color = colors.line)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MetricItem(value = "480", label = strings.metricGsm, modifier = Modifier.weight(1f))
            MetricItem(value = "24h", label = strings.metricDelivery, modifier = Modifier.weight(1f))
            MetricItem(
                value = "4.9",
                label = strings.metricReviews,
                showStar = true,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun MetricItem(
    value: String,
    label: String,
    showStar: Boolean = false,
    modifier: Modifier = Modifier
) {
    val colors = LocalBenzyColors.current
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = colors.ink
            )
            if (showStar) {
                Icon(
                    imageVector = Icons.Rounded.Star,
                    contentDescription = null,
                    tint = colors.star,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = colors.muted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun HeroVisualCard(
    strings: StoreStrings,
    language: AppLanguage,
    currency: CurrencyCode,
    featuredProduct: Product,
    onFeaturedClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalBenzyColors.current
    Surface(
        modifier = modifier.clip(RoundedCornerShape(28.dp)),
        shape = RoundedCornerShape(28.dp),
        border = BorderStroke(1.dp, colors.line),
        shadowElevation = 12.dp
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.img_avenger_hoodie_black),
                contentDescription = "AVENGER SHOP Pullover Hoodie",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0f to Color.Transparent,
                            0.55f to Color.Transparent,
                            1f to Color(0x990A0A0B)
                        )
                    )
            )
            Surface(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp),
                shape = RoundedCornerShape(999.dp),
                color = Color(0xB8111111)
            ) {
                Text(
                    text = "PHNOM PENH · 11.5564° N",
                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                    color = Color(0xFFF7F6F3),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }

            Surface(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
                    .fillMaxWidth(0.88f)
                    .clip(RoundedCornerShape(20.dp))
                    .clickable(onClick = onFeaturedClick)
                    .testTag("hero_featured_drop_card"),
                shape = RoundedCornerShape(20.dp),
                color = colors.glass,
                border = BorderStroke(1.dp, colors.glassBorder)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = strings.featuredDrop,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.muted
                        )
                        Text(
                            text = featuredProduct.localizedName(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.ink,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${MoneyFormatter.formatMoney(featuredProduct.priceUsd, currency)} · 480 GSM",
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = colors.ink
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(colors.ink),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = colors.bg,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CatalogControlsBar(
    strings: StoreStrings,
    selectedCategory: ProductCategory,
    selectedSort: SortOption,
    allCount: Int,
    hoodiesCount: Int,
    shirtsCount: Int,
    onSelectCategory: (ProductCategory) -> Unit,
    onSelectSort: (SortOption) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalBenzyColors.current
    var sortExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text(
                text = strings.collectionEyebrow,
                style = MaterialTheme.typography.labelSmall,
                color = colors.muted
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = strings.collectionTitle,
                style = MaterialTheme.typography.displayMedium,
                color = colors.ink
            )
        }

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.line)
            ) {
                Row(
                    modifier = Modifier.padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    CategoryFilterChip(
                        label = strings.filterAll,
                        count = allCount,
                        selected = selectedCategory == ProductCategory.ALL,
                        onClick = { onSelectCategory(ProductCategory.ALL) },
                        testTag = "filter_all"
                    )
                    CategoryFilterChip(
                        label = strings.filterHoodies,
                        count = hoodiesCount,
                        selected = selectedCategory == ProductCategory.HOODIES,
                        onClick = { onSelectCategory(ProductCategory.HOODIES) },
                        testTag = "filter_hoodies"
                    )
                    CategoryFilterChip(
                        label = strings.filterShirts,
                        count = shirtsCount,
                        selected = selectedCategory == ProductCategory.SHIRTS,
                        onClick = { onSelectCategory(ProductCategory.SHIRTS) },
                        testTag = "filter_shirts"
                    )
                }
            }

            Box {
                val sortLabel = when (selectedSort) {
                    SortOption.FEATURED -> strings.sortFeatured
                    SortOption.PRICE_ASC -> strings.sortLowHigh
                    SortOption.PRICE_DESC -> strings.sortHighLow
                    SortOption.RATING -> strings.sortRated
                }
                Surface(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(999.dp))
                        .clickable { sortExpanded = true }
                        .testTag("sort_dropdown_trigger"),
                    shape = RoundedCornerShape(999.dp),
                    color = colors.glass,
                    border = BorderStroke(1.dp, colors.glassBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = sortLabel,
                            style = MaterialTheme.typography.labelLarge,
                            color = colors.ink,
                            maxLines = 1
                        )
                        Icon(
                            imageVector = Icons.Rounded.ExpandMore,
                            contentDescription = null,
                            tint = colors.muted,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                DropdownMenu(
                    expanded = sortExpanded,
                    onDismissRequest = { sortExpanded = false },
                    containerColor = colors.card
                ) {
                    listOf(
                        SortOption.FEATURED to strings.sortFeatured,
                        SortOption.PRICE_ASC to strings.sortLowHigh,
                        SortOption.PRICE_DESC to strings.sortHighLow,
                        SortOption.RATING to strings.sortRated
                    ).forEach { (option, label) ->
                        DropdownMenuItem(
                            text = {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontWeight = if (option == selectedSort) FontWeight.SemiBold else FontWeight.Normal
                                        ),
                                        color = colors.ink
                                    )
                                    if (option == selectedSort) {
                                        Icon(
                                            imageVector = Icons.Rounded.Check,
                                            contentDescription = null,
                                            tint = colors.ink,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            },
                            onClick = {
                                onSelectSort(option)
                                sortExpanded = false
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryFilterChip(
    label: String,
    count: Int,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val colors = LocalBenzyColors.current
    val bg by animateColorAsState(
        targetValue = if (selected) colors.ink else Color.Transparent,
        label = "filter_bg"
    )
    val fg by animateColorAsState(
        targetValue = if (selected) colors.bg else colors.muted,
        label = "filter_fg"
    )
    Surface(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(999.dp))
            .clickable(role = Role.Tab, onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(999.dp),
        color = bg
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = fg,
                maxLines = 1
            )
            Text(
                text = count.toString(),
                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                color = fg.copy(alpha = 0.72f)
            )
        }
    }
}

@Composable
fun ProductCard(
    product: Product,
    strings: StoreStrings,
    language: AppLanguage,
    currency: CurrencyCode,
    selectedColorIdx: Int,
    isWishlisted: Boolean,
    onOpenQuickView: () -> Unit,
    onQuickAdd: () -> Unit,
    onToggleWishlist: () -> Unit,
    onSelectColor: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalBenzyColors.current
    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("product_card_${product.id}")
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(22.dp))
                .clickable(onClick = onOpenQuickView),
            shape = RoundedCornerShape(22.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.glassBorder),
            shadowElevation = 4.dp
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(id = product.imageRes),
                    contentDescription = product.localizedName(language),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                product.localizedBadge(language)?.let { badge ->
                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(10.dp),
                        shape = RoundedCornerShape(999.dp),
                        color = colors.glass,
                        border = BorderStroke(1.dp, colors.glassBorder)
                    ) {
                        Text(
                            text = badge,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.ink,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                            maxLines = 1
                        )
                    }
                }

                IconButton(
                    onClick = onToggleWishlist,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp)
                        .testTag("wishlist_${product.id}")
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(colors.glass)
                            .border(1.dp, colors.glassBorder, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isWishlisted) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = stringResource(R.string.cd_wishlist),
                            tint = if (isWishlisted) colors.khqr else colors.ink,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(999.dp))
                            .clickable(onClick = onQuickAdd)
                            .testTag("quick_add_${product.id}"),
                        shape = RoundedCornerShape(999.dp),
                        color = colors.glass,
                        border = BorderStroke(1.dp, colors.glassBorder)
                    ) {
                        Text(
                            text = strings.quickAdd,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = colors.ink,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp)
                        )
                    }
                    IconButton(
                        onClick = onOpenQuickView,
                        modifier = Modifier.testTag("quick_view_${product.id}")
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(colors.glass)
                                .border(1.dp, colors.glassBorder, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Visibility,
                                contentDescription = stringResource(R.string.cd_quick_view),
                                tint = colors.ink,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = product.localizedName(language),
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp),
                    color = colors.ink,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .clickable(onClick = onOpenQuickView)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = MoneyFormatter.formatMoney(product.priceUsd, currency),
                        style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFamily),
                        color = colors.ink,
                        maxLines = 1
                    )
                    product.compareAtUsd?.let { compare ->
                        Text(
                            text = MoneyFormatter.formatMoney(compare, currency),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                textDecoration = TextDecoration.LineThrough
                            ),
                            color = colors.muted,
                            maxLines = 1
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${product.gsm} · ${product.localizedFit(language)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.muted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = colors.star,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = String.format(java.util.Locale.US, "%.1f", product.rating),
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.muted
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                product.colors.forEachIndexed { idx, pColor ->
                    val isSelected = idx == selectedColorIdx
                    Box(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .size(28.dp)
                            .clip(CircleShape)
                            .clickable { onSelectColor(idx) },
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .clip(CircleShape)
                                .background(Color(pColor.hex))
                                .border(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = if (isSelected) colors.ink else colors.line,
                                    shape = CircleShape
                                )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LookbookCraftSection(
    strings: StoreStrings,
    isWide: Boolean,
    modifier: Modifier = Modifier
) {
    val colors = LocalBenzyColors.current
    val mediaBlock: @Composable (Modifier) -> Unit = { m ->
        Surface(
            modifier = m.aspectRatio(1f),
            shape = RoundedCornerShape(26.dp),
            border = BorderStroke(1.dp, colors.line)
        ) {
            Box {
                Image(
                    painter = painterResource(id = R.drawable.img_avenger_buttonup_white),
                    contentDescription = "AVENGER SHOP Tailored White Button-Up",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp),
                    shape = RoundedCornerShape(999.dp),
                    color = Color(0xC8111111)
                ) {
                    Text(
                        text = strings.lookbookChip,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFF7F6F3),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                    )
                }
            }
        }
    }

    val copyBlock: @Composable (Modifier) -> Unit = { m ->
        Column(modifier = m, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = strings.craftEyebrow, style = MaterialTheme.typography.labelSmall, color = colors.muted)
            Column {
                Text(text = strings.craftTitleLine1, style = MaterialTheme.typography.displayMedium, color = colors.ink)
                Text(text = strings.craftTitleLine2, style = MaterialTheme.typography.displayMedium, color = colors.muted)
            }
            Text(text = strings.craftDesc, style = MaterialTheme.typography.bodyLarge, color = colors.muted)
            Spacer(modifier = Modifier.height(6.dp))
            CraftItemRow("01", strings.craft1Title, strings.craft1Desc)
            HorizontalDivider(color = colors.line)
            CraftItemRow("02", strings.craft2Title, strings.craft2Desc)
            HorizontalDivider(color = colors.line)
            CraftItemRow("03", strings.craft3Title, strings.craft3Desc)
            HorizontalDivider(color = colors.line)
        }
    }

    if (isWide) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(32.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            mediaBlock(Modifier.weight(1.05f))
            copyBlock(Modifier.weight(0.95f))
        }
    } else {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            mediaBlock(Modifier.fillMaxWidth())
            copyBlock(Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun CraftItemRow(num: String, title: String, desc: String) {
    val colors = LocalBenzyColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = num,
            style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
            color = colors.muted
        )
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium, color = colors.ink)
            Text(text = desc, style = MaterialTheme.typography.bodyMedium, color = colors.muted)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PaymentShowcaseBanner(
    strings: StoreStrings,
    currency: CurrencyCode,
    promoKhqrPayload: String,
    isWide: Boolean,
    onTryCheckoutDemo: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalBenzyColors.current
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(30.dp),
        color = colors.bannerBg,
        border = BorderStroke(1.dp, colors.line)
    ) {
        val copyCol: @Composable (Modifier) -> Unit = { m ->
            Column(modifier = m, verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text(
                    text = strings.payEyebrow,
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.bannerInk.copy(alpha = 0.65f)
                )
                Column {
                    Text(
                        text = strings.payTitleLine1,
                        style = MaterialTheme.typography.displayMedium,
                        color = colors.bannerInk
                    )
                    Text(
                        text = strings.payTitleLine2,
                        style = MaterialTheme.typography.displayMedium,
                        color = colors.bannerInk
                    )
                }
                Text(
                    text = strings.payDesc,
                    style = MaterialTheme.typography.bodyLarge,
                    color = colors.bannerInk.copy(alpha = 0.78f)
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PayShowcaseBadge("KHQR", solidRed = true)
                    PayShowcaseBadge("BAKONG")
                    PayShowcaseBadge("VISA")
                    PayShowcaseBadge("MASTERCARD")
                    PayShowcaseBadge("USD / KHR")
                }
                Button(
                    onClick = onTryCheckoutDemo,
                    shape = RoundedCornerShape(999.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFF7F6F3),
                        contentColor = Color(0xFF111111)
                    ),
                    contentPadding = PaddingValues(horizontal = 22.dp, vertical = 14.dp),
                    modifier = Modifier.testTag("try_checkout_demo_btn")
                ) {
                    Text(text = strings.tryCheckoutBtn, style = MaterialTheme.typography.labelLarge)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }

                CharityImpactBanner(
                    onDarkBanner = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("promo_charity_banner")
                )
            }
        }

        val stackPreview: @Composable (Modifier) -> Unit = { m ->
            Box(
                modifier = m.padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                // Tilted background Visa card
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(top = 120.dp, start = 48.dp)
                        .width(210.dp)
                        .rotate(6f),
                    shape = RoundedCornerShape(18.dp),
                    color = Color(0xFF23252C),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f)),
                    shadowElevation = 12.dp
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(width = 28.dp, height = 20.dp)
                                    .clip(RoundedCornerShape(5.dp))
                                    .background(Color(0xFFD6B265))
                            )
                            Text(
                                text = "VISA",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = Color.White
                            )
                        }
                        Text(
                            text = "••••  ••••  ••••  4242",
                            style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFamily),
                            color = Color.White.copy(alpha = 0.9f)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "AVENGER MEMBER",
                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = Color.White.copy(alpha = 0.68f)
                            )
                            Text(
                                text = "08/29",
                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = Color.White.copy(alpha = 0.68f)
                            )
                        }
                    }
                }

                // Always-white scannable KHQR mini card
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .width(214.dp)
                        .rotate(-3f),
                    shape = RoundedCornerShape(20.dp),
                    color = Color.White,
                    shadowElevation = 16.dp
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(colors.khqr)
                                .padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "KHQR",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                                Text(
                                    text = "USD · KHR",
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            AvengerShopWordmark(
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                baseColor = Color(0xFF111111)
                            )
                            Text(
                                text = MoneyFormatter.formatMoney(20.0, currency),
                                style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
                                color = Color(0xFF111111)
                            )
                            QrCodeCanvas(
                                payload = promoKhqrPayload,
                                currencySymbol = if (currency == CurrencyCode.KHR) "៛" else "$",
                                size = 122.dp
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(colors.khqr)
                                )
                                Text(
                                    text = strings.scanAnyBank,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF6B6964)
                                )
                            }
                        }
                    }
                }
            }
        }

        if (isWide) {
            Row(
                modifier = Modifier.padding(36.dp),
                horizontalArrangement = Arrangement.spacedBy(32.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                copyCol(Modifier.weight(1.1f))
                stackPreview(Modifier.weight(0.9f))
            }
        } else {
            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(26.dp)
            ) {
                copyCol(Modifier.fillMaxWidth())
                stackPreview(Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
private fun PayShowcaseBadge(text: String, solidRed: Boolean = false) {
    val colors = LocalBenzyColors.current
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = if (solidRed) colors.khqr else Color.Transparent,
        border = BorderStroke(1.dp, if (solidRed) colors.khqr else Color.White.copy(alpha = 0.22f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
            color = Color.White.copy(alpha = 0.94f),
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        )
    }
}

@Composable
fun CharityImpactBanner(
    onDarkBanner: Boolean = false,
    modifier: Modifier = Modifier
) {
    val colors = LocalBenzyColors.current
    val bgColor = if (onDarkBanner) {
        Color.White.copy(alpha = 0.08f)
    } else {
        colors.khqr.copy(alpha = 0.06f)
    }
    val borderColor = if (onDarkBanner) {
        Color.White.copy(alpha = 0.18f)
    } else {
        colors.khqr.copy(alpha = 0.22f)
    }
    val iconBg = if (onDarkBanner) {
        colors.khqr.copy(alpha = 0.24f)
    } else {
        colors.khqr.copy(alpha = 0.12f)
    }
    val textColor = if (onDarkBanner) {
        colors.bannerInk.copy(alpha = 0.94f)
    } else {
        colors.ink
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = bgColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.VolunteerActivism,
                    contentDescription = null,
                    tint = colors.khqr,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = stringResource(id = R.string.charity_impact_banner_km),
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontFamily = KantumruyProFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.5.sp,
                    lineHeight = 23.sp
                ),
                color = textColor,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun StoreFooter(
    strings: StoreStrings,
    onJoinNewsletter: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalBenzyColors.current
    var email by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        HorizontalDivider(color = colors.line)

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            BenzyBrandLogo(size = 28.dp)
            AvengerShopWordmark(
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                baseColor = colors.ink
            )
        }

        Text(text = strings.footerTagline, style = MaterialTheme.typography.bodyMedium, color = colors.muted)
        Text(
            text = strings.footerAddress,
            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
            color = colors.muted
        )

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(text = strings.footerEarly, style = MaterialTheme.typography.titleMedium, color = colors.ink)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    placeholder = { Text("you@email.com") },
                    singleLine = true,
                    shape = RoundedCornerShape(999.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = colors.ink,
                        unfocusedBorderColor = colors.line
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("newsletter_email_input")
                )
                Button(
                    onClick = {
                        if (email.isNotBlank()) {
                            onJoinNewsletter(email)
                            email = ""
                        }
                    },
                    shape = RoundedCornerShape(999.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = colors.ink, contentColor = colors.bg),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                    modifier = Modifier.testTag("newsletter_join_btn")
                ) {
                    Text(text = strings.joinBtn, style = MaterialTheme.typography.labelLarge)
                }
            }
            Text(text = strings.footerPromoHint, style = MaterialTheme.typography.bodySmall, color = colors.muted)
        }

        HorizontalDivider(color = colors.line)
        Text(text = strings.footerDemoNote, style = MaterialTheme.typography.bodySmall, color = colors.muted)
        Spacer(modifier = Modifier.height(16.dp))
    }
}
