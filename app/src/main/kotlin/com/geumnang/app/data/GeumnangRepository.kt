package com.geumnang.app.data

import android.content.Context
import com.geumnang.app.ui.theme.SilkDye
import com.geumnang.app.ui.theme.ThemePreference
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.File
import java.util.UUID

class GeumnangRepository(context: Context) {

    private val storageFile = File(context.applicationContext.filesDir, "geumnang_state_v1.json")
    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
        encodeDefaults = true
    }

    private val _state = MutableStateFlow(loadInitialState())
    val state: StateFlow<PersistedState> = _state.asStateFlow()

    private fun loadInitialState(): PersistedState {
        val loaded = runCatching {
            if (storageFile.exists()) {
                json.decodeFromString<PersistedState>(storageFile.readText())
            } else {
                PersistedState()
            }
        }.getOrDefault(PersistedState())

        return if (!loaded.seededDefaultPersonalPouch && loaded.personalPouches.isEmpty()) {
            val samplePouch = PersonalPouch(
                id = "personal_seed_1",
                triggerLabel = "화나서 충동적으로 답장하고 싶을 때",
                headline = "지금 보내는 말은 십 분 뒤의 내가 제일 후회한다.\n메모장에만 적어두고 휴대폰을 엎어놓자.",
                actionStep = "찬물 한 잔 마시고 30분 뒤에 다시 읽어보기",
                dyeName = SilkDye.INDIGO.name,
                createdAtMillis = System.currentTimeMillis() - 86_400_000L,
                isSealed = true,
            )
            val seeded = loaded.copy(
                personalPouches = listOf(samplePouch),
                seededDefaultPersonalPouch = true,
            )
            persistSync(seeded)
            seeded
        } else {
            loaded
        }
    }

    private fun persistSync(newState: PersistedState) {
        runCatching {
            storageFile.writeText(json.encodeToString(PersistedState.serializer(), newState))
        }
    }

    private suspend fun updateAndSave(transform: (PersistedState) -> PersistedState) {
        var snapshot: PersistedState? = null
        _state.update { current ->
            val updated = transform(current)
            snapshot = updated
            updated
        }
        snapshot?.let { data ->
            withContext(Dispatchers.IO) { persistSync(data) }
        }
    }

    suspend fun setThemePreference(preference: ThemePreference) {
        updateAndSave { it.copy(themeMode = preference.name) }
    }

    suspend fun recordUpdateCheckTime(timestampMillis: Long = System.currentTimeMillis()) {
        updateAndSave { it.copy(lastUpdateCheckMillis = timestampMillis) }
    }

    /**
     * Picks the next unseen slip from a curated situation pouch; resets cycle once all are read.
     */
    suspend fun drawCuratedSlip(pouchId: String, excludeSlipId: String? = null): StrategySlip? {
        val pouch = CuratedWisdom.findPouch(pouchId) ?: return null
        val currentSeen = _state.value.seenSlipIdsByPouch[pouchId].orEmpty()
        val unseen = pouch.slips.filter { it.id !in currentSeen && it.id != excludeSlipId }

        val chosen: StrategySlip
        val nextSeen: List<String>

        if (unseen.isNotEmpty()) {
            chosen = unseen.random()
            nextSeen = currentSeen + chosen.id
        } else {
            val pool = pouch.slips.filter { it.id != excludeSlipId }.ifEmpty { pouch.slips }
            chosen = pool.random()
            nextSeen = listOf(chosen.id)
        }

        updateAndSave { state ->
            state.copy(
                seenSlipIdsByPouch = state.seenSlipIdsByPouch + (pouchId to nextSeen),
            )
        }
        return chosen
    }

    /**
     * Records an opened slip into the user's Drawer (서랍), preserving existing bookmark status if same slip.
     */
    suspend fun recordOpenedSlip(
        slipId: String,
        isPersonal: Boolean,
        situationLabel: String,
        headline: String,
        perspective: String,
        actionStep: String,
        source: String,
        dye: SilkDye,
        memo: String = "",
    ): OpenedRecord {
        val now = System.currentTimeMillis()
        val record = OpenedRecord(
            id = UUID.randomUUID().toString(),
            slipId = slipId,
            isPersonal = isPersonal,
            situationLabel = situationLabel,
            headline = headline,
            perspective = perspective,
            actionStep = actionStep,
            source = source,
            dyeName = dye.name,
            openedAtMillis = now,
            memo = memo,
            isBookmarked = false,
        )
        updateAndSave { state ->
            val updatedPersonal = if (isPersonal) {
                state.personalPouches.map { pouch ->
                    if (pouch.id == slipId) {
                        pouch.copy(
                            isSealed = false,
                            openedCount = pouch.openedCount + 1,
                            lastOpenedAtMillis = now,
                        )
                    } else {
                        pouch
                    }
                }
            } else {
                state.personalPouches
            }
            state.copy(
                personalPouches = updatedPersonal,
                openedRecords = listOf(record) + state.openedRecords,
            )
        }
        return record
    }

    suspend fun updateRecordMemo(recordId: String, memo: String) {
        updateAndSave { state ->
            state.copy(
                openedRecords = state.openedRecords.map { rec ->
                    if (rec.id == recordId) rec.copy(memo = memo) else rec
                },
            )
        }
    }

    suspend fun toggleRecordBookmark(recordId: String) {
        updateAndSave { state ->
            state.copy(
                openedRecords = state.openedRecords.map { rec ->
                    if (rec.id == recordId) rec.copy(isBookmarked = !rec.isBookmarked) else rec
                },
            )
        }
    }

    suspend fun deleteRecord(recordId: String) {
        updateAndSave { state ->
            state.copy(
                openedRecords = state.openedRecords.filterNot { it.id == recordId },
            )
        }
    }

    suspend fun savePersonalPouch(
        id: String? = null,
        triggerLabel: String,
        headline: String,
        actionStep: String,
        dye: SilkDye,
    ): PersonalPouch {
        val now = System.currentTimeMillis()
        val pouch = if (id == null) {
            PersonalPouch(
                id = "personal_${UUID.randomUUID()}",
                triggerLabel = triggerLabel.trim(),
                headline = headline.trim(),
                actionStep = actionStep.trim(),
                dyeName = dye.name,
                createdAtMillis = now,
                isSealed = true,
            )
        } else {
            val existing = _state.value.personalPouches.firstOrNull { it.id == id }
            PersonalPouch(
                id = id,
                triggerLabel = triggerLabel.trim(),
                headline = headline.trim(),
                actionStep = actionStep.trim(),
                dyeName = dye.name,
                createdAtMillis = existing?.createdAtMillis ?: now,
                isSealed = true,
                openedCount = existing?.openedCount ?: 0,
                lastOpenedAtMillis = existing?.lastOpenedAtMillis,
            )
        }

        updateAndSave { state ->
            val exists = state.personalPouches.any { it.id == pouch.id }
            val updated = if (exists) {
                state.personalPouches.map { if (it.id == pouch.id) pouch else it }
            } else {
                listOf(pouch) + state.personalPouches
            }
            state.copy(personalPouches = updated)
        }
        return pouch
    }

    suspend fun resealPersonalPouch(pouchId: String) {
        updateAndSave { state ->
            state.copy(
                personalPouches = state.personalPouches.map { pouch ->
                    if (pouch.id == pouchId) pouch.copy(isSealed = true) else pouch
                },
            )
        }
    }

    suspend fun deletePersonalPouch(pouchId: String) {
        updateAndSave { state ->
            state.copy(
                personalPouches = state.personalPouches.filterNot { it.id == pouchId },
            )
        }
    }
}
