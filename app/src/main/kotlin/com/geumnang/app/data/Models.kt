package com.geumnang.app.data

import com.geumnang.app.ui.theme.SilkDye
import kotlinx.serialization.Serializable

/**
 * A curated crisis category pouch (like Zhuge Liang's labeled silk pouches).
 */
data class SituationPouch(
    val id: String,
    val label: String,
    val hint: String,
    val sealChar: String,
    val dye: SilkDye,
    val slips: List<StrategySlip>,
)

/**
 * A single folded strategy slip (비책지) inside a silk pouch.
 */
data class StrategySlip(
    val id: String,
    val situationId: String,
    val headline: String,
    val perspective: String,
    val actionStep: String,
    val source: String,
)

/**
 * A personal pouch written by the user when calm, sealed for a future tough moment.
 */
@Serializable
data class PersonalPouch(
    val id: String,
    val triggerLabel: String,
    val headline: String,
    val actionStep: String,
    val dyeName: String,
    val createdAtMillis: Long,
    val isSealed: Boolean = true,
    val openedCount: Int = 0,
    val lastOpenedAtMillis: Long? = null,
) {
    val dye: SilkDye
        get() = SilkDye.entries.firstOrNull { it.name == dyeName } ?: SilkDye.INDIGO
}

/**
 * An entry in the user's Drawer (서랍): every strategy opened, with optional reflection memo & bookmark.
 */
@Serializable
data class OpenedRecord(
    val id: String,
    val slipId: String,
    val isPersonal: Boolean,
    val situationLabel: String,
    val headline: String,
    val perspective: String,
    val actionStep: String,
    val source: String,
    val dyeName: String,
    val openedAtMillis: Long,
    val memo: String = "",
    val isBookmarked: Boolean = false,
) {
    val dye: SilkDye
        get() = SilkDye.entries.firstOrNull { it.name == dyeName } ?: SilkDye.INDIGO
}

@Serializable
data class PersistedState(
    val themeMode: String = "SYSTEM",
    val personalPouches: List<PersonalPouch> = emptyList(),
    val openedRecords: List<OpenedRecord> = emptyList(),
    val seenSlipIdsByPouch: Map<String, List<String>> = emptyMap(),
    val seededDefaultPersonalPouch: Boolean = false,
    val lastUpdateCheckMillis: Long = 0L,
)
