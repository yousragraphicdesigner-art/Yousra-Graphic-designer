package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.DesignerProfileData
import com.example.model.PricePackage
import com.example.model.ServiceOverviewItem
import com.example.model.ToolItem
import com.example.ui.theme.BrandCoralRed
import com.example.ui.theme.BrandDeepNight
import com.example.ui.theme.BrandGoldYellow
import com.example.ui.theme.BrandMidOrchid
import com.example.ui.theme.BrandMutedText
import com.example.ui.theme.BrandNeonCyan
import com.example.ui.theme.BrandNeonMagenta
import com.example.ui.theme.BrandPurpleCard
import com.example.ui.theme.BrandPurpleCardHigh
import com.example.ui.theme.BrandVioletGlow
import com.example.ui.theme.OnWhatsAppCtaGreen
import com.example.ui.theme.PlusJakartaFontFamily
import com.example.ui.theme.WhatsAppCtaGreen
import com.example.ui.theme.WhatsAppDarkBg
import com.example.util.WhatsAppOrderLauncher

sealed interface WhatsAppFormTarget {
    data class SinglePackage(val pkg: PricePackage) : WhatsAppFormTarget
    data class MultiQuote(val packages: List<PricePackage>) : WhatsAppFormTarget
    data class ServiceInquiry(val service: ServiceOverviewItem) : WhatsAppFormTarget
    data class GeneralService(val initialService: String = DesignerProfileData.quickOrderServiceTypes.first()) : WhatsAppFormTarget
}

@Composable
fun StudioHeroCard(
    onOpenWhatsAppFormClick: () -> Unit,
    onOpenSocialHubClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        border = BorderStroke(
            width = 1.5.dp,
            brush = Brush.linearGradient(
                colors = listOf(BrandNeonCyan, BrandMidOrchid, BrandNeonMagenta, BrandGoldYellow)
            ),
        ),
        color = BrandPurpleCard,
        contentColor = BrandNeonCyan,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            BrandDeepNight,
                            BrandPurpleCard,
                            BrandVioletGlow.copy(alpha = 0.85f),
                            BrandPurpleCardHigh,
                        )
                    )
                )
                .padding(18.dp),
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Surface(
                        shape = CircleShape,
                        border = BorderStroke(
                            width = 2.5.dp,
                            brush = Brush.sweepGradient(
                                listOf(BrandNeonCyan, BrandNeonMagenta, BrandGoldYellow, BrandNeonCyan)
                            ),
                        ),
                        modifier = Modifier.size(88.dp),
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.yousra_logo_emblem),
                            contentDescription = DesignerProfileData.DESIGNER_BRAND_TITLE,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = DesignerProfileData.DESIGNER_FULL_NAME,
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = DesignerProfileData.DESIGNER_ROLE_AR,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Text(
                                text = DesignerProfileData.DESIGNER_ROLE_EN,
                                fontFamily = PlusJakartaFontFamily,
                                style = MaterialTheme.typography.labelSmall,
                                color = BrandGoldYellow,
                                fontWeight = FontWeight.SemiBold,
                            )
                        }
                        Surface(
                            color = Color.Transparent,
                            contentColor = BrandNeonCyan,
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(
                                1.dp,
                                Brush.horizontalGradient(listOf(BrandNeonCyan, BrandNeonMagenta)),
                            ),
                        ) {
                            Row(
                                modifier = Modifier
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(
                                                BrandNeonCyan.copy(alpha = 0.16f),
                                                BrandNeonMagenta.copy(alpha = 0.16f),
                                            )
                                        )
                                    )
                                    .padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Verified,
                                    contentDescription = null,
                                    tint = BrandNeonCyan,
                                    modifier = Modifier.size(14.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${DesignerProfileData.EXPERIENCE_EN} • ${DesignerProfileData.EXPERIENCE_SPAN}",
                                    fontFamily = PlusJakartaFontFamily,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BrandNeonCyan,
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Button(
                        onClick = onOpenWhatsAppFormClick,
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("cv_whatsapp_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhatsAppDarkBg,
                            contentColor = BrandNeonCyan,
                        ),
                        border = BorderStroke(1.2.dp, WhatsAppCtaGreen),
                        shape = RoundedCornerShape(50),
                        contentPadding = PaddingValues(horizontal = 12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Chat,
                            contentDescription = null,
                            tint = WhatsAppCtaGreen,
                            modifier = Modifier.size(17.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.contact_whatsapp),
                            style = MaterialTheme.typography.labelLarge,
                            color = BrandNeonCyan,
                            fontWeight = FontWeight.Bold,
                        )
                    }

                    OutlinedButton(
                        onClick = onOpenSocialHubClick,
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("cv_social_hub_button"),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(
                            1.2.dp,
                            Brush.horizontalGradient(listOf(BrandNeonCyan, BrandNeonMagenta)),
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.OpenInNew,
                            contentDescription = null,
                            tint = BrandNeonCyan,
                            modifier = Modifier.size(16.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "حساباتنا الرسمية",
                            color = BrandNeonCyan,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SectionHeaderBadge(
    title: String,
    subtitle: String? = null,
    icon: ImageVector,
    accentColor: Color = BrandNeonCyan,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Surface(
            shape = CircleShape,
            color = Color.Transparent,
            contentColor = BrandNeonCyan,
            border = BorderStroke(
                1.2.dp,
                Brush.linearGradient(listOf(accentColor, BrandNeonMagenta)),
            ),
            modifier = Modifier.size(40.dp),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            listOf(
                                accentColor.copy(alpha = 0.22f),
                                BrandNeonMagenta.copy(alpha = 0.16f),
                            )
                        )
                    ),
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White,
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandGoldYellow,
                )
            }
        }
    }
}

