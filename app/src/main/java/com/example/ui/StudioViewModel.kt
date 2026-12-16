package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.StudioPreferences
import com.example.data.StudioPreferencesRepository
import com.example.model.DesignerProfileData
import com.example.model.PortfolioCategory
import com.example.model.PricePackage
import com.example.model.ServiceCategory
import com.example.model.ServiceOverviewItem
import com.example.model.WhatsAppInstallationStatus
import com.example.model.WhatsAppTarget
import com.example.util.WhatsAppOrderLauncher
import com.example.util.WhatsAppOrderResult
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class StudioUiState(
    val selectedPortfolioCategory: PortfolioCategory = PortfolioCategory.DESIGNS,
    val selectedServiceCategory: ServiceCategory = ServiceCategory.ALL_DESIGNS,
    val selectedPackageIds: Set<String> = emptySet(),
    val orderClientName: String = "",
    val orderClientPhone: String = "",
    val orderSelectedServices: Set<String> = emptySet(),
    val orderBriefText: String = "",
    val preferences: StudioPreferences = StudioPreferences(),
    val installationStatus: WhatsAppInstallationStatus = WhatsAppInstallationStatus(
        isWhatsAppInstalled = false,
        isBusinessInstalled = false,
    ),
) {
    val filteredServices: List<ServiceOverviewItem>
        get() = DesignerProfileData.serviceOverviews.filter { it.category == selectedPortfolioCategory }

    val filteredPackages: List<PricePackage>
        get() = DesignerProfileData.pricePackages.filter { it.category == selectedServiceCategory }

    val selectedQuotePackages: List<PricePackage>
        get() = DesignerProfileData.pricePackages.filter { it.id in selectedPackageIds }
}

sealed interface StudioEvent {
    data class ShowMessage(val text: String) : StudioEvent
}

class StudioViewModel(application: Application) : AndroidViewModel(application) {
    private val prefsRepository = StudioPreferencesRepository(application)

    private val _draftState = MutableStateFlow(DraftState())
    private val _installationStatus = MutableStateFlow(
        WhatsAppOrderLauncher.detectInstalledApps(application)
    )

    private val _events = MutableSharedFlow<StudioEvent>()
    val events: SharedFlow<StudioEvent> = _events.asSharedFlow()

