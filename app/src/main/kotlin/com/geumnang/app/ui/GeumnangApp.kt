package com.geumnang.app.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.geumnang.app.data.OpenedRecord
import com.geumnang.app.ui.components.GeumnangIcons
import com.geumnang.app.ui.screens.ArchiveDetailScreen
import com.geumnang.app.ui.screens.ArchiveScreen
import com.geumnang.app.ui.screens.CreatePouchScreen
import com.geumnang.app.ui.screens.HomeScreen
import com.geumnang.app.ui.screens.PouchOpenScreen
import com.geumnang.app.ui.screens.UpdateScreen
import com.geumnang.app.ui.theme.GeumnangTheme
import com.geumnang.app.ui.theme.LocalGeumnangPalette
import com.geumnang.app.ui.theme.Pretendard
import kotlinx.coroutines.delay

@Composable
fun GeumnangApp(
    viewModel: GeumnangViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    GeumnangTheme(preference = uiState.themePreference) {
        GeumnangAppContent(
            uiState = uiState,
            onSelectTab = viewModel::selectTab,
            onSelectArchiveFilter = viewModel::selectArchiveFilter,
            onToggleTheme = viewModel::toggleDayNight,
            onOpenSituation = viewModel::openCuratedPouch,
            onOpenPersonal = viewModel::openPersonalPouch,
            onCreatePersonal = { viewModel.openCreatePersonalPouch(null) },
            onEditPersonal = { viewModel.openCreatePersonalPouch(it) },
            onOpenUpdate = viewModel::openUpdateScreen,
            onCheckUpdates = { viewModel.checkForUpdates(silent = false) },
            onDownloadUpdate = viewModel::downloadAndInstallUpdate,
            onInstallReadyApk = viewModel::installReadyApk,
            onCancelDownload = viewModel::cancelDownload,
            onOpenUrl = { url -> openUrl(context, url) },
            onUnsealCurated = viewModel::unsealCuratedPouch,
            onDrawAnother = viewModel::drawAnotherSlip,
            onUnsealPersonal = viewModel::unsealPersonalPouch,
            onResealPersonal = viewModel::resealPersonalPouch,
            onSavePersonal = viewModel::savePersonalPouch,
            onDeletePersonal = viewModel::deletePersonalPouch,
            onOpenArchiveRecord = viewModel::openArchiveRecord,
            onToggleBookmark = viewModel::toggleBookmark,
            onSaveMemo = viewModel::saveRecordMemo,
            onDeleteRecord = viewModel::deleteArchiveRecord,
            onShareRecord = { shareSlip(context, it) },
            onCloseOverlay = viewModel::closeOverlay,
            onClearToast = viewModel::clearToast,
        )
    }
}