@Composable
fun NeonToolRow(
    tool: ToolItem,
    accentStart: Color = BrandCoralRed,
    accentEnd: Color = BrandNeonMagenta,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = Color.Transparent,
        contentColor = BrandNeonCyan,
        border = BorderStroke(
            1.dp,
            Brush.horizontalGradient(
                listOf(accentStart.copy(alpha = 0.45f), accentEnd.copy(alpha = 0.45f))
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
                            BrandPurpleCardHigh.copy(alpha = 0.7f),
                        )
                    )
                )
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Surface(
                    shape = CircleShape,
                    color = BrandDeepNight,
                    border = BorderStroke(
                        1.5.dp,
                        Brush.sweepGradient(listOf(BrandGoldYellow, accentEnd, accentStart, BrandGoldYellow)),
                    ),
                    modifier = Modifier.size(40.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = tool.shortCode,
                            fontFamily = PlusJakartaFontFamily,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = BrandGoldYellow,
                            maxLines = 1,
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Text(
                            text = tool.name,
                            fontFamily = PlusJakartaFontFamily,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                        )
                    }
                    Text(
                        text = tool.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = BrandNeonCyan,
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(50))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(accentStart, accentEnd, BrandGoldYellow)
                        )
                    )
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun WhatsAppClientOrderSheet(
    target: WhatsAppFormTarget,
    initialClientName: String,
    initialClientPhone: String,
    onSubmitSinglePackage: (PricePackage, clientName: String, clientPhone: String, notes: String) -> Unit,
    onSubmitMultiQuote: (clientName: String, clientPhone: String, notes: String) -> Unit,
    onSubmitServiceInquiry: (ServiceOverviewItem, clientName: String, clientPhone: String, notes: String) -> Unit,
    onSubmitGeneralService: (serviceType: String, clientName: String, clientPhone: String, notes: String) -> Unit,
    onDismiss: () -> Unit,
) {
    var clientName by remember { mutableStateOf(initialClientName) }
    var clientPhone by remember { mutableStateOf(initialClientPhone) }
    var notes by remember { mutableStateOf("") }
    var selectedGeneralService by remember(target) {
        mutableStateOf(
            when (target) {
                is WhatsAppFormTarget.GeneralService -> target.initialService
                else -> DesignerProfileData.quickOrderServiceTypes.first()
            }
        )
    }

    val sheetTitle = when (target) {
        is WhatsAppFormTarget.SinglePackage -> target.pkg.title
        is WhatsAppFormTarget.MultiQuote -> "طلب باقة خدمات مجمعة (${target.packages.size})"
        is WhatsAppFormTarget.ServiceInquiry -> target.service.title
        is WhatsAppFormTarget.GeneralService -> "نموذج طلب خدمة عبر واتساب"
    }

    val serviceTypeBadge = when (target) {
        is WhatsAppFormTarget.SinglePackage -> target.pkg.category.arabicLabel
        is WhatsAppFormTarget.MultiQuote -> target.packages.map { it.category.arabicLabel }.distinct().joinToString(" • ")
        is WhatsAppFormTarget.ServiceInquiry -> target.service.title
        is WhatsAppFormTarget.GeneralService -> selectedGeneralService
    }

    val previewMessage = remember(target, selectedGeneralService, clientName, clientPhone, notes) {
        when (target) {
            is WhatsAppFormTarget.SinglePackage ->
                WhatsAppOrderLauncher.buildPackageOrderMessage(target.pkg, clientName, clientPhone, notes)
            is WhatsAppFormTarget.MultiQuote ->
                WhatsAppOrderLauncher.buildMultiPackageOrderMessage(target.packages, clientName, clientPhone, notes)
            is WhatsAppFormTarget.ServiceInquiry ->
                WhatsAppOrderLauncher.buildServiceInquiryMessage(target.service, clientName, clientPhone, notes)
            is WhatsAppFormTarget.GeneralService ->
                WhatsAppOrderLauncher.buildCustomBriefMessage(
                    clientName = clientName,
                    clientPhone = clientPhone,
                    selectedServices = listOf(selectedGeneralService),
                    brief = notes,
                )
        }
    }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        focusedBorderColor = BrandNeonCyan,
        unfocusedBorderColor = BrandNeonCyan.copy(alpha = 0.55f),
        focusedLabelColor = BrandNeonCyan,
        unfocusedLabelColor = BrandNeonCyan,
        focusedPlaceholderColor = BrandMutedText,
        unfocusedPlaceholderColor = BrandMutedText,
        cursorColor = BrandNeonCyan,
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = BrandPurpleSurfaceCompat,
        contentColor = BrandNeonCyan,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = sheetTitle,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White,
            )

            Surface(
                color = Color.Transparent,
                contentColor = BrandNeonCyan,
                shape = RoundedCornerShape(50),
                border = BorderStroke(
                    1.dp,
                    Brush.horizontalGradient(listOf(BrandNeonCyan, BrandNeonMagenta)),
                ),
            ) {
                Row(
                    modifier = Modifier
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    BrandNeonCyan.copy(alpha = 0.16f),
                                    BrandNeonMagenta.copy(alpha = 0.16f),
                                )
                            )
                        )
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "نوع الخدمة: $serviceTypeBadge",
                        style = MaterialTheme.typography.labelLarge,
                        color = BrandGoldYellow,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }

            if (target is WhatsAppFormTarget.GeneralService) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "اختر نوع الخدمة المطلوبة:",
                        style = MaterialTheme.typography.labelLarge,
                        color = BrandNeonCyan,
                        fontWeight = FontWeight.SemiBold,
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        DesignerProfileData.quickOrderServiceTypes.forEach { srv ->
                            val selected = selectedGeneralService == srv
                            FilterChip(
                                selected = selected,
                                onClick = { selectedGeneralService = srv },
                                label = {
                                    Text(
                                        text = srv,
                                        color = if (selected) BrandNeonCyan else Color.White,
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
                            )
                        }
                    }
                }
            }

            OutlinedTextField(
                value = clientName,
                onValueChange = { clientName = it },
                label = { Text(stringResource(R.string.client_name_label)) },
                placeholder = { Text(stringResource(R.string.client_name_placeholder)) },
                singleLine = true,
                colors = fieldColors,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("sheet_client_name_input"),
                shape = MaterialTheme.shapes.medium,
            )

            OutlinedTextField(
                value = clientPhone,
                onValueChange = { clientPhone = it },
                label = { Text(stringResource(R.string.client_phone_label)) },
                placeholder = { Text(stringResource(R.string.client_phone_placeholder)) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                colors = fieldColors,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("sheet_client_phone_input"),
                shape = MaterialTheme.shapes.medium,
            )

            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text(stringResource(R.string.project_brief_label)) },
                placeholder = { Text(stringResource(R.string.project_brief_placeholder)) },
                colors = fieldColors,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(96.dp)
                    .testTag("sheet_notes_input"),
                shape = MaterialTheme.shapes.medium,
            )

            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                contentColor = BrandNeonCyan,
                shape = MaterialTheme.shapes.medium,
                border = BorderStroke(
                    1.dp,
                    Brush.horizontalGradient(
                        listOf(BrandNeonCyan.copy(alpha = 0.5f), BrandNeonMagenta.copy(alpha = 0.5f))
                    ),
                ),
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "معاينة رسالة الطلب:",
                        style = MaterialTheme.typography.labelMedium,
                        color = BrandGoldYellow,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = previewMessage,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White,
                    )
                }
            }

            Button(
                onClick = {
                    when (target) {
                        is WhatsAppFormTarget.SinglePackage ->
                            onSubmitSinglePackage(target.pkg, clientName, clientPhone, notes)
                        is WhatsAppFormTarget.MultiQuote ->
                            onSubmitMultiQuote(clientName, clientPhone, notes)
                        is WhatsAppFormTarget.ServiceInquiry ->
                            onSubmitServiceInquiry(target.service, clientName, clientPhone, notes)
                        is WhatsAppFormTarget.GeneralService ->
                            onSubmitGeneralService(selectedGeneralService, clientName, clientPhone, notes)
                    }
                    onDismiss()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("confirm_whatsapp_order_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = WhatsAppDarkBg,
                    contentColor = BrandNeonCyan,
                ),
                border = BorderStroke(1.3.dp, WhatsAppCtaGreen),
                shape = RoundedCornerShape(50),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Chat,
                    contentDescription = null,
                    tint = WhatsAppCtaGreen,
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.send_order_whatsapp),
                    style = MaterialTheme.typography.titleMedium,
                    color = BrandNeonCyan,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}

private val BrandPurpleSurfaceCompat = Color(0xFF230C42)
