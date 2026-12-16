package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AlternateEmail
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DesignServices
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Rule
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
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.DesignerProfileData
import com.example.ui.components.NeonToolRow
import com.example.ui.components.SectionHeaderBadge
import com.example.ui.components.StudioHeroCard
import com.example.ui.theme.BrandCoralRed
import com.example.ui.theme.BrandGoldYellow
import com.example.ui.theme.BrandMidOrchid
import com.example.ui.theme.BrandNeonCyan
import com.example.ui.theme.BrandNeonMagenta
import com.example.ui.theme.BrandPurpleCard
import com.example.ui.theme.BrandPurpleCardHigh
import com.example.ui.theme.BrandVioletGlow
import com.example.ui.theme.PlusJakartaFontFamily
import com.example.ui.theme.WhatsAppCtaGreen
import com.example.ui.theme.WhatsAppDarkBg

private enum class CvSectionTab(val label: String) {
    ABOUT("نبذة عني"),
    TOOLS_SKILLS("البرامج والمهارات"),
    WEB_AI("الويب والذكاء"),
    WORK_TERMS("أساسيات العمل"),
}

@Composable
fun CvScreen(
    onOpenWhatsAppForm: () -> Unit,
    onOpenSocialLink: (String) -> Unit,
    onNavigateToPricing: () -> Unit,
    onNavigateToOrder: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var selectedTab by rememberSaveable { mutableStateOf(CvSectionTab.ABOUT) }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            CvSectionTab.entries.forEach { tab ->
                val isSelected = selectedTab == tab
                FilterChip(
                    selected = isSelected,
                    onClick = { selectedTab = tab },
                    label = {
                        Text(
                            text = tab.label,
                            color = if (isSelected) BrandNeonCyan else Color.White,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        )
                    },
                    shape = RoundedCornerShape(50),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BrandPurpleCardHigh,
                        selectedLabelColor = BrandNeonCyan,
                        containerColor = BrandPurpleCard,
                        labelColor = Color.White,
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = isSelected,
                        selectedBorderColor = BrandNeonCyan,
                        borderColor = BrandNeonCyan.copy(alpha = 0.45f),
                    ),
                    modifier = Modifier.testTag("cv_tab_${tab.name.lowercase()}"),
                )
            }
        }

        AnimatedContent(
            targetState = selectedTab,
            label = "cv_tab_content",
            modifier = Modifier.weight(1f),
        ) { currentTab ->
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                when (currentTab) {
                    CvSectionTab.ABOUT -> {
                        item {
                            StudioHeroCard(
                                onOpenWhatsAppFormClick = onOpenWhatsAppForm,
                                onOpenSocialHubClick = { onOpenSocialLink(DesignerProfileData.SOCIAL_HUB_URL) },
                            )
                        }

                        item {
                            AboutSectionCard(onNavigateToPricing = onNavigateToPricing)
                        }

                        item {
                            OfficialSocialCard(onOpenSocialLink = onOpenSocialLink)
                        }
                    }

                    CvSectionTab.TOOLS_SKILLS -> {
                        item {
                            BlendedGradientCard(
                                borderBrush = Brush.linearGradient(listOf(BrandNeonCyan, BrandNeonMagenta)),
                            ) {
                                SectionHeaderBadge(
                                    title = stringResource(R.string.cv_programs_title),
                                    subtitle = DesignerProfileData.EXPERIENCE_SPAN,
                                    icon = Icons.Default.DesignServices,
                                    accentColor = BrandNeonCyan,
                                )
                                DesignerProfileData.softwareTools.forEach { tool ->
                                    NeonToolRow(
                                        tool = tool,
                                        accentStart = BrandCoralRed,
                                        accentEnd = BrandNeonMagenta,
                                    )
                                }
                            }
                        }

                        item {
                            SkillsGridCard()
                        }
                    }

                    CvSectionTab.WEB_AI -> {
                        item {
                            BlendedGradientCard(
                                borderBrush = Brush.linearGradient(listOf(BrandNeonCyan, BrandMidOrchid)),
                            ) {
                                SectionHeaderBadge(
                                    title = stringResource(R.string.cv_web_title),
                                    subtitle = DesignerProfileData.EXPERIENCE_SPAN,
                                    icon = Icons.Default.Language,
                                    accentColor = BrandNeonCyan,
                                )
                                DesignerProfileData.webTools.forEach { tool ->
                                    NeonToolRow(
                                        tool = tool,
                                        accentStart = BrandNeonCyan,
                                        accentEnd = BrandNeonMagenta,
                                    )
                                }
                            }
                        }

                        item {
                            BlendedGradientCard(
                                borderBrush = Brush.linearGradient(listOf(BrandNeonMagenta, BrandGoldYellow)),
                            ) {
                                SectionHeaderBadge(
                                    title = stringResource(R.string.cv_ai_title),
                                    subtitle = DesignerProfileData.EXPERIENCE_SPAN,
                                    icon = Icons.Default.AutoAwesome,
                                    accentColor = BrandNeonMagenta,
                                )
                                DesignerProfileData.aiTools.forEach { tool ->
                                    NeonToolRow(
                                        tool = tool,
                                        accentStart = BrandNeonMagenta,
                                        accentEnd = BrandGoldYellow,
                                    )
                                }
                            }
                        }
                    }

                    CvSectionTab.WORK_TERMS -> {
                        item {
                            WorkTermsWrittenCard(
                                onOpenWhatsAppForm = onOpenWhatsAppForm,
                                onNavigateToOrder = onNavigateToOrder,
                            )
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(14.dp)) }
            }
        }
    }
}

