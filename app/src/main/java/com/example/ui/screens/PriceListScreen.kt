package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.DesignerProfileData
import com.example.model.PricePackage
import com.example.model.ServiceCategory
import com.example.ui.StudioUiState
import com.example.ui.components.WhatsAppClientOrderSheet
import com.example.ui.components.WhatsAppFormTarget
import com.example.ui.theme.BrandDeepNight
import com.example.ui.theme.BrandGoldYellow
import com.example.ui.theme.BrandMidOrchid
import com.example.ui.theme.BrandNeonCyan
import com.example.ui.theme.BrandNeonMagenta
import com.example.ui.theme.BrandPurpleCard
import com.example.ui.theme.BrandPurpleCardHigh
import com.example.ui.theme.BrandVioletGlow
import com.example.ui.theme.WhatsAppCtaGreen
import com.example.ui.theme.WhatsAppDarkBg
import com.example.util.WhatsAppOrderLauncher

@Composable
fun PriceListScreen(
    uiState: StudioUiState,
    onCategorySelected: (ServiceCategory) -> Unit,
    onTogglePackageSelection: (String) -> Unit,
    onClearSelectedPackages: () -> Unit,
    onOrderSinglePackage: (PricePackage, clientName: String, clientPhone: String, notes: String) -> Unit,
    onOrderMultiPackage: (clientName: String, clientPhone: String, notes: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var activeFormTarget by remember { mutableStateOf<WhatsAppFormTarget?>(null) }

    val selectedCat = uiState.selectedServiceCategory

    val groupedPackages = remember(uiState.filteredPackages, selectedCat) {
        val hasSubGroups = uiState.filteredPackages.any { it.subGroup != null }
        if (hasSubGroups) {
            uiState.filteredPackages.groupBy { it.subGroup ?: selectedCat.arabicLabel }
        } else {
            mapOf("" to uiState.filteredPackages)
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
            ) {
                Text(
                    text = stringResource(R.string.pricing_title),
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = stringResource(R.string.pricing_subtitle),
                    style = MaterialTheme.typography.bodySmall,
                    color = BrandNeonCyan,
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    ServiceCategory.entries.forEach { category ->
                        val selected = selectedCat == category
                        FilterChip(
                            selected = selected,
                            onClick = { onCategorySelected(category) },
                            label = {
                                Text(
                                    text = category.arabicLabel,
                                    color = if (selected) BrandNeonCyan else Color.White,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                )
                            },
                            shape = RoundedCornerShape(50),
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = BrandPurpleCard,
                                labelColor = Color.White,
                                selectedContainerColor = BrandPurpleCardHigh,
                                selectedLabelColor = BrandNeonCyan,
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                selectedBorderColor = BrandNeonCyan,
                                borderColor = BrandNeonCyan.copy(alpha = 0.45f),
                            ),
                            modifier = Modifier.testTag("price_cat_${category.name.lowercase()}"),
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 4.dp,
                    bottom = if (uiState.selectedQuotePackages.isNotEmpty()) 110.dp else 20.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item {
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = Color.Transparent,
                        contentColor = BrandNeonCyan,
                        border = BorderStroke(
                            1.2.dp,
                            Brush.horizontalGradient(listOf(BrandNeonCyan, BrandNeonMagenta, BrandGoldYellow)),
                        ),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(
                                            BrandPurpleCardHigh,
                                            BrandVioletGlow.copy(alpha = 0.75f),
                                        )
                                    )
                                )
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Default.Payments,
                                contentDescription = null,
                                tint = BrandGoldYellow,
                                modifier = Modifier.size(22.dp),
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = selectedCat.arabicLabel,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = BrandGoldYellow,
                                )
                                Text(
                                    text = selectedCat.paymentNote,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White,
                                )
                            }
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                contentColor = BrandNeonCyan,
                                shape = RoundedCornerShape(50),
                            ) {
                                Text(
                                    text = "${uiState.filteredPackages.size} باقة",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = BrandNeonCyan,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                        }
                    }
                }

                groupedPackages.forEach { (groupTitle, packagesInGroup) ->
                    if (groupTitle.isNotBlank()) {
                        item(key = "header_$groupTitle") {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 6.dp, bottom = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(4.dp)
                                        .height(18.dp)
                                        .background(
                                            Brush.verticalGradient(listOf(BrandNeonCyan, BrandNeonMagenta)),
                                            RoundedCornerShape(50),
                                        )
                                )
                                Text(
                                    text = groupTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = BrandNeonCyan,
                                )
                            }
                        }
                    }

                    items(packagesInGroup, key = { it.id }) { pkg ->
                        val isAdded = pkg.id in uiState.selectedPackageIds
                        PricePackageCard(
                            pkg = pkg,
                            isAddedToQuote = isAdded,
                            onToggleQuote = { onTogglePackageSelection(pkg.id) },
                            onOrderNow = { activeFormTarget = WhatsAppFormTarget.SinglePackage(pkg) },
                        )
                    }
                }

                if (selectedCat == ServiceCategory.WEB_CREATION) {
                    item {
                        Surface(
                            shape = MaterialTheme.shapes.large,
                            color = BrandPurpleCard,
                            border = BorderStroke(
                                1.dp,
                                Brush.horizontalGradient(listOf(BrandGoldYellow, BrandNeonMagenta)),
                            ),
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = null,
                                        tint = BrandGoldYellow,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "ملحوظات أخرى (باقات إنشاء المواقع):",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = BrandGoldYellow,
                                    )
                                }
                                DesignerProfileData.websiteNotes.forEach { note ->
                                    Text(
                                        text = "• $note",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = uiState.selectedQuotePackages.isNotEmpty(),
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it }),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp),
        ) {
            Surface(
                shape = MaterialTheme.shapes.large,
                color = Color.Transparent,
                tonalElevation = 6.dp,
                shadowElevation = 6.dp,
                border = BorderStroke(
                    1.5.dp,
                    Brush.horizontalGradient(listOf(BrandNeonCyan, BrandNeonMagenta)),
                ),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(listOf(BrandPurpleCardHigh, BrandVioletGlow))
                        )
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${uiState.selectedQuotePackages.size} خدمات مختارة",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                        )
                        val totalText = WhatsAppOrderLauncher.formatTotalEgp(uiState.selectedQuotePackages)
                        Text(
                            text = if (totalText.isNotEmpty()) "الإجمالي: $totalText" else "تحديد السعر عبر واتساب",
                            style = MaterialTheme.typography.labelMedium,
                            color = BrandGoldYellow,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    TextButton(onClick = onClearSelectedPackages) {
                        Text("إلغاء", color = Color.White)
                    }
                    Button(
                        onClick = {
                            activeFormTarget = WhatsAppFormTarget.MultiQuote(uiState.selectedQuotePackages)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhatsAppDarkBg,
                            contentColor = BrandNeonCyan,
                        ),
                        border = BorderStroke(1.2.dp, WhatsAppCtaGreen),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("send_multi_quote_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Chat,
                            contentDescription = null,
                            tint = WhatsAppCtaGreen,
                            modifier = Modifier.size(15.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "إرسال واتساب",
                            color = BrandNeonCyan,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }
        }
    }

    activeFormTarget?.let { target ->
        WhatsAppClientOrderSheet(
            target = target,
            initialClientName = uiState.orderClientName,
            initialClientPhone = uiState.orderClientPhone,
            onSubmitSinglePackage = onOrderSinglePackage,
            onSubmitMultiQuote = onOrderMultiPackage,
            onSubmitServiceInquiry = { _, _, _, _ -> },
            onSubmitGeneralService = { _, _, _, _ -> },
            onDismiss = { activeFormTarget = null },
        )
    }
}

@Composable
private fun PricePackageCard(
    pkg: PricePackage,
    isAddedToQuote: Boolean,
    onToggleQuote: () -> Unit,
    onOrderNow: () -> Unit,
) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = Color.Transparent,
        contentColor = BrandNeonCyan,
        border = BorderStroke(
            width = if (pkg.isPopular) 1.5.dp else 1.dp,
            brush = if (pkg.isPopular) {
                Brush.linearGradient(listOf(BrandNeonCyan, BrandNeonMagenta, BrandGoldYellow))
            } else {
                Brush.linearGradient(
                    listOf(
                        BrandNeonCyan.copy(alpha = 0.45f),
                        BrandMidOrchid.copy(alpha = 0.45f),
                    )
                )
            },
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(
                            BrandPurpleCard,
                            BrandPurpleCardHigh.copy(alpha = 0.85f),
                            BrandVioletGlow.copy(alpha = 0.45f),
                        )
                    )
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    if (pkg.isPopular) {
                        Surface(
                            color = BrandDeepNight,
                            border = BorderStroke(1.dp, BrandGoldYellow),
                            shape = RoundedCornerShape(50),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = BrandGoldYellow,
                                    modifier = Modifier.size(12.dp),
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "الأكثر طلباً",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BrandGoldYellow,
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }
                    Text(
                        text = pkg.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                    )
                    Text(
                        text = pkg.billingNote,
                        style = MaterialTheme.typography.labelSmall,
                        color = BrandNeonCyan,
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(
                        1.dp,
                        Brush.horizontalGradient(listOf(BrandGoldYellow, BrandNeonMagenta)),
                    ),
                ) {
                    Text(
                        text = pkg.priceDisplay,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = BrandGoldYellow,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                }
            }

            Surface(
                color = MaterialTheme.colorScheme.surface,
                contentColor = BrandNeonCyan,
                shape = MaterialTheme.shapes.medium,
                border = BorderStroke(1.dp, BrandNeonCyan.copy(alpha = 0.35f)),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    pkg.deliverables.forEach { item ->
                        Row(verticalAlignment = Alignment.Top) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = WhatsAppCtaGreen,
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(16.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = item,
                                color = Color.White,
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                OutlinedButton(
                    onClick = onToggleQuote,
                    modifier = Modifier
                        .height(44.dp)
                        .testTag("toggle_quote_${pkg.id}"),
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    border = BorderStroke(
                        1.dp,
                        Brush.horizontalGradient(listOf(BrandNeonCyan, BrandNeonMagenta)),
                    ),
                ) {
                    Icon(
                        imageVector = if (isAddedToQuote) Icons.Default.Check else Icons.Default.Add,
                        contentDescription = null,
                        tint = BrandNeonCyan,
                        modifier = Modifier.size(15.dp),
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isAddedToQuote) {
                            stringResource(R.string.added_to_quote)
                        } else {
                            stringResource(R.string.add_to_quote)
                        },
                        color = BrandNeonCyan,
                        fontSize = 11.5.sp,
                        lineHeight = 14.sp,
                        maxLines = 1,
                        softWrap = false,
                        fontWeight = FontWeight.SemiBold,
                    )
                }

                Button(
                    onClick = onOrderNow,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .testTag("order_package_${pkg.id}"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = WhatsAppDarkBg,
                        contentColor = BrandNeonCyan,
                    ),
                    border = BorderStroke(1.2.dp, WhatsAppCtaGreen),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(50),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Chat,
                        contentDescription = null,
                        tint = WhatsAppCtaGreen,
                        modifier = Modifier.size(15.dp),
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = stringResource(R.string.order_now_whatsapp),
                        color = BrandNeonCyan,
                        fontSize = 11.5.sp,
                        lineHeight = 14.sp,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}
