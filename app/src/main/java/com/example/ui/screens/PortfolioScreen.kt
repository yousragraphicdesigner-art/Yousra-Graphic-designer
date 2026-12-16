package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.SettingsSuggest
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.PortfolioCategory
import com.example.model.ServiceCategory
import com.example.model.ServiceOverviewItem
import com.example.ui.StudioUiState
import com.example.ui.components.WhatsAppClientOrderSheet
import com.example.ui.components.WhatsAppFormTarget
import com.example.ui.theme.BrandGoldYellow
import com.example.ui.theme.BrandMidOrchid
import com.example.ui.theme.BrandNeonCyan
import com.example.ui.theme.BrandNeonMagenta
import com.example.ui.theme.BrandPurpleCard
import com.example.ui.theme.BrandPurpleCardHigh
import com.example.ui.theme.BrandVioletGlow
import com.example.ui.theme.WhatsAppCtaGreen
import com.example.ui.theme.WhatsAppDarkBg

@Composable
fun PortfolioScreen(
    uiState: StudioUiState,
    onCategorySelected: (PortfolioCategory) -> Unit,
    onViewCategoryPackages: (ServiceCategory) -> Unit,
    onSubmitServiceInquiry: (ServiceOverviewItem, clientName: String, clientPhone: String, notes: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var activeServiceForm by remember { mutableStateOf<ServiceOverviewItem?>(null) }

    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
        ) {
            Text(
                text = stringResource(R.string.portfolio_title),
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = stringResource(R.string.portfolio_subtitle),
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
                PortfolioCategory.entries.forEach { category ->
                    val selected = uiState.selectedPortfolioCategory == category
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
                        modifier = Modifier.testTag("portfolio_cat_${category.name.lowercase()}"),
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(uiState.filteredServices, key = { it.id }) { service ->
                ServiceOverviewCard(
                    service = service,
                    onViewPackages = { onViewCategoryPackages(service.linkedServiceCategory) },
                    onWhatsAppClick = { activeServiceForm = service },
                )
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }

    activeServiceForm?.let { service ->
        WhatsAppClientOrderSheet(
            target = WhatsAppFormTarget.ServiceInquiry(service),
            initialClientName = uiState.orderClientName,
            initialClientPhone = uiState.orderClientPhone,
            onSubmitSinglePackage = { _, _, _, _ -> },
            onSubmitMultiQuote = { _, _, _ -> },
            onSubmitServiceInquiry = onSubmitServiceInquiry,
            onSubmitGeneralService = { _, _, _, _ -> },
            onDismiss = { activeServiceForm = null },
        )
    }
}

@Composable
private fun ServiceOverviewCard(
    service: ServiceOverviewItem,
    onViewPackages: () -> Unit,
    onWhatsAppClick: () -> Unit,
) {
    val icon = iconForService(service.linkedServiceCategory)
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("service_card_${service.id}"),
        shape = MaterialTheme.shapes.large,
        color = Color.Transparent,
        contentColor = BrandNeonCyan,
        border = BorderStroke(
            1.dp,
            Brush.linearGradient(
                listOf(BrandNeonCyan.copy(alpha = 0.5f), BrandNeonMagenta.copy(alpha = 0.5f))
            ),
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
                            BrandVioletGlow.copy(alpha = 0.5f),
                        )
                    )
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color.Transparent,
                    contentColor = BrandNeonCyan,
                    border = BorderStroke(
                        1.5.dp,
                        Brush.sweepGradient(listOf(BrandNeonCyan, BrandNeonMagenta, BrandGoldYellow, BrandNeonCyan)),
                    ),
                    modifier = Modifier.size(46.dp),
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        BrandMidOrchid.copy(alpha = 0.35f),
                                        BrandNeonCyan.copy(alpha = 0.2f),
                                    )
                                )
                            ),
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = BrandNeonCyan,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Surface(
                        color = BrandPurpleCardHigh,
                        contentColor = BrandNeonCyan,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(
                            1.dp,
                            Brush.horizontalGradient(listOf(BrandNeonCyan.copy(alpha = 0.6f), BrandNeonMagenta.copy(alpha = 0.6f))),
                        ),
                    ) {
                        Text(
                            text = service.category.arabicLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = BrandGoldYellow,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                        )
                    }

                    Text(
                        text = service.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                    )

                    Text(
                        text = service.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = BrandNeonCyan.copy(alpha = 0.9f),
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
                    service.highlights.forEach { bullet ->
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
                                text = bullet,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White,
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
                    onClick = onViewPackages,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .testTag("view_packages_${service.id}"),
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                    border = BorderStroke(
                        1.dp,
                        Brush.horizontalGradient(listOf(BrandNeonCyan, BrandNeonMagenta)),
                    ),
                ) {
                    Text(
                        text = stringResource(R.string.view_service_packages),
                        color = BrandNeonCyan,
                        fontSize = 11.sp,
                        lineHeight = 14.sp,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis,
                        fontWeight = FontWeight.SemiBold,
                    )
                }

                Button(
                    onClick = onWhatsAppClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .testTag("order_service_${service.id}"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = WhatsAppDarkBg,
                        contentColor = BrandNeonCyan,
                    ),
                    border = BorderStroke(1.2.dp, WhatsAppCtaGreen),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(50),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Chat,
                        contentDescription = null,
                        tint = WhatsAppCtaGreen,
                        modifier = Modifier.size(14.dp),
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = stringResource(R.string.request_similar_whatsapp),
                        color = BrandNeonCyan,
                        fontSize = 11.sp,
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

private fun iconForService(category: ServiceCategory): ImageVector = when (category) {
    ServiceCategory.ALL_DESIGNS -> Icons.Default.Brush
    ServiceCategory.INSTAGRAM -> Icons.Default.Campaign
    ServiceCategory.SOCIAL_MEDIA -> Icons.Default.Share
    ServiceCategory.ADS_MONTAGE -> Icons.Default.Movie
    ServiceCategory.MOTION_AI -> Icons.Default.AutoAwesome
    ServiceCategory.WEB_CREATION -> Icons.Default.Language
    ServiceCategory.WEB_MAINTENANCE -> Icons.Default.SettingsSuggest
    ServiceCategory.WEB_SECURITY -> Icons.Default.Security
}