@Composable
private fun BlendedGradientCard(
    borderBrush: Brush = Brush.linearGradient(
        listOf(BrandNeonCyan.copy(alpha = 0.45f), BrandNeonMagenta.copy(alpha = 0.45f))
    ),
    content: @Composable () -> Unit,
) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = Color.Transparent,
        contentColor = BrandNeonCyan,
        border = BorderStroke(1.dp, borderBrush),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(
                            BrandPurpleCard,
                            BrandPurpleCardHigh.copy(alpha = 0.9f),
                            BrandVioletGlow.copy(alpha = 0.55f),
                        )
                    )
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            content()
        }
    }
}

@Composable
private fun AboutSectionCard(
    onNavigateToPricing: () -> Unit,
) {
    BlendedGradientCard(
        borderBrush = Brush.linearGradient(listOf(BrandGoldYellow.copy(alpha = 0.55f), BrandNeonMagenta.copy(alpha = 0.5f))),
    ) {
        SectionHeaderBadge(
            title = stringResource(R.string.cv_about_title),
            subtitle = "${DesignerProfileData.DESIGNER_BRAND_TITLE} • ${DesignerProfileData.EXPERIENCE_AR}",
            icon = Icons.Default.Person,
            accentColor = BrandGoldYellow,
        )

        DesignerProfileData.aboutBullets.forEachIndexed { index, bullet ->
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                contentColor = BrandNeonCyan,
                border = BorderStroke(1.dp, BrandNeonCyan.copy(alpha = 0.35f)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    Surface(
                        shape = CircleShape,
                        color = BrandPurpleCardHigh,
                        contentColor = BrandNeonCyan,
                        border = BorderStroke(
                            1.dp,
                            Brush.linearGradient(listOf(BrandNeonCyan, BrandNeonMagenta)),
                        ),
                        modifier = Modifier.size(26.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "${index + 1}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = BrandNeonCyan,
                            )
                        }
                    }
                    Text(
                        text = bullet,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        OutlinedButton(
            onClick = onNavigateToPricing,
            modifier = Modifier
                .fillMaxWidth()
                .height(46.dp),
            shape = RoundedCornerShape(50),
            border = BorderStroke(
                1.2.dp,
                Brush.horizontalGradient(listOf(BrandGoldYellow, BrandNeonMagenta)),
            ),
        ) {
            Text(
                text = "تصفح قائمة الأسعار والباقات",
                color = BrandGoldYellow,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SkillsGridCard() {
    BlendedGradientCard(
        borderBrush = Brush.linearGradient(listOf(BrandNeonMagenta.copy(alpha = 0.6f), BrandNeonCyan.copy(alpha = 0.6f))),
    ) {
        SectionHeaderBadge(
            title = stringResource(R.string.cv_skills_title),
            subtitle = DesignerProfileData.EXPERIENCE_SPAN,
            icon = Icons.Default.CheckCircle,
            accentColor = BrandNeonMagenta,
        )

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            maxItemsInEachRow = 2,
            modifier = Modifier.fillMaxWidth(),
        ) {
            DesignerProfileData.skillsList.forEach { skill ->
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    contentColor = BrandNeonCyan,
                    shape = MaterialTheme.shapes.medium,
                    border = BorderStroke(1.dp, BrandNeonCyan.copy(alpha = 0.35f)),
                    modifier = Modifier.weight(1f),
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = skill,
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp)
                                .clip(RoundedCornerShape(50))
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(BrandNeonMagenta, BrandNeonCyan, BrandGoldYellow)
                                    )
                                )
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WorkTermsWrittenCard(
    onOpenWhatsAppForm: () -> Unit,
    onNavigateToOrder: () -> Unit,
) {
    BlendedGradientCard(
        borderBrush = Brush.linearGradient(listOf(BrandGoldYellow.copy(alpha = 0.65f), BrandNeonCyan.copy(alpha = 0.5f))),
    ) {
        SectionHeaderBadge(
            title = stringResource(R.string.cv_terms_title),
            subtitle = "الالتزامات والمواعيد المعتمدة لتنفيذ كافة الخدمات",
            icon = Icons.Default.Rule,
            accentColor = BrandGoldYellow,
        )

        DesignerProfileData.workTerms.forEachIndexed { index, term ->
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                contentColor = BrandNeonCyan,
                border = BorderStroke(1.dp, BrandNeonCyan.copy(alpha = 0.35f)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Surface(
                        shape = CircleShape,
                        color = BrandPurpleCardHigh,
                        contentColor = BrandGoldYellow,
                        border = BorderStroke(1.dp, BrandGoldYellow.copy(alpha = 0.75f)),
                        modifier = Modifier.size(28.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "${index + 1}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = BrandGoldYellow,
                            )
                        }
                    }
                    Text(
                        text = term,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            OutlinedButton(
                onClick = onNavigateToOrder,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, BrandNeonCyan.copy(alpha = 0.7f)),
            ) {
                Icon(
                    imageVector = Icons.Default.EditNote,
                    contentDescription = null,
                    tint = BrandNeonCyan,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("بريف التصميم", color = BrandNeonCyan)
            }

            Button(
                onClick = onOpenWhatsAppForm,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = WhatsAppDarkBg,
                    contentColor = BrandNeonCyan,
                ),
                border = BorderStroke(1.2.dp, WhatsAppCtaGreen),
                shape = RoundedCornerShape(50),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Chat,
                    contentDescription = null,
                    tint = WhatsAppCtaGreen,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("حجز عبر واتساب", color = BrandNeonCyan, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun OfficialSocialCard(
    onOpenSocialLink: (String) -> Unit,
) {
    BlendedGradientCard(
        borderBrush = Brush.linearGradient(listOf(BrandNeonCyan, BrandNeonMagenta)),
    ) {
        SectionHeaderBadge(
            title = stringResource(R.string.cv_social_title),
            subtitle = DesignerProfileData.SOCIAL_HANDLE,
            icon = Icons.Default.AlternateEmail,
            accentColor = BrandNeonMagenta,
        )

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            DesignerProfileData.socialChannels.forEach { channel ->
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    contentColor = BrandNeonCyan,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(
                        1.dp,
                        Brush.horizontalGradient(listOf(BrandNeonCyan, BrandNeonMagenta)),
                    ),
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable { onOpenSocialLink(channel.url) }
                        .testTag("social_chip_${channel.name.lowercase()}"),
                ) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = channel.name,
                                fontFamily = PlusJakartaFontFamily,
                                style = MaterialTheme.typography.labelLarge,
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold,
                            )
                            Icon(
                                imageVector = Icons.Default.OpenInNew,
                                contentDescription = null,
                                tint = BrandNeonCyan,
                                modifier = Modifier.size(14.dp),
                            )
                        }
                    }
                }
            }
        }

        Button(
            onClick = { onOpenSocialLink(DesignerProfileData.SOCIAL_HUB_URL) },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("open_all_social_links_button"),
            colors = ButtonDefaults.buttonColors(
                containerColor = BrandPurpleCardHigh,
                contentColor = Color.White,
            ),
            border = BorderStroke(
                1.2.dp,
                Brush.horizontalGradient(listOf(BrandNeonCyan, BrandNeonMagenta, BrandGoldYellow)),
            ),
            shape = RoundedCornerShape(50),
        ) {
            Icon(
                imageVector = Icons.Default.OpenInNew,
                contentDescription = null,
                tint = BrandNeonCyan,
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.open_all_social_links),
                style = MaterialTheme.typography.labelLarge,
                color = BrandNeonCyan,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}
