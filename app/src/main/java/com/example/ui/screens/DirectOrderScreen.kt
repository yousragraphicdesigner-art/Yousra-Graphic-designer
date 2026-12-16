package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.DesignerProfileData
import com.example.model.WhatsAppTarget
import com.example.ui.StudioUiState
import com.example.ui.theme.BrandGoldYellow
import com.example.ui.theme.BrandMutedText
import com.example.ui.theme.BrandNeonCyan
import com.example.ui.theme.BrandNeonMagenta
import com.example.ui.theme.BrandPurpleCard
import com.example.ui.theme.BrandPurpleCardHigh
import com.example.ui.theme.BrandVioletGlow
import com.example.ui.theme.WhatsAppCtaGreen
import com.example.ui.theme.WhatsAppDarkBg
import com.example.util.WhatsAppOrderLauncher

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DirectOrderScreen(
    uiState: StudioUiState,
    onClientNameChange: (String) -> Unit,
    onClientPhoneChange: (String) -> Unit,
    onToggleServiceType: (String) -> Unit,
    onBriefChange: (String) -> Unit,
    onPreferredTargetSelected: (WhatsAppTarget) -> Unit,
    onSendOrderClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val livePreview = WhatsAppOrderLauncher.buildCustomBriefMessage(
        clientName = uiState.orderClientName,
        clientPhone = uiState.orderClientPhone,
        selectedServices = uiState.orderSelectedServices.toList(),
        brief = uiState.orderBriefText,
    )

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

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Column {
            Text(
                text = stringResource(R.string.order_title),
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.order_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = BrandNeonCyan,
            )
        }

        // Work Terms Summary Card
        Surface(
            shape = MaterialTheme.shapes.medium,
            color = Color.Transparent,
            contentColor = BrandNeonCyan,
            border = BorderStroke(
                1.dp,
                Brush.horizontalGradient(listOf(BrandGoldYellow.copy(alpha = 0.65f), BrandNeonMagenta.copy(alpha = 0.5f))),
            ),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(listOf(BrandPurpleCard, BrandPurpleCardHigh))
                    )
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = BrandGoldYellow,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "ملخص أساسيات العمل:",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = BrandGoldYellow,
                    )
                }
                Text(
                    text = "• الدفع مقدم • الحجز مقدماً • أقصى عدد للتعديلات 3 مرات\n• مواعيد العمل من 10 صباحاً لـ 5 مساءً (الجمعة والسبت إجازة)",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White,
                )
            }
        }

        // Form Card
        Surface(
            shape = MaterialTheme.shapes.large,
            color = Color.Transparent,
            contentColor = BrandNeonCyan,
            border = BorderStroke(
                1.dp,
                Brush.linearGradient(listOf(BrandNeonCyan.copy(alpha = 0.55f), BrandNeonMagenta.copy(alpha = 0.55f))),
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
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                StepLabelRow(stepNumber = "1", title = stringResource(R.string.client_name_label))
                OutlinedTextField(
                    value = uiState.orderClientName,
                    onValueChange = onClientNameChange,
                    placeholder = { Text(stringResource(R.string.client_name_placeholder)) },
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("order_client_name_input"),
                    shape = MaterialTheme.shapes.medium,
                )

                StepLabelRow(stepNumber = "2", title = stringResource(R.string.client_phone_label))
                OutlinedTextField(
                    value = uiState.orderClientPhone,
                    onValueChange = onClientPhoneChange,
                    placeholder = { Text(stringResource(R.string.client_phone_placeholder)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("order_client_phone_input"),
                    shape = MaterialTheme.shapes.medium,
                )

                StepLabelRow(stepNumber = "3", title = stringResource(R.string.service_type_label))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    DesignerProfileData.quickOrderServiceTypes.forEach { service ->
                        val selected = service in uiState.orderSelectedServices
                        FilterChip(
                            selected = selected,
                            onClick = { onToggleServiceType(service) },
                            label = {
                                Text(
                                    text = service,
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
                            modifier = Modifier.testTag("service_chip_$service"),
                        )
                    }
                }

                StepLabelRow(stepNumber = "4", title = stringResource(R.string.project_brief_label))
                OutlinedTextField(
                    value = uiState.orderBriefText,
                    onValueChange = onBriefChange,
                    placeholder = { Text(stringResource(R.string.project_brief_placeholder)) },
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .testTag("order_brief_input"),
                    shape = MaterialTheme.shapes.medium,
                )

                StepLabelRow(stepNumber = "5", title = stringResource(R.string.target_whatsapp_label))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    WhatsAppTarget.entries.forEach { target ->
                        val selected = uiState.preferences.preferredTarget == target
                        FilterChip(
                            selected = selected,
                            onClick = { onPreferredTargetSelected(target) },
                            label = {
                                Text(
                                    text = target.arabicLabel,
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
                            modifier = Modifier
                                .weight(1f)
                                .testTag("order_target_${target.name.lowercase()}"),
                        )
                    }
                }
            }
        }

        // Live Message Preview
        Surface(
            shape = MaterialTheme.shapes.medium,
            color = BrandPurpleCard,
            contentColor = BrandNeonCyan,
            border = BorderStroke(
                1.dp,
                Brush.horizontalGradient(listOf(BrandNeonCyan.copy(alpha = 0.5f), BrandNeonMagenta.copy(alpha = 0.5f))),
            ),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = "معاينة رسالة الطلب التي ستصل إلى واتساب:",
                    style = MaterialTheme.typography.labelMedium,
                    color = BrandGoldYellow,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = livePreview,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White,
                )
            }
        }

        Button(
            onClick = onSendOrderClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("send_custom_order_button"),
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
                modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.send_order_whatsapp),
                style = MaterialTheme.typography.titleMedium,
                color = BrandNeonCyan,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun StepLabelRow(
    stepNumber: String,
    title: String,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Surface(
            shape = CircleShape,
            color = BrandPurpleCardHigh,
            contentColor = BrandNeonCyan,
            border = BorderStroke(1.dp, Brush.linearGradient(listOf(BrandNeonCyan, BrandNeonMagenta))),
            modifier = Modifier.size(24.dp),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = stepNumber,
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandNeonCyan,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = Color.White,
        )
    }
}
