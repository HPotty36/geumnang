package com.geumnang.app.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.geumnang.app.data.CuratedWisdom
import com.geumnang.app.data.GeumnangRepository
import com.geumnang.app.data.OpenedRecord
import com.geumnang.app.data.PersonalPouch
import com.geumnang.app.data.SituationPouch
import com.geumnang.app.ui.theme.SilkDye
import com.geumnang.app.ui.theme.ThemePreference
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class RootTab {
    POUCHES, ARCHIVE
}

enum class ArchiveFilter(val label: String) {
    ALL("전체"),
    BOOKMARKED("간직한 꾀"),
    PERSONAL("내가 묶은 꾀"),
}

sealed interface ActiveOverlay {
    data object None : ActiveOverlay

    data class OpeningCurated(
        val pouch: SituationPouch,
        val activeRecord: OpenedRecord? = null,
    ) : ActiveOverlay

    data class OpeningPersonal(
        val pouch: PersonalPouch,
        val activeRecord: OpenedRecord? = null,
    ) : ActiveOverlay

    data class ViewingArchiveRecord(
        val recordId: String,
    ) : ActiveOverlay

    data class EditingPersonalPouch(
        val editingPouch: PersonalPouch? = null,
    ) : ActiveOverlay
}

data class GeumnangUiState(
    val themePreference: ThemePreference = ThemePreference.SYSTEM,
    val currentTab: RootTab = RootTab.POUCHES,
    val archiveFilter: ArchiveFilter = ArchiveFilter.ALL,
    val situationPouches: List<SituationPouch> = CuratedWisdom.pouches,
    val personalPouches: List<PersonalPouch> = emptyList(),
    val openedRecords: List<OpenedRecord> = emptyList(),
    val overlay: ActiveOverlay = ActiveOverlay.None,
    val toastMessage: String? = null,
)

class GeumnangViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = GeumnangRepository(application)

    private val _currentTab = MutableStateFlow(RootTab.POUCHES)
    private val _archiveFilter = MutableStateFlow(ArchiveFilter.ALL)
    private val _overlay = MutableStateFlow<ActiveOverlay>(ActiveOverlay.None)
    private val _toastMessage = MutableStateFlow<String?>(null)

    val uiState: StateFlow<GeumnangUiState> = combine(
        repository.state,
        _currentTab,
        _archiveFilter,
        _overlay,
        _toastMessage,
    ) { persisted, tab, filter, overlay, toast ->
        val themePref = ThemePreference.entries.firstOrNull { it.name == persisted.themeMode }
            ?: ThemePreference.SYSTEM

        // Keep activeRecord inside overlay synced with latest persisted record (bookmark/memo)
        val syncedOverlay = when (overlay) {
            is ActiveOverlay.OpeningCurated -> {
                val syncedRec = overlay.activeRecord?.let { rec ->
                    persisted.openedRecords.firstOrNull { it.id == rec.id } ?: rec
                }
                overlay.copy(activeRecord = syncedRec)
            }
            is ActiveOverlay.OpeningPersonal -> {
                val syncedPouch = persisted.personalPouches.firstOrNull { it.id == overlay.pouch.id }
                    ?: overlay.pouch
                val syncedRec = overlay.activeRecord?.let { rec ->
                    persisted.openedRecords.firstOrNull { it.id == rec.id } ?: rec
                }
                overlay.copy(pouch = syncedPouch, activeRecord = syncedRec)
            }
            else -> overlay
        }

        GeumnangUiState(
            themePreference = themePref,
            currentTab = tab,
            archiveFilter = filter,
            situationPouches = CuratedWisdom.pouches,
            personalPouches = persisted.personalPouches,
            openedRecords = persisted.openedRecords,
            overlay = syncedOverlay,
            toastMessage = toast,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = GeumnangUiState(),
    )

    fun selectTab(tab: RootTab) {
        _currentTab.value = tab
    }

    fun selectArchiveFilter(filter: ArchiveFilter) {
        _archiveFilter.value = filter
    }

    fun toggleDayNight(currentlyDark: Boolean) {
        viewModelScope.launch {
            val next = if (currentlyDark) ThemePreference.DAY else ThemePreference.NIGHT
            repository.setThemePreference(next)
        }
    }

    fun openCuratedPouch(pouch: SituationPouch) {
        _overlay.value = ActiveOverlay.OpeningCurated(pouch = pouch, activeRecord = null)
    }

    fun openPersonalPouch(pouch: PersonalPouch) {
        _overlay.value = ActiveOverlay.OpeningPersonal(pouch = pouch, activeRecord = null)
    }

    fun openArchiveRecord(recordId: String) {
        _overlay.value = ActiveOverlay.ViewingArchiveRecord(recordId = recordId)
    }

    fun openCreatePersonalPouch(existing: PersonalPouch? = null) {
        _overlay.value = ActiveOverlay.EditingPersonalPouch(editingPouch = existing)
    }

    fun closeOverlay() {
        _overlay.value = ActiveOverlay.None
    }

    fun clearToast() {
        _toastMessage.value = null
    }

    fun unsealCuratedPouch(pouch: SituationPouch) {
        viewModelScope.launch {
            val slip = repository.drawCuratedSlip(pouch.id) ?: return@launch
            val record = repository.recordOpenedSlip(
                slipId = slip.id,
                isPersonal = false,
                situationLabel = pouch.label,
                headline = slip.headline,
                perspective = slip.perspective,
                actionStep = slip.actionStep,
                source = slip.source,
                dye = pouch.dye,
            )
            _overlay.update { current ->
                if (current is ActiveOverlay.OpeningCurated && current.pouch.id == pouch.id) {
                    current.copy(activeRecord = record)
                } else {
                    current
                }
            }
        }
    }

    fun drawAnotherSlip(pouch: SituationPouch, currentSlipId: String) {
        viewModelScope.launch {
            val slip = repository.drawCuratedSlip(pouch.id, excludeSlipId = currentSlipId)
                ?: return@launch
            val record = repository.recordOpenedSlip(
                slipId = slip.id,
                isPersonal = false,
                situationLabel = pouch.label,
                headline = slip.headline,
                perspective = slip.perspective,
                actionStep = slip.actionStep,
                source = slip.source,
                dye = pouch.dye,
            )
            _overlay.update { current ->
                if (current is ActiveOverlay.OpeningCurated && current.pouch.id == pouch.id) {
                    current.copy(activeRecord = record)
                } else {
                    current
                }
            }
        }
    }

    fun unsealPersonalPouch(pouch: PersonalPouch) {
        viewModelScope.launch {
            val record = repository.recordOpenedSlip(
                slipId = pouch.id,
                isPersonal = true,
                situationLabel = pouch.triggerLabel,
                headline = pouch.headline,
                perspective = "평온한 날의 내가 오늘을 위해 미리 적어 봉인해 둔 꾀입니다.",
                actionStep = pouch.actionStep,
                source = "내가 미리 묶어둔 주머니",
                dye = pouch.dye,
            )
            _overlay.update { current ->
                if (current is ActiveOverlay.OpeningPersonal && current.pouch.id == pouch.id) {
                    current.copy(activeRecord = record)
                } else {
                    current
                }
            }
        }
    }

    fun saveRecordMemo(recordId: String, memo: String) {
        viewModelScope.launch {
            repository.updateRecordMemo(recordId, memo.trim())
        }
    }

    fun toggleBookmark(recordId: String) {
        viewModelScope.launch {
            repository.toggleRecordBookmark(recordId)
        }
    }

    fun deleteArchiveRecord(recordId: String) {
        viewModelScope.launch {
            repository.deleteRecord(recordId)
            if (_overlay.value is ActiveOverlay.ViewingArchiveRecord) {
                _overlay.value = ActiveOverlay.None
            }
            _toastMessage.value = "서랍에서 기록을 비웠습니다."
        }
    }

    fun savePersonalPouch(
        editingId: String?,
        triggerLabel: String,
        headline: String,
        actionStep: String,
        dye: SilkDye,
    ) {
        if (triggerLabel.isBlank() || headline.isBlank()) return
        viewModelScope.launch {
            repository.savePersonalPouch(
                id = editingId,
                triggerLabel = triggerLabel,
                headline = headline,
                actionStep = actionStep,
                dye = dye,
            )
            _overlay.value = ActiveOverlay.None
            _toastMessage.value = if (editingId == null) {
                "새 꾀주머니를 매듭지어 봉인했습니다."
            } else {
                "주머니를 고쳐 다시 봉인했습니다."
            }
        }
    }

    fun resealPersonalPouch(pouchId: String) {
        viewModelScope.launch {
            repository.resealPersonalPouch(pouchId)
            _overlay.value = ActiveOverlay.None
            _toastMessage.value = "다음 위기를 위해 다시 매듭을 묶어두었습니다."
        }
    }

    fun deletePersonalPouch(pouchId: String) {
        viewModelScope.launch {
            repository.deletePersonalPouch(pouchId)
            _overlay.value = ActiveOverlay.None
            _toastMessage.value = "주머니를 정리했습니다."
        }
    }
}
