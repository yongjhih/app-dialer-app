package com.github.yongjhih.appdialer.util

import android.content.Context
import android.content.SharedPreferences
import com.github.repropertyx.android.byBoolean
import com.github.repropertyx.android.byFloat
import com.github.repropertyx.android.byString
import com.github.repropertyx.map
import com.github.repropertyx.orElse
import com.github.yongjhih.appdialer.model.AppDefaults
import com.github.yongjhih.appdialer.model.DefaultKeyLayout
import com.github.yongjhih.appdialer.model.KeyLabelPosition

/**
 * Android SharedPreferences implementation of [RecentAppsManager] using RePropertyX property delegation.
 */
class AndroidRecentAppsManager(context: Context) : RecentAppsManager {

    private val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    private var recentPackagesPref: String by prefs.byString().orElse { "" }

    override var isFuzzySearchEnabled: Boolean by prefs.byBoolean().orElse { true }
    override var isZhuyinModeEnabled: Boolean by prefs.byBoolean().orElse { false }
    override var isDisablePinyinOnZhuyinEnabled: Boolean by prefs.byBoolean().orElse { false }
    override var settingsTriggerKey: String by prefs.byString().orElse { AppDefaults.SETTINGS_TRIGGER_KEY }
    override var isHapticFeedbackEnabled: Boolean by prefs.byBoolean().orElse { true }
    override var backgroundDimAmount: Float by prefs.byFloat().orElse { AppDefaults.BACKGROUND_DIM_AMOUNT }
    override var isBackspaceSingleTapClearAllEnabled: Boolean by prefs.byBoolean().orElse { false }

    override var lettersPosition: KeyLabelPosition by prefs.byString()
        .orElse { DefaultKeyLayout.letters.preferenceValue }
        .map(
            to = { KeyLabelPosition.fromPreference(it, DefaultKeyLayout.letters) },
            from = { it.preferenceValue }
        )

    override var numberPosition: KeyLabelPosition by prefs.byString()
        .orElse { DefaultKeyLayout.number.preferenceValue }
        .map(
            to = { KeyLabelPosition.fromPreference(it, DefaultKeyLayout.number) },
            from = { it.preferenceValue }
        )

    override var zhuyinPosition: KeyLabelPosition by prefs.byString()
        .orElse { DefaultKeyLayout.zhuyin.preferenceValue }
        .map(
            to = { KeyLabelPosition.fromPreference(it, DefaultKeyLayout.zhuyin) },
            from = { it.preferenceValue }
        )

    override var functionPosition: KeyLabelPosition by prefs.byString()
        .orElse { DefaultKeyLayout.function.preferenceValue }
        .map(
            to = { KeyLabelPosition.fromPreference(it, DefaultKeyLayout.function) },
            from = { it.preferenceValue }
        )

    override fun addRecentApp(packageName: String) {
        val current = getRecentApps().toMutableList()
        current.remove(packageName)
        current.add(0, packageName)
        if (current.size > MAX_RECENT_APPS) {
            current.removeAt(current.lastIndex)
        }
        recentPackagesPref = current.joinToString(",")
    }

    override fun getRecentApps(): List<String> {
        val saved = recentPackagesPref
        if (saved.isEmpty()) return emptyList()
        return saved.split(",").filter { it.isNotEmpty() }
    }

    companion object {
        private const val PREF_NAME = "app_dialer_recent_apps"
        private const val MAX_RECENT_APPS = 20
    }
}
