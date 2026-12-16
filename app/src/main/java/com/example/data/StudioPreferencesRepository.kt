package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.CurrencyOption
import com.example.model.WhatsAppTarget
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.studioDataStore: DataStore<Preferences> by preferencesDataStore(name = "yousra_studio_prefs")

data class StudioPreferences(
    val currency: CurrencyOption = CurrencyOption.EGP,
    val preferredTarget: WhatsAppTarget = WhatsAppTarget.AUTO,
)

class StudioPreferencesRepository(private val context: Context) {
    private object Keys {
        val CURRENCY = stringPreferencesKey("currency_code")
        val PREFERRED_TARGET = stringPreferencesKey("preferred_target")
    }

    val preferencesFlow: Flow<StudioPreferences> = context.studioDataStore.data.map { prefs ->
        StudioPreferences(
            currency = CurrencyOption.fromCode(prefs[Keys.CURRENCY]),
            preferredTarget = WhatsAppTarget.fromKey(prefs[Keys.PREFERRED_TARGET]),
        )
    }

    suspend fun setCurrency(currency: CurrencyOption) {
        context.studioDataStore.edit { it[Keys.CURRENCY] = currency.code }
    }

    suspend fun setPreferredTarget(target: WhatsAppTarget) {
        context.studioDataStore.edit { it[Keys.PREFERRED_TARGET] = target.name }
    }
}
