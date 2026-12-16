package com.example.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import com.example.model.DesignerProfileData
import com.example.model.PricePackage
import com.example.model.ServiceOverviewItem
import com.example.model.WhatsAppInstallationStatus
import com.example.model.WhatsAppTarget

sealed interface WhatsAppOrderResult {
    data class OpenedApp(val target: WhatsAppTarget) : WhatsAppOrderResult
    data object OpenedBrowserFallback : WhatsAppOrderResult
    data class Error(val message: String) : WhatsAppOrderResult
}

object WhatsAppOrderLauncher {
    private const val WHATSAPP_PKG = "com.whatsapp"
    private const val BUSINESS_PKG = "com.whatsapp.w4b"

    fun detectInstalledApps(context: Context): WhatsAppInstallationStatus {
        val pm = context.packageManager
        return WhatsAppInstallationStatus(
            isWhatsAppInstalled = isPackageInstalled(pm, WHATSAPP_PKG),
            isBusinessInstalled = isPackageInstalled(pm, BUSINESS_PKG),
        )
    }

    private fun isPackageInstalled(pm: PackageManager, packageName: String): Boolean {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                pm.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0))
            } else {
                @Suppress("DEPRECATION")
                pm.getPackageInfo(packageName, 0)
            }
            true
        } catch (_: PackageManager.NameNotFoundException) {
            false
        }
    }

    fun buildPackageOrderMessage(
        pkg: PricePackage,
        clientName: String,
        clientPhone: String = "",
        notes: String,
    ): String = buildString {
        appendLine("السلام عليكم أستاذة يسرى، أود طلب خدمة جديدة:")
        appendLine("• نوع الخدمة: ${pkg.category.arabicLabel}")
        appendLine("• الباقة المطلوبة: ${pkg.title}")
        appendLine("• السعر: ${pkg.priceDisplay}")
        appendLine("• نظام العمل: ${pkg.billingNote}")
        if (clientName.isNotBlank()) {
            appendLine("• اسم العميل / المشروع: ${clientName.trim()}")
        }
        if (clientPhone.isNotBlank()) {
            appendLine("• رقم تواصل العميل: ${clientPhone.trim()}")
        }
        if (notes.isNotBlank()) {
            appendLine("• تفاصيل العمل / البريف: ${notes.trim()}")
        }
    }.trim()

    fun buildMultiPackageOrderMessage(
        packages: List<PricePackage>,
        clientName: String,
        clientPhone: String = "",
        notes: String,
    ): String = buildString {
        appendLine("السلام عليكم أستاذة يسرى، أود حجز الخدمات التالية:")
        val distinctCategories = packages.map { it.category.arabicLabel }.distinct().joinToString("، ")
        appendLine("• نوع الخدمة: $distinctCategories")
        packages.forEachIndexed { index, pkg ->
            appendLine("${index + 1}. ${pkg.title} — ${pkg.priceDisplay}")
        }
        val total = formatTotalEgp(packages)
        if (total.isNotEmpty()) {
            appendLine("• الإجمالي: $total")
        }
        if (clientName.isNotBlank()) {
            appendLine("• اسم العميل / المشروع: ${clientName.trim()}")
        }
        if (clientPhone.isNotBlank()) {
            appendLine("• رقم تواصل العميل: ${clientPhone.trim()}")
        }
        if (notes.isNotBlank()) {
            appendLine("• تفاصيل العمل / البريف: ${notes.trim()}")
        }
    }.trim()

    fun formatTotalEgp(packages: List<PricePackage>): String {
        val priced = packages.mapNotNull { it.numericPriceEgp }
        if (priced.isEmpty()) return ""
        val total = priced.sum()
        val formatted = String.format(java.util.Locale.US, "%,d", total)
        return if (priced.size < packages.size) {
            "$formatted جنيه مصري (+ خدمات متغيرة)"
        } else {
            "$formatted جنيه مصري"
        }
    }

    fun buildServiceInquiryMessage(
        service: ServiceOverviewItem,
        clientName: String = "",
        clientPhone: String = "",
        notes: String = "",
    ): String = buildString {
        appendLine("السلام عليكم أستاذة يسرى، أود الاستفسار وطلب خدمة:")
        appendLine("• نوع الخدمة: ${service.title}")
        if (clientName.isNotBlank()) {
            appendLine("• اسم العميل / المشروع: ${clientName.trim()}")
        }
        if (clientPhone.isNotBlank()) {
            appendLine("• رقم تواصل العميل: ${clientPhone.trim()}")
        }
        if (notes.isNotBlank()) {
            appendLine("• تفاصيل العمل / البريف: ${notes.trim()}")
        }
    }.trim()

    fun buildCustomBriefMessage(
        clientName: String,
        clientPhone: String = "",
        selectedServices: List<String>,
        brief: String,
    ): String = buildString {
        appendLine("السلام عليكم أستاذة يسرى، لدي طلب تصميم جديد:")
        if (selectedServices.isNotEmpty()) {
            appendLine("• نوع الخدمة: ${selectedServices.joinToString("، ")}")
        }
        if (clientName.isNotBlank()) {
            appendLine("• اسم العميل / المشروع: ${clientName.trim()}")
        }
        if (clientPhone.isNotBlank()) {
            appendLine("• رقم تواصل العميل: ${clientPhone.trim()}")
        }
        if (brief.isNotBlank()) {
            appendLine("• تفاصيل العمل / البريف: ${brief.trim()}")
        }
    }.trim()

    fun buildWhatsAppUri(message: String): String {
        val cleanMsg = message.trim()
        val base = "https://wa.me/${DesignerProfileData.WHATSAPP_E164_DIGITS}"
        return if (cleanMsg.isEmpty()) base else "$base?text=${Uri.encode(cleanMsg)}"
    }

    fun sendToYousraWhatsApp(
        context: Context,
        message: String,
        target: WhatsAppTarget,
    ): WhatsAppOrderResult {
        val url = buildWhatsAppUri(message)
        val status = detectInstalledApps(context)

        val resolvedPackage = when (target) {
            WhatsAppTarget.WHATSAPP -> if (status.isWhatsAppInstalled) WHATSAPP_PKG else null
            WhatsAppTarget.WHATSAPP_BUSINESS -> if (status.isBusinessInstalled) BUSINESS_PKG else null
            WhatsAppTarget.AUTO -> when {
                status.isWhatsAppInstalled -> WHATSAPP_PKG
                status.isBusinessInstalled -> BUSINESS_PKG
                else -> null
            }
        }

        if (resolvedPackage != null) {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                setPackage(resolvedPackage)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            try {
                context.startActivity(intent)
                val openedTarget = if (resolvedPackage == BUSINESS_PKG) {
                    WhatsAppTarget.WHATSAPP_BUSINESS
                } else {
                    WhatsAppTarget.WHATSAPP
                }
                return WhatsAppOrderResult.OpenedApp(openedTarget)
            } catch (_: ActivityNotFoundException) {
                // Fall back to browser link
            }
        }

        val fallbackIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return try {
            context.startActivity(fallbackIntent)
            WhatsAppOrderResult.OpenedBrowserFallback
        } catch (_: ActivityNotFoundException) {
            WhatsAppOrderResult.Error("تعذر العثور على تطبيق واتساب أو متصفح لفتح الرابط")
        }
    }

    fun openExternalLink(context: Context, url: String): Boolean {
        val linkIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return try {
            context.startActivity(linkIntent)
            true
        } catch (_: ActivityNotFoundException) {
            false
        }
    }
}
