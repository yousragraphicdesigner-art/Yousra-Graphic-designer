package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Collections
import androidx.compose.material.icons.filled.DesignServices
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Collections
import androidx.compose.material.icons.outlined.DesignServices
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.R
import com.example.model.DesignerProfileData
import com.example.ui.components.WhatsAppClientOrderSheet
import com.example.ui.components.WhatsAppFormTarget
import com.example.ui.screens.CvScreen
import com.example.ui.screens.DirectOrderScreen
import com.example.ui.screens.PortfolioScreen
import com.example.ui.screens.PriceListScreen
import com.example.ui.screens.WorkSamplesScreen
import com.example.ui.theme.BrandDeepNight
import com.example.ui.theme.BrandGoldYellow
import com.example.ui.theme.BrandNeonCyan
import com.example.ui.theme.BrandNeonMagenta
import com.example.ui.theme.BrandPurpleBg
import com.example.ui.theme.BrandPurpleCard
import com.example.ui.theme.BrandPurpleCardHigh
import com.example.ui.theme.BrandPurpleSurface
import com.example.ui.theme.OnWhatsAppCtaGreen
import com.example.ui.theme.PlusJakartaFontFamily
import com.example.ui.theme.WhatsAppCtaGreen
import com.example.ui.theme.WhatsAppDarkBg

object StudioRoutes {
    const val CV = "cv"
    const val PORTFOLIO = "portfolio"
    const val SAMPLES = "samples"
    const val PRICING = "pricing"
    const val ORDER = "order"
}