@Composable
fun GeumnangAppContent(
    uiState: GeumnangUiState,
    onSelectTab: (RootTab) -> Unit,
    onSelectArchiveFilter: (ArchiveFilter) -> Unit,
    onToggleTheme: (Boolean) -> Unit,
    onOpenSituation: (com.geumnang.app.data.SituationPouch) -> Unit,
    onOpenPersonal: (com.geumnang.app.data.PersonalPouch) -> Unit,
    onCreatePersonal: () -> Unit,
    onEditPersonal: (com.geumnang.app.data.PersonalPouch) -> Unit,
    onOpenUpdate: () -> Unit,
    onCheckUpdates: () -> Unit,
    onDownloadUpdate: () -> Unit,
    onInstallReadyApk: () -> Unit,
    onCancelDownload: () -> Unit,
    onOpenUrl: (String) -> Unit,
    onUnsealCurated: (com.geumnang.app.data.SituationPouch) -> Unit,
    onDrawAnother: (com.geumnang.app.data.SituationPouch, String) -> Unit,
    onUnsealPersonal: (com.geumnang.app.data.PersonalPouch) -> Unit,
    onResealPersonal: (String) -> Unit,
    onSavePersonal: (String?, String, String, String, com.geumnang.app.ui.theme.SilkDye) -> Unit,
    onDeletePersonal: (String) -> Unit,
    onOpenArchiveRecord: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onSaveMemo: (String, String) -> Unit,
    onDeleteRecord: (String) -> Unit,
    onShareRecord: (OpenedRecord) -> Unit,
    onCloseOverlay: () -> Unit,
    onClearToast: () -> Unit,
) {
    val palette = LocalGeumnangPalette.current

    BackHandler(enabled = uiState.overlay != ActiveOverlay.None) {
        onCloseOverlay()
    }

    LaunchedEffect(uiState.toastMessage) {
        if (uiState.toastMessage != null) {
            delay(2_400L)
            onClearToast()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.ground),
    ) {
        // Main 2-tab shell (주머니 / 서랍)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
        ) {
            AnimatedContent(
                targetState = uiState.currentTab,
                transitionSpec = { fadeIn(tween(180)) togetherWith fadeOut(tween(140)) },
                label = "root_tab_switch",
                modifier = Modifier.weight(1f),
            ) { tab ->
                when (tab) {
                    RootTab.POUCHES -> HomeScreen(
                        situationPouches = uiState.situationPouches,
                        personalPouches = uiState.personalPouches,
                        availableUpdate = uiState.updateState.availableRelease,
                        onOpenSituation = onOpenSituation,
                        onOpenPersonal = onOpenPersonal,
                        onCreatePersonal = onCreatePersonal,
                        onOpenUpdate = onOpenUpdate,
                        onToggleTheme = onToggleTheme,
                    )
                    RootTab.ARCHIVE -> ArchiveScreen(
                        records = uiState.openedRecords,
                        activeFilter = uiState.archiveFilter,
                        onSelectFilter = onSelectArchiveFilter,
                        onOpenRecord = { onOpenArchiveRecord(it.id) },
                    )
                }
            }

            // Quiet hairline bottom navigation bar (2 focused destinations)
            HorizontalDivider(thickness = 0.75.dp, color = palette.hairline)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(palette.ground)
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                BottomNavItem(
                    label = "주머니",
                    icon = GeumnangIcons.Pouch,
                    selected = uiState.currentTab == RootTab.POUCHES,
                    onClick = { onSelectTab(RootTab.POUCHES) },
                    modifier = Modifier.weight(1f),
                )
                BottomNavItem(
                    label = "서랍",
                    icon = GeumnangIcons.Drawer,
                    selected = uiState.currentTab == RootTab.ARCHIVE,
                    onClick = { onSelectTab(RootTab.ARCHIVE) },
                    modifier = Modifier.weight(1f),
                )
            }
        }

        // Full-screen quiet overlays for Unsealing Ritual, Strategy Slip, Create Pouch, Archive Detail
        AnimatedVisibility(
            visible = uiState.overlay != ActiveOverlay.None,
            enter = fadeIn(tween(220)) + slideInVertically(tween(260)) { it / 16 },
            exit = fadeOut(tween(180)) + slideOutVertically(tween(200)) { it / 20 },
        ) {
            when (val overlay = uiState.overlay) {
                ActiveOverlay.None -> Unit

                is ActiveOverlay.OpeningCurated -> PouchOpenScreen(
                    pouchLabel = overlay.pouch.label,
                    pouchHint = overlay.pouch.hint,
                    sealChar = overlay.pouch.sealChar,
                    dye = overlay.pouch.dye,
                    isPersonal = false,
                    activeRecord = overlay.activeRecord,
                    onUnsealComplete = { onUnsealCurated(overlay.pouch) },
                    onDrawAnother = {
                        val currentSlipId = overlay.activeRecord?.slipId.orEmpty()
                        onDrawAnother(overlay.pouch, currentSlipId)
                    },
                    onToggleBookmark = onToggleBookmark,
                    onSaveMemo = onSaveMemo,
                    onShare = onShareRecord,
                    onResealPersonal = null,
                    onEditPersonal = null,
                    onClose = onCloseOverlay,
                )

                is ActiveOverlay.OpeningPersonal -> PouchOpenScreen(
                    pouchLabel = overlay.pouch.triggerLabel,
                    pouchHint = "내가 미리 묶어둔 주머니",
                    sealChar = if (overlay.pouch.isSealed) "封" else "私",
                    dye = overlay.pouch.dye,
                    isPersonal = true,
                    activeRecord = overlay.activeRecord,
                    onUnsealComplete = { onUnsealPersonal(overlay.pouch) },
                    onDrawAnother = null,
                    onToggleBookmark = onToggleBookmark,
                    onSaveMemo = onSaveMemo,
                    onShare = onShareRecord,
                    onResealPersonal = { onResealPersonal(overlay.pouch.id) },
                    onEditPersonal = { onEditPersonal(overlay.pouch) },
                    onClose = onCloseOverlay,
                )

                is ActiveOverlay.ViewingArchiveRecord -> {
                    val record = uiState.openedRecords.firstOrNull { it.id == overlay.recordId }
                    if (record != null) {
                        ArchiveDetailScreen(
                            record = record,
                            onToggleBookmark = { onToggleBookmark(record.id) },
                            onSaveMemo = { onSaveMemo(record.id, it) },
                            onShare = { onShareRecord(record) },
                            onDelete = { onDeleteRecord(record.id) },
                            onClose = onCloseOverlay,
                        )
                    }
                }

                is ActiveOverlay.EditingPersonalPouch -> CreatePouchScreen(
                    editingPouch = overlay.editingPouch,
                    onSave = { trigger, headline, action, dye ->
                        onSavePersonal(overlay.editingPouch?.id, trigger, headline, action, dye)
                    },
                    onDelete = overlay.editingPouch?.let { pouch ->
                        { onDeletePersonal(pouch.id) }
                    },
                    onClose = onCloseOverlay,
                )

                ActiveOverlay.AppUpdate -> UpdateScreen(
                    updateState = uiState.updateState,
                    lastCheckedMillis = uiState.lastUpdateCheckMillis,
                    onCheckNow = onCheckUpdates,
                    onDownloadAndInstall = onDownloadUpdate,
                    onInstallReadyApk = onInstallReadyApk,
                    onCancelDownload = onCancelDownload,
                    onOpenReleasesPage = onOpenUrl,
                    onClose = onCloseOverlay,
                )
            }
        }

        // Restrained ink toast notification
        AnimatedVisibility(
            visible = uiState.toastMessage != null,
            enter = fadeIn(tween(180)) + slideInVertically { it / 2 },
            exit = fadeOut(tween(180)),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 74.dp, start = 24.dp, end = 24.dp),
        ) {
            uiState.toastMessage?.let { msg ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(palette.inkPrimary)
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                ) {
                    Text(
                        text = msg,
                        fontFamily = Pretendard,
                        fontWeight = FontWeight.Medium,
                        fontSize = 13.sp,
                        color = palette.ground,
                    )
                }
            }
        }
    }
}

@Composable
private fun BottomNavItem(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalGeumnangPalette.current
    val tint = if (selected) palette.inkPrimary else palette.inkTertiary

    Column(
        modifier = modifier
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            )
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = tint,
            modifier = Modifier.size(21.dp),
        )
        Text(
            text = label,
            fontFamily = Pretendard,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            fontSize = 11.sp,
            color = tint,
        )
    }
}

private fun shareSlip(context: Context, record: OpenedRecord) {
    val body = buildString {
        appendLine("[금낭 · ${record.situationLabel}]")
        appendLine()
        appendLine(record.headline)
        if (record.perspective.isNotBlank()) {
            appendLine()
            appendLine(record.perspective)
        }
        if (record.actionStep.isNotBlank()) {
            appendLine()
            appendLine("지금 바로 할 한 수: ${record.actionStep}")
        }
        appendLine()
        append("— ${record.source}")
    }
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, body)
    }
    context.startActivity(Intent.createChooser(intent, "꾀주머니 나누기"))
}

private fun openUrl(context: Context, url: String) {
    runCatching {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }
}
