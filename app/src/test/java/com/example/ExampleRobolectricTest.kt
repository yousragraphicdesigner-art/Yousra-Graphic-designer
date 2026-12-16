package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.model.DesignerProfileData
import com.example.util.WhatsAppOrderLauncher
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read app name and build WhatsApp URI from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("يسرى مصممة جرافيك", appName)

        val pkg = DesignerProfileData.pricePackages.first()
        val msg = WhatsAppOrderLauncher.buildPackageOrderMessage(
            pkg = pkg,
            clientName = "عميل تجربة",
            notes = "طلب سريع",
        )
        val uri = WhatsAppOrderLauncher.buildWhatsAppUri(msg)
        assertTrue(uri.startsWith("https://wa.me/201118161482?text="))
    }
}