    val uiState: StateFlow<StudioUiState> = combine(
        _draftState,
        _installationStatus,
        prefsRepository.preferencesFlow,
    ) { draft, installStatus, prefs ->
        StudioUiState(
            selectedPortfolioCategory = draft.portfolioCategory,
            selectedServiceCategory = draft.serviceCategory,
            selectedPackageIds = draft.selectedPackageIds,
            orderClientName = draft.clientName,
            orderClientPhone = draft.clientPhone,
            orderSelectedServices = draft.selectedServices,
            orderBriefText = draft.briefText,
            preferences = prefs,
            installationStatus = installStatus,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = StudioUiState(),
    )

    fun refreshInstalledApps() {
        _installationStatus.value = WhatsAppOrderLauncher.detectInstalledApps(getApplication())
    }

    fun selectPortfolioCategory(category: PortfolioCategory) {
        _draftState.update { it.copy(portfolioCategory = category) }
    }

    fun selectServiceCategory(category: ServiceCategory) {
        _draftState.update { it.copy(serviceCategory = category) }
    }

    fun togglePackageSelection(pkgId: String) {
        _draftState.update { state ->
            val updated = if (pkgId in state.selectedPackageIds) {
                state.selectedPackageIds - pkgId
            } else {
                state.selectedPackageIds + pkgId
            }
            state.copy(selectedPackageIds = updated)
        }
    }

    fun clearSelectedPackages() {
        _draftState.update { it.copy(selectedPackageIds = emptySet()) }
    }

    fun setPreferredTarget(target: WhatsAppTarget) {
        viewModelScope.launch {
            prefsRepository.setPreferredTarget(target)
        }
    }

    fun updateOrderClientName(value: String) {
        _draftState.update { it.copy(clientName = value) }
    }

    fun updateOrderClientPhone(value: String) {
        _draftState.update { it.copy(clientPhone = value) }
    }

    fun toggleOrderServiceType(service: String) {
        _draftState.update { state ->
            val updated = if (service in state.selectedServices) {
                state.selectedServices - service
            } else {
                state.selectedServices + service
            }
            state.copy(selectedServices = updated)
        }
    }

    fun updateOrderBrief(value: String) {
        _draftState.update { it.copy(briefText = value) }
    }

    fun orderSinglePackageViaWhatsApp(
        pkg: PricePackage,
        clientName: String,
        clientPhone: String,
        notes: String,
    ) {
        _draftState.update { it.copy(clientName = clientName, clientPhone = clientPhone) }
        val state = uiState.value
        val message = WhatsAppOrderLauncher.buildPackageOrderMessage(
            pkg = pkg,
            clientName = clientName,
            clientPhone = clientPhone,
            notes = notes,
        )
        launchWhatsApp(message, state.preferences.preferredTarget)
    }

    fun orderSelectedQuoteViaWhatsApp(
        clientName: String,
        clientPhone: String,
        notes: String,
    ) {
        _draftState.update { it.copy(clientName = clientName, clientPhone = clientPhone) }
        val state = uiState.value
        val packages = state.selectedQuotePackages
        if (packages.isEmpty()) return
        val message = WhatsAppOrderLauncher.buildMultiPackageOrderMessage(
            packages = packages,
            clientName = clientName,
            clientPhone = clientPhone,
            notes = notes,
        )
        launchWhatsApp(message, state.preferences.preferredTarget)
    }

    fun inquireServiceViaWhatsApp(
        service: ServiceOverviewItem,
        clientName: String,
        clientPhone: String,
        notes: String,
    ) {
        _draftState.update { it.copy(clientName = clientName, clientPhone = clientPhone) }
        val state = uiState.value
        val message = WhatsAppOrderLauncher.buildServiceInquiryMessage(
            service = service,
            clientName = clientName,
            clientPhone = clientPhone,
            notes = notes,
        )
        launchWhatsApp(message, state.preferences.preferredTarget)
    }

    fun sendQuickServiceFormViaWhatsApp(
        serviceType: String,
        clientName: String,
        clientPhone: String,
        notes: String,
    ) {
        _draftState.update { it.copy(clientName = clientName, clientPhone = clientPhone) }
        val state = uiState.value
        val message = WhatsAppOrderLauncher.buildCustomBriefMessage(
            clientName = clientName,
            clientPhone = clientPhone,
            selectedServices = if (serviceType.isNotBlank()) listOf(serviceType) else emptyList(),
            brief = notes,
        )
        launchWhatsApp(message, state.preferences.preferredTarget)
    }

    fun sendCustomOrderViaWhatsApp() {
        val state = uiState.value
        if (state.orderSelectedServices.isEmpty() && state.orderBriefText.isBlank()) {
            emitMessage("يرجى اختيار نوع الخدمة أو ملء تفاصيل الطلب أولاً")
            return
        }
        val message = WhatsAppOrderLauncher.buildCustomBriefMessage(
            clientName = state.orderClientName,
            clientPhone = state.orderClientPhone,
            selectedServices = state.orderSelectedServices.toList(),
            brief = state.orderBriefText,
        )
        launchWhatsApp(message, state.preferences.preferredTarget)
    }

    fun openSocialLink(url: String = DesignerProfileData.SOCIAL_HUB_URL) {
        val opened = WhatsAppOrderLauncher.openExternalLink(getApplication(), url)
        if (!opened) {
            emitMessage("تعذر فتح رابط السوشيال ميديا")
        }
    }

    private fun launchWhatsApp(message: String, target: WhatsAppTarget) {
        when (val result = WhatsAppOrderLauncher.sendToYousraWhatsApp(getApplication(), message, target)) {
            is WhatsAppOrderResult.OpenedApp -> Unit
            WhatsAppOrderResult.OpenedBrowserFallback ->
                emitMessage("سيتم فتح المحادثة عبر رابط واتساب في المتصفح")
            is WhatsAppOrderResult.Error ->
                emitMessage(result.message)
        }
    }

    private fun emitMessage(text: String) {
        viewModelScope.launch { _events.emit(StudioEvent.ShowMessage(text)) }
    }

    private data class DraftState(
        val portfolioCategory: PortfolioCategory = PortfolioCategory.DESIGNS,
        val serviceCategory: ServiceCategory = ServiceCategory.ALL_DESIGNS,
        val selectedPackageIds: Set<String> = emptySet(),
        val clientName: String = "",
        val clientPhone: String = "",
        val selectedServices: Set<String> = emptySet(),
        val briefText: String = "",
    )
}
