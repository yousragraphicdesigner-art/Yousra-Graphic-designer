package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.model.AlbumGroup
import com.example.model.DesignSpecialtyItem
import com.example.model.DesignerProfileData
import com.example.model.WorkAlbumItem
import com.example.ui.StudioUiState
import com.example.ui.components.WhatsAppClientOrderSheet
import com.example.ui.components.WhatsAppFormTarget
import com.example.ui.theme.BrandDeepNight
import com.example.ui.theme.BrandGoldYellow
import com.example.ui.theme.BrandNeonCyan
import com.example.ui.theme.BrandNeonMagenta
import com.example.ui.theme.BrandPurpleBg
import com.example.ui.theme.BrandPurpleCard
import com.example.ui.theme.BrandPurpleCardHigh
import com.example.ui.theme.BrandPurpleSurface
import com.example.ui.theme.BrandVioletGlow
import com.example.ui.theme.PlusJakartaFontFamily
import com.example.ui.theme.WhatsAppCtaGreen
import com.example.ui.theme.WhatsAppDarkBg
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WorkSamplesScreen(
    uiState: StudioUiState,
    onOpenSampleLink: (String) -> Unit,
    onSubmitSampleOrder: (serviceType: String, clientName: String, clientPhone: String, notes: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var selectedGroup by rememberSaveable { mutableStateOf(AlbumGroup.BRANDING) }
    var activeViewerAlbum by remember { mutableStateOf<WorkAlbumItem?>(null) }
    var activeSpecialtyDialog by remember { mutableStateOf<DesignSpecialtyItem?>(null) }
    var activeOrderServiceType by remember { mutableStateOf<String?>(null) }

    val allAlbums = DesignerProfileData.workAlbums
    val visibleAlbums = remember(selectedGroup) {
        allAlbums.filter { it.group == selectedGroup }
    }

    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
        ) {
            Text(
                text = stringResource(R.string.samples_title),
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = stringResource(R.string.samples_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = BrandNeonCyan,
            )
            Spacer(modifier = Modifier.height(10.dp))

            // Album Group Filter Tabs (White / Neon Turquoise, no "ALL" tab)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                AlbumGroup.entries.forEach { group ->
                    val isSelected = selectedGroup == group
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedGroup = group },
                        label = {
                            Text(
                                text = group.arabicLabel,
                                color = if (isSelected) BrandNeonCyan else Color.White,
                                fontSize = 12.sp,
                                maxLines = 1,
                                softWrap = false,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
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
                            selected = isSelected,
                            selectedBorderColor = BrandNeonCyan,
                            borderColor = BrandNeonCyan.copy(alpha = 0.45f),
                        ),
                        modifier = Modifier.testTag("album_group_${group.name.lowercase()}"),
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            items(visibleAlbums, key = { it.id }) { album ->
                VisualAlbumCard(
                    album = album,
                    onOpenViewer = { activeViewerAlbum = album },
                    onOpenBehance = { onOpenSampleLink(album.platformUrl) },
                    onOrderSimilar = { activeOrderServiceType = album.serviceTypeForOrder },
                )
            }

            // Extra 32 Specialized Works Grid (linked to Behance & WhatsApp)
            item {
                ExtraSpecialtiesCard(
                    onSelectSpecialty = { specialty -> activeSpecialtyDialog = specialty },
                )
            }

            // Social Portfolios Strip & Hub CTA
            item {
                SocialPortfolioLinksCard(
                    onOpenLink = onOpenSampleLink,
                )
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }

    activeViewerAlbum?.let { initialAlbum ->
        val startIndex = allAlbums.indexOfFirst { it.id == initialAlbum.id }.coerceAtLeast(0)
        FullscreenAlbumViewerDialog(
            albums = allAlbums,
            initialPage = startIndex,
            onDismiss = { activeViewerAlbum = null },
            onOpenPlatform = onOpenSampleLink,
            onOrderSimilar = { album ->
                activeViewerAlbum = null
                activeOrderServiceType = album.serviceTypeForOrder
            },
        )
    }

    activeSpecialtyDialog?.let { specialty ->
        AlertDialog(
            onDismissRequest = { activeSpecialtyDialog = null },
            containerColor = BrandPurpleSurface,
            titleContentColor = Color.White,
            textContentColor = BrandNeonCyan,
            title = {
                Text(
                    text = specialty.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                )
            },
            text = {
                Text(
                    text = "يمكنك مشاهدة نماذج «${specialty.name}» في مجلدات Behance الرسمية أو طلب تصميم مماثل مباشرة عبر واتساب.",
                    style = MaterialTheme.typography.bodySmall,
                    color = BrandNeonCyan,
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        activeSpecialtyDialog = null
                        onOpenSampleLink(specialty.behanceUrl)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrandPurpleCardHigh,
                        contentColor = BrandGoldYellow,
                    ),
                    border = BorderStroke(1.dp, BrandGoldYellow),
                    shape = RoundedCornerShape(50),
                ) {
                    Icon(
                        imageVector = Icons.Default.OpenInNew,
                        contentDescription = null,
                        tint = BrandGoldYellow,
                        modifier = Modifier.size(15.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "فتح على Behance",
                        color = BrandGoldYellow,
                        fontWeight = FontWeight.Bold,
                    )
                }
            },
            dismissButton = {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    TextButton(onClick = { activeSpecialtyDialog = null }) {
                        Text("إغلاق", color = Color.White)
                    }
                    Button(
                        onClick = {
                            val chosen = specialty.name
                            activeSpecialtyDialog = null
                            activeOrderServiceType = chosen
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhatsAppDarkBg,
                            contentColor = BrandNeonCyan,
                        ),
                        border = BorderStroke(1.dp, WhatsAppCtaGreen),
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
                            text = "اطلب واتساب",
                            color = BrandNeonCyan,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            },
        )
    }

    activeOrderServiceType?.let { serviceType ->
        WhatsAppClientOrderSheet(
            target = WhatsAppFormTarget.GeneralService(serviceType),
            initialClientName = uiState.orderClientName,
            initialClientPhone = uiState.orderClientPhone,
            onSubmitSinglePackage = { _, _, _, _ -> },
            onSubmitMultiQuote = { _, _, _ -> },
            onSubmitServiceInquiry = { _, _, _, _ -> },
            onSubmitGeneralService = onSubmitSampleOrder,
            onDismiss = { activeOrderServiceType = null },
        )
    }
}

@Composable
private fun VisualAlbumCard(
    album: WorkAlbumItem,
    onOpenViewer: () -> Unit,
    onOpenBehance: () -> Unit,
    onOrderSimilar: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("work_album_card_${album.id}"),
        shape = MaterialTheme.shapes.large,
        color = Color.Transparent,
        contentColor = Color.White,
        border = BorderStroke(
            1.2.dp,
            Brush.linearGradient(
                listOf(BrandNeonCyan.copy(alpha = 0.65f), BrandNeonMagenta.copy(alpha = 0.65f))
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
                            BrandPurpleCardHigh.copy(alpha = 0.9f),
                            BrandVioletGlow.copy(alpha = 0.55f),
                        )
                    )
                )
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            // Album Artwork Preview Board (Tap to open Fullscreen Zoomable Viewer)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1080f / 1166f)
                    .clip(MaterialTheme.shapes.medium)
                    .background(BrandDeepNight)
                    .clickable(onClick = onOpenViewer)
                    .testTag("album_artwork_${album.id}"),
            ) {
                Image(
                    painter = painterResource(id = drawableForAlbum(album.id)),
                    contentDescription = album.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )

                // Top Badges Overlay
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter)
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        color = BrandDeepNight.copy(alpha = 0.88f),
                        contentColor = BrandGoldYellow,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, BrandGoldYellow.copy(alpha = 0.8f)),
                    ) {
                        Text(
                            text = album.countBadge,
                            color = BrandGoldYellow,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        )
                    }

                    Surface(
                        color = BrandDeepNight.copy(alpha = 0.88f),
                        contentColor = BrandNeonCyan,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, BrandNeonCyan.copy(alpha = 0.8f)),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Default.ZoomIn,
                                contentDescription = null,
                                tint = BrandNeonCyan,
                                modifier = Modifier.size(14.dp),
                            )
                            Text(
                                text = "تكبير الألبوم",
                                color = BrandNeonCyan,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                            )
                        }
                    }
                }
            }

            // Album Title + Behance Folder Quick Link Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = album.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = album.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = BrandNeonCyan,
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    color = BrandDeepNight,
                    contentColor = BrandGoldYellow,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, BrandGoldYellow.copy(alpha = 0.8f)),
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onOpenBehance)
                        .testTag("album_behance_badge_${album.id}"),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = album.platformName,
                            fontFamily = PlusJakartaFontFamily,
                            color = BrandGoldYellow,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                        )
                        Icon(
                            imageVector = Icons.Default.OpenInNew,
                            contentDescription = "فتح على Behance",
                            tint = BrandGoldYellow,
                            modifier = Modifier.size(13.dp),
                        )
                    }
                }
            }

            Surface(
                color = MaterialTheme.colorScheme.surface,
                contentColor = Color.White,
                shape = MaterialTheme.shapes.medium,
                border = BorderStroke(1.dp, BrandNeonCyan.copy(alpha = 0.35f)),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    album.highlights.forEach { bullet ->
                        Row(verticalAlignment = Alignment.Top) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = WhatsAppCtaGreen,
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(15.dp),
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = bullet,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White,
                            )
                        }
                    }
                }
            }

            // Side-by-Side Single-Line Compact Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                OutlinedButton(
                    onClick = onOpenViewer,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .testTag("open_album_btn_${album.id}"),
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                    border = BorderStroke(
                        1.dp,
                        Brush.horizontalGradient(listOf(BrandNeonCyan, BrandGoldYellow)),
                    ),
                ) {
                    Icon(
                        imageVector = Icons.Default.ZoomIn,
                        contentDescription = null,
                        tint = BrandNeonCyan,
                        modifier = Modifier.size(14.dp),
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = stringResource(R.string.view_work_samples),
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
                    onClick = onOrderSimilar,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .testTag("order_album_btn_${album.id}"),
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
                        text = stringResource(R.string.request_sample_whatsapp),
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ExtraSpecialtiesCard(
    onSelectSpecialty: (DesignSpecialtyItem) -> Unit,
) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = Color.Transparent,
        contentColor = Color.White,
        border = BorderStroke(
            1.dp,
            Brush.horizontalGradient(listOf(BrandNeonCyan.copy(alpha = 0.55f), BrandGoldYellow.copy(alpha = 0.55f))),
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(listOf(BrandPurpleCard, BrandPurpleCardHigh))
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = BrandGoldYellow,
                    modifier = Modifier.size(20.dp),
                )
                Column {
                    Text(
                        text = "للمزيد من أعمال التصميم المختلفة",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "اضغط على أي تخصص لفتحه على Behance أو طلب عمل مماثل",
                        style = MaterialTheme.typography.bodySmall,
                        color = BrandGoldYellow,
                    )
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                DesignerProfileData.extraDesignSpecialties.forEach { specialty ->
                    Surface(
                        color = BrandPurpleCardHigh,
                        contentColor = Color.White,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, BrandNeonCyan.copy(alpha = 0.5f)),
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable { onSelectSpecialty(specialty) },
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = specialty.name,
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                            )
                            Icon(
                                imageVector = Icons.Default.OpenInNew,
                                contentDescription = null,
                                tint = BrandGoldYellow,
                                modifier = Modifier.size(11.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SocialPortfolioLinksCard(
    onOpenLink: (String) -> Unit,
) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = Color.Transparent,
        contentColor = Color.White,
        border = BorderStroke(
            1.dp,
            Brush.horizontalGradient(listOf(BrandNeonCyan, BrandNeonMagenta)),
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(BrandPurpleCard, BrandPurpleCardHigh)))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = "تصفح المزيد من الألبومات على منصاتنا الرسمية",
                style = MaterialTheme.typography.titleSmall,
                color = Color.White,
                fontWeight = FontWeight.Bold,
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                DesignerProfileData.socialChannels.forEach { channel ->
                    Surface(
                        color = BrandDeepNight,
                        contentColor = Color.White,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(
                            1.dp,
                            Brush.horizontalGradient(listOf(BrandNeonCyan, BrandGoldYellow)),
                        ),
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable { onOpenLink(channel.url) }
                            .testTag("samples_platform_${channel.name.lowercase()}"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            Text(
                                text = channel.name,
                                fontFamily = PlusJakartaFontFamily,
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                            )
                            Icon(
                                imageVector = Icons.Default.OpenInNew,
                                contentDescription = null,
                                tint = BrandGoldYellow,
                                modifier = Modifier.size(13.dp),
                            )
                        }
                    }
                }
            }

            Button(
                onClick = { onOpenLink(DesignerProfileData.SOCIAL_HUB_URL) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("samples_open_reach_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BrandPurpleCardHigh,
                    contentColor = BrandNeonCyan,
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
                    tint = BrandGoldYellow,
                    modifier = Modifier.size(17.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.open_all_social_links),
                    color = BrandNeonCyan,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}

@Composable
private fun FullscreenAlbumViewerDialog(
    albums: List<WorkAlbumItem>,
    initialPage: Int,
    onDismiss: () -> Unit,
    onOpenPlatform: (String) -> Unit,
    onOrderSimilar: (WorkAlbumItem) -> Unit,
) {
    val pagerState = rememberPagerState(initialPage = initialPage, pageCount = { albums.size })
    val scope = rememberCoroutineScope()
    val currentAlbum = albums[pagerState.currentPage]
    var isZoomed by remember(pagerState.currentPage) { mutableStateOf(false) }
    var panX by remember(pagerState.currentPage) { mutableFloatStateOf(0f) }
    var panY by remember(pagerState.currentPage) { mutableFloatStateOf(0f) }
    val scale by animateFloatAsState(
        targetValue = if (isZoomed) 2.1f else 1f,
        label = "album_zoom_scale",
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BrandDeepNight)
                .statusBarsPadding(),
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top Viewer Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(BrandPurpleBg.copy(alpha = 0.95f))
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("viewer_close_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إغلاق",
                            tint = BrandNeonCyan,
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = currentAlbum.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = "ألبوم ${pagerState.currentPage + 1} من ${albums.size} • اضغط مرتين للتكبير",
                            style = MaterialTheme.typography.labelSmall,
                            color = BrandGoldYellow,
                        )
                    }

                    IconButton(
                        onClick = {
                            isZoomed = !isZoomed
                            if (!isZoomed) {
                                panX = 0f
                                panY = 0f
                            }
                        },
                        modifier = Modifier.testTag("viewer_zoom_button"),
                    ) {
                        Icon(
                            imageVector = if (isZoomed) Icons.Default.ZoomOut else Icons.Default.ZoomIn,
                            contentDescription = "تكبير / تصغير",
                            tint = BrandGoldYellow,
                        )
                    }
                }

                // Swipeable Album Pager
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center,
                ) {
                    HorizontalPager(
                        state = pagerState,
                        userScrollEnabled = !isZoomed,
                        modifier = Modifier.fillMaxSize(),
                    ) { pageIndex ->
                        val album = albums[pageIndex]
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 8.dp, vertical = 8.dp)
                                .pointerInput(pageIndex, isZoomed) {
                                    detectTapGestures(
                                        onDoubleTap = {
                                            isZoomed = !isZoomed
                                            if (!isZoomed) {
                                                panX = 0f
                                                panY = 0f
                                            }
                                        }
                                    )
                                }
                                .then(
                                    if (isZoomed) {
                                        Modifier.pointerInput(pageIndex, isZoomed) {
                                            detectDragGestures { change, dragAmount ->
                                                change.consume()
                                                val maxOffsetX = size.width * 0.55f
                                                val maxOffsetY = size.height * 0.55f
                                                panX = (panX + dragAmount.x).coerceIn(-maxOffsetX, maxOffsetX)
                                                panY = (panY + dragAmount.y).coerceIn(-maxOffsetY, maxOffsetY)
                                            }
                                        }
                                    } else {
                                        Modifier
                                    }
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            Image(
                                painter = painterResource(id = drawableForAlbum(album.id)),
                                contentDescription = album.title,
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .graphicsLayer {
                                        scaleX = scale
                                        scaleY = scale
                                        translationX = if (isZoomed) panX else 0f
                                        translationY = if (isZoomed) panY else 0f
                                    },
                            )
                        }
                    }

                    // Previous / Next Floating Controls
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.Center)
                            .padding(horizontal = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        if (pagerState.currentPage > 0) {
                            Surface(
                                shape = CircleShape,
                                color = BrandDeepNight.copy(alpha = 0.78f),
                                contentColor = BrandNeonCyan,
                                border = BorderStroke(1.dp, BrandNeonCyan.copy(alpha = 0.7f)),
                            ) {
                                IconButton(
                                    onClick = {
                                        isZoomed = false
                                        scope.launch {
                                            pagerState.animateScrollToPage(pagerState.currentPage - 1)
                                        }
                                    },
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "الألبوم السابق",
                                        tint = BrandNeonCyan,
                                    )
                                }
                            }
                        } else {
                            Spacer(modifier = Modifier.size(40.dp))
                        }

                        if (pagerState.currentPage < albums.lastIndex) {
                            Surface(
                                shape = CircleShape,
                                color = BrandDeepNight.copy(alpha = 0.78f),
                                contentColor = BrandNeonCyan,
                                border = BorderStroke(1.dp, BrandNeonCyan.copy(alpha = 0.7f)),
                            ) {
                                IconButton(
                                    onClick = {
                                        isZoomed = false
                                        scope.launch {
                                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                                        }
                                    },
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = "الألبوم التالي",
                                        tint = BrandNeonCyan,
                                    )
                                }
                            }
                        } else {
                            Spacer(modifier = Modifier.size(40.dp))
                        }
                    }
                }

                // Bottom Action Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(BrandPurpleBg.copy(alpha = 0.96f))
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    OutlinedButton(
                        onClick = { onOpenPlatform(currentAlbum.platformUrl) },
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp),
                        shape = RoundedCornerShape(50),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                        border = BorderStroke(
                            1.dp,
                            Brush.horizontalGradient(listOf(BrandNeonCyan, BrandGoldYellow)),
                        ),
                    ) {
                        Icon(
                            imageVector = Icons.Default.OpenInNew,
                            contentDescription = null,
                            tint = BrandGoldYellow,
                            modifier = Modifier.size(14.dp),
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "المزيد على ${currentAlbum.platformName}",
                            color = BrandGoldYellow,
                            fontSize = 11.sp,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis,
                            fontWeight = FontWeight.Bold,
                        )
                    }

                    Button(
                        onClick = { onOrderSimilar(currentAlbum) },
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp),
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
                            text = stringResource(R.string.request_sample_whatsapp),
                            color = BrandNeonCyan,
                            fontSize = 11.sp,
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
}

@DrawableRes
private fun drawableForAlbum(albumId: String): Int = when (albumId) {
    "album_logos" -> R.drawable.album_logos
    "album_typography" -> R.drawable.album_typography
    "album_branding" -> R.drawable.album_branding
    "album_identity_trendify" -> R.drawable.album_identity_trendify
    "album_social" -> R.drawable.album_social
    "album_instagram" -> R.drawable.album_instagram
    "album_portfolio" -> R.drawable.album_portfolio
    "album_apparel" -> R.drawable.album_apparel
    "album_print" -> R.drawable.album_print
    "album_outdoor" -> R.drawable.album_outdoor
    "album_websites" -> R.drawable.album_websites
    else -> R.drawable.album_reviews
}