private data class StudioNavDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun YousraStudioApp(
    viewModel: StudioViewModel,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: StudioRoutes.CV
    var showQuickFormSheet by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is StudioEvent.ShowMessage -> snackbarHostState.showSnackbar(event.text)
            }
        }
    }

    val destinations = remember {
        listOf(
            StudioNavDestination(
                route = StudioRoutes.CV,
                labelRes = R.string.nav_cv,
                selectedIcon = Icons.Filled.Badge,
                unselectedIcon = Icons.Outlined.Badge,
                testTag = "nav_cv",
            ),
            StudioNavDestination(
                route = StudioRoutes.PORTFOLIO,
                labelRes = R.string.nav_portfolio,
                selectedIcon = Icons.Filled.DesignServices,
                unselectedIcon = Icons.Outlined.DesignServices,
                testTag = "nav_portfolio",
            ),
            StudioNavDestination(
                route = StudioRoutes.SAMPLES,
                labelRes = R.string.nav_samples,
                selectedIcon = Icons.Filled.Collections,
                unselectedIcon = Icons.Outlined.Collections,
                testTag = "nav_samples",
            ),
            StudioNavDestination(
                route = StudioRoutes.PRICING,
                labelRes = R.string.nav_pricing,
                selectedIcon = Icons.Filled.ReceiptLong,
                unselectedIcon = Icons.Outlined.ReceiptLong,
                testTag = "nav_pricing",
            ),
            StudioNavDestination(
                route = StudioRoutes.ORDER,
                labelRes = R.string.nav_order,
                selectedIcon = Icons.AutoMirrored.Filled.Send,
                unselectedIcon = Icons.AutoMirrored.Outlined.Send,
                testTag = "nav_order",
            ),
        )
    }

    val onNavigate: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            BrandDeepNight,
                            BrandPurpleBg,
                            BrandPurpleSurface,
                            BrandPurpleCard,
                        )
                    )
                )
        ) {
            val useNavRail = maxWidth >= 600.dp

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = Color.Transparent,
                contentColor = BrandNeonCyan,
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    Column {
                        TopAppBar(
                            title = {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        border = BorderStroke(
                                            width = 1.8.dp,
                                            brush = Brush.sweepGradient(listOf(BrandNeonCyan, BrandNeonMagenta, BrandNeonCyan)),
                                        ),
                                        modifier = Modifier.size(40.dp),
                                    ) {
                                        Image(
                                            painter = painterResource(id = R.drawable.yousra_logo_emblem),
                                            contentDescription = stringResource(R.string.app_name),
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize(),
                                        )
                                    }
                                    Column {
                                        Text(
                                            text = stringResource(R.string.app_name),
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                        )
                                        Text(
                                            text = DesignerProfileData.EXPERIENCE_EN,
                                            fontFamily = PlusJakartaFontFamily,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = BrandGoldYellow,
                                            fontWeight = FontWeight.SemiBold,
                                        )
                                    }
                                }
                            },
                            actions = {
                                Button(
                                    onClick = { showQuickFormSheet = true },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = WhatsAppDarkBg,
                                        contentColor = BrandNeonCyan,
                                    ),
                                    border = BorderStroke(1.dp, WhatsAppCtaGreen),
                                    shape = RoundedCornerShape(50),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                    modifier = Modifier
                                        .padding(end = 12.dp)
                                        .testTag("topbar_whatsapp_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.Chat,
                                        contentDescription = stringResource(R.string.contact_whatsapp),
                                        tint = WhatsAppCtaGreen,
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "واتساب",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = BrandNeonCyan,
                                        fontWeight = FontWeight.Bold,
                                    )
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = Color.Transparent,
                            ),
                        )
                        HorizontalDivider(
                            color = BrandNeonCyan.copy(alpha = 0.35f),
                        )
                    }
                },
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                bottomBar = {
                    if (!useNavRail) {
                        NavigationBar(
                            containerColor = BrandPurpleSurface.copy(alpha = 0.96f),
                            contentColor = BrandNeonCyan,
                        ) {
                            destinations.forEach { item ->
                                val selected = currentRoute == item.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { onNavigate(item.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = stringResource(item.labelRes),
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(item.labelRes),
                                            fontSize = 11.sp,
                                            maxLines = 1,
                                            softWrap = false,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = BrandNeonCyan,
                                        selectedTextColor = BrandNeonCyan,
                                        indicatorColor = BrandPurpleCardHigh,
                                        unselectedIconColor = Color.White.copy(alpha = 0.78f),
                                        unselectedTextColor = Color.White.copy(alpha = 0.78f),
                                    ),
                                    modifier = Modifier.testTag(item.testTag),
                                )
                            }
                        }
                    }
                },
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                ) {
                    if (useNavRail) {
                        NavigationRail(
                            modifier = Modifier.fillMaxHeight(),
                            containerColor = BrandPurpleSurface.copy(alpha = 0.96f),
                            contentColor = BrandNeonCyan,
                        ) {
                            destinations.forEach { item ->
                                val selected = currentRoute == item.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { onNavigate(item.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = stringResource(item.labelRes),
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(item.labelRes),
                                            maxLines = 1,
                                            softWrap = false,
                                        )
                                    },
                                    colors = NavigationRailItemDefaults.colors(
                                        selectedIconColor = BrandNeonCyan,
                                        selectedTextColor = BrandNeonCyan,
                                        indicatorColor = BrandPurpleCardHigh,
                                        unselectedIconColor = Color.White.copy(alpha = 0.78f),
                                        unselectedTextColor = Color.White.copy(alpha = 0.78f),
                                    ),
                                    modifier = Modifier.testTag(item.testTag),
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        contentAlignment = Alignment.TopCenter,
                    ) {
                        NavHost(
                            navController = navController,
                            startDestination = StudioRoutes.CV,
                            modifier = Modifier
                                .fillMaxSize()
                                .widthIn(max = 680.dp),
                        ) {
                            composable(StudioRoutes.CV) {
                                CvScreen(
                                    onOpenWhatsAppForm = { showQuickFormSheet = true },
                                    onOpenSocialLink = viewModel::openSocialLink,
                                    onNavigateToPricing = { onNavigate(StudioRoutes.PRICING) },
                                    onNavigateToOrder = { onNavigate(StudioRoutes.ORDER) },
                                )
                            }

                            composable(StudioRoutes.PORTFOLIO) {
                                PortfolioScreen(
                                    uiState = uiState,
                                    onCategorySelected = viewModel::selectPortfolioCategory,
                                    onViewCategoryPackages = { serviceCategory ->
                                        viewModel.selectServiceCategory(serviceCategory)
                                        onNavigate(StudioRoutes.PRICING)
                                    },
                                    onSubmitServiceInquiry = viewModel::inquireServiceViaWhatsApp,
                                )
                            }

                            composable(StudioRoutes.SAMPLES) {
                                WorkSamplesScreen(
                                    uiState = uiState,
                                    onOpenSampleLink = viewModel::openSocialLink,
                                    onSubmitSampleOrder = viewModel::sendQuickServiceFormViaWhatsApp,
                                )
                            }

                            composable(StudioRoutes.PRICING) {
                                PriceListScreen(
                                    uiState = uiState,
                                    onCategorySelected = viewModel::selectServiceCategory,
                                    onTogglePackageSelection = viewModel::togglePackageSelection,
                                    onClearSelectedPackages = viewModel::clearSelectedPackages,
                                    onOrderSinglePackage = viewModel::orderSinglePackageViaWhatsApp,
                                    onOrderMultiPackage = viewModel::orderSelectedQuoteViaWhatsApp,
                                )
                            }

                            composable(StudioRoutes.ORDER) {
                                DirectOrderScreen(
                                    uiState = uiState,
                                    onClientNameChange = viewModel::updateOrderClientName,
                                    onClientPhoneChange = viewModel::updateOrderClientPhone,
                                    onToggleServiceType = viewModel::toggleOrderServiceType,
                                    onBriefChange = viewModel::updateOrderBrief,
                                    onPreferredTargetSelected = viewModel::setPreferredTarget,
                                    onSendOrderClick = viewModel::sendCustomOrderViaWhatsApp,
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showQuickFormSheet) {
        WhatsAppClientOrderSheet(
            target = WhatsAppFormTarget.GeneralService(),
            initialClientName = uiState.orderClientName,
            initialClientPhone = uiState.orderClientPhone,
            onSubmitSinglePackage = { _, _, _, _ -> },
            onSubmitMultiQuote = { _, _, _ -> },
            onSubmitServiceInquiry = { _, _, _, _ -> },
            onSubmitGeneralService = viewModel::sendQuickServiceFormViaWhatsApp,
            onDismiss = { showQuickFormSheet = false },
        )
    }
}
