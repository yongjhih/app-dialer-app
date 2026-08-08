package com.github.yongjhih.appdialer.util

import com.github.yongjhih.appdialer.model.AppDefaults
import com.github.yongjhih.appdialer.model.DefaultKeyLayout
import com.github.yongjhih.appdialer.model.KeyLabelPosition

/**
 * Interface contract for recent apps tracking and app preference settings.
 */
interface RecentAppsManager {
    fun addRecentApp(packageName: String)
    fun getRecentApps(): List<String>

    var isFuzzySearchEnabled: Boolean
    var isZhuyinModeEnabled: Boolean
    var isDisablePinyinOnZhuyinEnabled: Boolean
    var settingsTriggerKey: String

    var lettersPosition: KeyLabelPosition
    var numberPosition: KeyLabelPosition
    var zhuyinPosition: KeyLabelPosition
    var functionPosition: KeyLabelPosition

    var isHapticFeedbackEnabled: Boolean
    var backgroundDimAmount: Float
    var isBackspaceSingleTapClearAllEnabled: Boolean
}

/**
 * In-memory implementation of [RecentAppsManager] for testing, previews, and pure JVM targets.
 */
open class InMemoryRecentAppsManager : RecentAppsManager {
    private val recentApps = mutableListOf<String>()

    override var isFuzzySearchEnabled: Boolean = true
    override var isZhuyinModeEnabled: Boolean = false
    override var isDisablePinyinOnZhuyinEnabled: Boolean = false
    override var settingsTriggerKey: String = AppDefaults.SETTINGS_TRIGGER_KEY

    override var lettersPosition: KeyLabelPosition = DefaultKeyLayout.letters
    override var numberPosition: KeyLabelPosition = DefaultKeyLayout.number
    override var zhuyinPosition: KeyLabelPosition = DefaultKeyLayout.zhuyin
    override var functionPosition: KeyLabelPosition = DefaultKeyLayout.function

    override var isHapticFeedbackEnabled: Boolean = true
    override var backgroundDimAmount: Float = AppDefaults.BACKGROUND_DIM_AMOUNT
    override var isBackspaceSingleTapClearAllEnabled: Boolean = false

    override fun addRecentApp(packageName: String) {
        recentApps.remove(packageName)
        recentApps.add(0, packageName)
        if (recentApps.size > 20) {
            recentApps.removeAt(recentApps.lastIndex)
        }
    }

    override fun getRecentApps(): List<String> = recentApps.toList()
}
