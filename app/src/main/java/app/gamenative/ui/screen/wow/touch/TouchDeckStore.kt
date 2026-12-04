package app.gamenative.ui.screen.wow.touch

import android.content.Context
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import timber.log.Timber

/**
 * Persists universal touch deck preferences, layout mode, and custom spell bindings.
 */
object TouchDeckStore {
    private const val PREFS_NAME = "wow_forever_touch_deck"
    private const val KEY_CONFIG_JSON = "config_json"

    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    fun load(context: Context): TouchDeckConfig {
        val raw = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_CONFIG_JSON, null)
            ?: return TouchDeckConfig()
        return runCatching { json.decodeFromString<TouchDeckConfig>(raw) }
            .onFailure { Timber.w(it, "Failed to parse TouchDeckConfig; using defaults") }
            .getOrDefault(TouchDeckConfig())
    }

    fun save(context: Context, config: TouchDeckConfig) {
        val encoded = json.encodeToString(config)
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_CONFIG_JSON, encoded)
            .apply()
    }
}
