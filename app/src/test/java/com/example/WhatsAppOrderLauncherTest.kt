package com.example

import com.example.model.DesignerProfileData
import com.example.model.ServiceCategory
import com.example.util.WhatsAppOrderLauncher
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WhatsAppOrderLauncherTest {

    @Test
    fun whatsappDigits_andSocialHubMatchOfficialAssets() {
        assertEquals("201118161482", DesignerProfileData.WHATSAPP_E164_DIGITS)
        assertEquals("يسرى أبو السعود", DesignerProfileData.DESIGNER_FULL_NAME)
        assertEquals("يسرى مصممة جرافيك", DesignerProfileData.DESIGNER_BRAND_TITLE)
        assertEquals("YOUSRA GRAPHIC DESIGNER", DesignerProfileData.DESIGNER_ENGLISH_BRAND)
        assertEquals("SINCE 2009 UNTIL NOW", DesignerProfileData.EXPERIENCE_EN)
        assertEquals("Yousra.Graphic.Designer", DesignerProfileData.SOCIAL_HANDLE)
        assertEquals("https://reach.link/yousra_artwork", DesignerProfileData.SOCIAL_HUB_URL)
        assertEquals(
            "https://www.instagram.com/yousra.graphic.designer/",
            DesignerProfileData.socialChannels.first { it.name == "Instagram" }.url,
        )
        assertEquals(
            "https://www.tiktok.com/@yousra.graphic.designer1",
            DesignerProfileData.socialChannels.first { it.name == "TikTok" }.url,
        )
        assertEquals(
            "https://www.behance.net/yousraaboalsoud",
            DesignerProfileData.socialChannels.first { it.name == "Behance" }.url,
        )
        assertEquals(
            "https://www.facebook.com/yousra.graphic.designer1/",
            DesignerProfileData.socialChannels.first { it.name == "Facebook" }.url,
        )
    }

    @Test
    fun buildPackageOrderMessage_includesServiceTypePackagePriceAndClientData() {
        val pkg = DesignerProfileData.pricePackages.first()
        val msg = WhatsAppOrderLauncher.buildPackageOrderMessage(
            pkg = pkg,
            clientName = "مشروع تجريبي",
            clientPhone = "01000000000",
            notes = "تفاصيل الشعار",
        )
        assertTrue(msg.contains("نوع الخدمة: ${pkg.category.arabicLabel}"))
        assertTrue(msg.contains(pkg.title))
        assertTrue(msg.contains(pkg.priceDisplay))
        assertTrue(msg.contains("مشروع تجريبي"))
        assertTrue(msg.contains("01000000000"))
        assertTrue(msg.contains("تفاصيل الشعار"))
    }

    @Test
    fun buildMultiPackageOrderMessage_andFormatTotalEgp_workWithMixedAndFixedPackages() {
        val logoBrand = DesignerProfileData.pricePackages.first { it.id == "des_logo_brand" }
        val instaFour = DesignerProfileData.pricePackages.first { it.id == "ig_4" }
        val secFree = DesignerProfileData.pricePackages.first { it.id == "sec_1" }

        assertEquals("9,000 جنيه مصري", WhatsAppOrderLauncher.formatTotalEgp(listOf(logoBrand, instaFour)))
        assertEquals(
            "9,000 جنيه مصري (+ خدمات متغيرة)",
            WhatsAppOrderLauncher.formatTotalEgp(listOf(logoBrand, instaFour, secFree)),
        )

        val multiMsg = WhatsAppOrderLauncher.buildMultiPackageOrderMessage(
            packages = listOf(logoBrand, instaFour),
            clientName = "شركة النور",
            clientPhone = "0123456789",
            notes = "بداية التنفيذ الأسبوع القادم",
        )
        assertTrue(multiMsg.contains("نوع الخدمة:"))
        assertTrue(multiMsg.contains(logoBrand.title))
        assertTrue(multiMsg.contains(instaFour.title))
        assertTrue(multiMsg.contains("9,000 جنيه مصري"))
        assertTrue(multiMsg.contains("شركة النور"))
        assertTrue(multiMsg.contains("0123456789"))
    }

    @Test
    fun serviceCategoriesExcludeAllTab_andServicesIncludeNoPricesInInquiry() {
        assertEquals(8, ServiceCategory.entries.size)
        assertFalse(ServiceCategory.entries.any { it.arabicLabel == "الكل" })
        assertFalse(com.example.model.PortfolioCategory.entries.any { it.arabicLabel == "الكل" })
        assertEquals(8, DesignerProfileData.serviceOverviews.size)
        assertEquals(46, DesignerProfileData.pricePackages.size)
        assertEquals(12, DesignerProfileData.workAlbums.size)
        assertEquals(32, DesignerProfileData.extraDesignSpecialties.size)
        assertTrue(DesignerProfileData.workAlbums.all { it.platformUrl == DesignerProfileData.BEHANCE_URL })
        assertTrue(DesignerProfileData.extraDesignSpecialties.all { it.behanceUrl == DesignerProfileData.BEHANCE_URL })
        assertEquals(4, DesignerProfileData.workSamples.size)
        assertTrue(
            DesignerProfileData.workSamples.any {
                it.platformUrl == "https://www.behance.net/yousraaboalsoud"
            }
        )
        assertTrue(
            DesignerProfileData.workSamples.any {
                it.platformUrl == "https://www.instagram.com/yousra.graphic.designer/"
            }
        )
        assertTrue(
            DesignerProfileData.workSamples.any {
                it.platformUrl == "https://www.tiktok.com/@yousra.graphic.designer1"
            }
        )
        assertTrue(
            DesignerProfileData.workSamples.any {
                it.platformUrl == "https://www.facebook.com/yousra.graphic.designer1/"
            }
        )

        val firstService = DesignerProfileData.serviceOverviews.first()
        val inquiry = WhatsAppOrderLauncher.buildServiceInquiryMessage(
            service = firstService,
            clientName = "أحمد",
            clientPhone = "01100000000",
            notes = "لوجو وهوية",
        )
        assertTrue(inquiry.contains("نوع الخدمة: ${firstService.title}"))
        assertTrue(inquiry.contains("أحمد"))
        assertTrue(inquiry.contains("01100000000"))
        assertFalse(inquiry.contains("جنيه"))
    }
}
