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
import com.geumnang.app.update.ApkInstaller
import com.geumnang.app.update.CheckReleaseResult
import com.geumnang.app.update.DownloadResult
import com.geumnang.app.update.GitHubUpdater
import com.geumnang.app.update.InstallLaunchOutcome
import com.geumnang.app.update.ReleaseInfo
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File

enum class RootTab {
    POUCHES, ARCHIVE
}

enum class ArchiveFilter(val label: String) {
    ALL("전체"),
    BOOKMARKED("간직한 꾀"),
    PERSONAL("내가 묶은 꾀"),
}

sealed interface UpdatePhase {
    data object Idle : UpdatePhase
    data object Checking : UpdatePhase
    data class UpToDate(val latestTag: String?) : UpdatePhase
    data class Available(val release: ReleaseInfo) : UpdatePhase
    data class Downloading(
        val release: ReleaseInfo,
        val downloadedBytes: Long,
        val totalBytes: Long,
    ) : UpdatePhase
    data class Verifying(val release: ReleaseInfo) : UpdatePhase
    data class ReadyToInstall(
        val release: ReleaseInfo,
        val apkFile: File,
        val needsPermissionGuide: Boolean = false,
    ) : UpdatePhase
    data class Error(val message: String) : UpdatePhase
}

data class UpdateUiState(
    val phase: UpdatePhase = UpdatePhase.Idle,
    val availableRelease: ReleaseInfo? = null,
)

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

    data object AppUpdate : ActiveOverlay
}

data class GeumnangUiState(
    val themePreference: ThemePreference = ThemePreference.SYSTEM,
    val currentTab: RootTab = RootTab.POUCHES,
    val archiveFilter: ArchiveFilter = ArchiveFilter.ALL,
    val situationPouches: List<SituationPouch> = CuratedWisdom.pouches,
    val personalPouches: List<PersonalPouch> = emptyList(),
    val openedRecords: List<OpenedRecord> = emptyList(),
    val overlay: ActiveOverlay = ActiveOverlay.None,
    val updateState: UpdateUiState = UpdateUiState(),
    val lastUpdateCheckMillis: Long = 0L,
    val toastMessage: String? = null,
)

class GeumnangViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = GeumnangRepository(application)
    private val updater = GitHubUpdater(application)

    private val _currentTab = MutableStateFlow(RootTab.POUCHES)
    private val _archiveFilter = MutableStateFlow(ArchiveFilter.ALL)
    private val _overlay = MutableStateFlow<ActiveOverlay>(ActiveOverlay.None)
    private val _updateState = MutableStateFlow(UpdateUiState())
    private val _toastMessage = MutableStateFlow<String?>(null)

    private var downloadJob: Job? = null

    init {
        maybeAutoCheckUpdate()
    }

    val uiState: StateFlow<GeumnangUiState> = combine(
        repository.state,
        _currentTab,
        _archiveFilter,
        _overlay,
        _updateState,
        _toastMessage,
    ) { values ->
        @Suppress("UNCHECKED_CAST")
        val persisted = values[0] as com.geumnang.app.data.PersistedState
        val tab = values[1] as RootTab
        val filter = values[2] as ArchiveFilter
        val overlay = values[3] as ActiveOverlay
        val updateState = values[4] as UpdateUiState
        val toast = values[5] as String?

        val themePref = ThemePreference.entries.firstOrNull { it.name == persisted.themeMode }
            ?: ThemePreference.SYSTEM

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
            updateState = updateState,
            lastUpdateCheckMillis = persisted.lastUpdateCheckMillis,
            toastMessage = toast,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = GeumnangUiState(),
    )

    private fun maybeAutoCheckUpdate() {
        val lastCheck = repository.state.value.lastUpdateCheckMillis
        val now = System.currentTimeMillis()
        if (now - lastCheck >= DAILY_CHECK_INTERVAL_MS) {
            checkForUpdates(silent = true)
        }
    }

    fun openUpdateScreen() {
        _overlay.value = ActiveOverlay.AppUpdate
        val phase = _updateState.value.phase
        if (phase is UpdatePhase.Idle) {
            checkForUpdates(silent = false)
        }
    }

    fun checkForUpdates(silent: Boolean = false) {
        if (_updateState.value.phase is UpdatePhase.Checking ||
            _updateState.value.phase is UpdatePhase.Downloading ||
            _updateState.value.phase is UpdatePhase.Verifying
        ) return

        viewModelScope.launch {
            if (!silent) {
                _updateState.update { it.copy(phase = UpdatePhase.Checking) }
            }
            when (val result = updater.checkLatestRelease()) {
                is CheckReleaseResult.UpdateAvailable -> {
                    repository.recordUpdateCheckTime()
                    _updateState.value = UpdateUiState(
                        phase = UpdatePhase.Available(result.release),
                        availableRelease = result.release,
                    )
                }

                is CheckReleaseResult.UpToDate -> {
                    repository.recordUpdateCheckTime()
                    if (!silent) {
                        _updateState.value = UpdateUiState(
                            phase = UpdatePhase.UpToDate(result.latestTag),
                            availableRelease = null,
                        )
                    }
                }

                CheckReleaseResult.NoReleasesYet -> {
                    repository.recordUpdateCheckTime()
                    if (!silent) {
                        _updateState.value = UpdateUiState(
                            phase = UpdatePhase.UpToDate(latestTag = null),
                            availableRelease = null,
                        )
                    }
                }

                is CheckReleaseResult.Error -> {
                    if (!silent) {
                        _updateState.update { it.copy(phase = UpdatePhase.Error(result.message)) }
                    }
                }
            }
        }
    }

    fun downloadAndInstallUpdate() {
        val release = (_updateState.value.phase as? UpdatePhase.Available)?.release
            ?: _updateState.value.availableRelease
            ?: return

        downloadJob?.cancel()
        downloadJob = viewModelScope.launch {
            _updateState.update {
                it.copy(
                    phase = UpdatePhase.Downloading(
                        release = release,
                        downloadedBytes = 0L,
                        totalBytes = release.apkSizeBytes,
                    ),
                )
            }

            try {
                val result = updater.downloadAndVerifyApk(
                    release = release,
                    onProgress = { downloaded, total ->
                        _updateState.update {
                            it.copy(
                                phase = UpdatePhase.Downloading(
                                    release = release,
                                    downloadedBytes = downloaded,
                                    totalBytes = total,
                                ),
                            )
                        }
                    },
                    onVerifying = {
                        _updateState.update { it.copy(phase = UpdatePhase.Verifying(release)) }
                    },
                )

                when (result) {
                    is DownloadResult.Success -> {
                        launchApkInstall(release, result.apkFile)
                    }
                    is DownloadResult.Error -> {
                        _updateState.update { it.copy(phase = UpdatePhase.Error(result.message)) }
                    }
                }
            } catch (_: CancellationException) {
                _updateState.update {
                    it.copy(phase = UpdatePhase.Available(release))
                }
            }
        }
    }

    fun cancelDownload() {
        downloadJob?.cancel()
        downloadJob = null
    }

    fun installReadyApk() {
        val ready = _updateState.value.phase as? UpdatePhase.ReadyToInstall ?: return
        launchApkInstall(ready.release, ready.apkFile)
    }

    private fun launchApkInstall(release: ReleaseInfo, apkFile: File) {
        val outcome = ApkInstaller.launchInstall(getApplication(), apkFile)
        when (outcome) {
            InstallLaunchOutcome.INSTALLER_OPENED -> {
                _updateState.update {
                    it.copy(
                        phase = UpdatePhase.ReadyToInstall(
                            release = release,
                            apkFile = apkFile,
                            needsPermissionGuide = false,
                        ),
                    )
                }
            }
            InstallLaunchOutcome.PERMISSION_SETTINGS_OPENED -> {
                _updateState.update {
                    it.copy(
                        phase = UpdatePhase.ReadyToInstall(
                            release = release,
                            apkFile = apkFile,
                            needsPermissionGuide = true,
                        ),
                    )
                }
                _toastMessage.value = "'이 출처 허용'을 켠 뒤 돌아와 설치하기를 눌러 주세요."
            }
            InstallLaunchOutcome.FAILED -> {
                _updateState.update {
                    it.copy(phase = UpdatePhase.Error("안드로이드 설치 화면을 열지 못했습니다."))
                }
            }
        }
    }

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

    companion object {
        private const val DAILY_CHECK_INTERVAL_MS = 24L * 60L * 60L * 1_000L
    }
}
