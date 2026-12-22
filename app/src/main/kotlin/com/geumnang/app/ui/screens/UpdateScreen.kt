package com.geumnang.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.geumnang.app.BuildConfig
import com.geumnang.app.ui.UpdatePhase
import com.geumnang.app.ui.UpdateUiState
import com.geumnang.app.ui.components.GeumnangIcons
import com.geumnang.app.ui.components.SealStamp
import com.geumnang.app.ui.theme.GowunBatang
import com.geumnang.app.ui.theme.LocalGeumnangPalette
import com.geumnang.app.ui.theme.Pretendard
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun UpdateScreen(
    updateState: UpdateUiState,
    lastCheckedMillis: Long,
    onCheckNow: () -> Unit,
    onDownloadAndInstall: () -> Unit,
    onInstallReadyApk: () -> Unit,
    onCancelDownload: () -> Unit,
    onOpenReleasesPage: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalGeumnangPalette.current
    val scrollState = rememberScrollState()
    val dateFmt = remember { SimpleDateFormat("yyyy.MM.dd HH:mm", Locale.KOREA) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(palette.ground)
            .statusBarsPadding()
            .navigationBarsPadding(),
    ) {
        // Minimal top navigation bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .clickable(onClick = onClose)
                    .padding(horizontal = 4.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Icon(
                    imageVector = GeumnangIcons.Back,
                    contentDescription = "돌아가기",
                    tint = palette.inkPrimary,
                    modifier = Modifier.size(20.dp),
                )
                Text(
                    text = "업데이트",
                    fontFamily = Pretendard,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                    color = palette.inkPrimary,
                )
            }
        }

        HorizontalDivider(thickness = 0.75.dp, color = palette.hairline)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            // Current app version header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "금낭",
                            fontFamily = GowunBatang,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                            color = palette.inkPrimary,
                        )
                        SealStamp(
                            char = "錦",
                            size = 20.dp,
                            filled = true,
                            color = palette.seal,
                        )
                    }
                    Text(
                        text = "현재 버전 v${BuildConfig.VERSION_NAME}",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.inkSecondary,
                    )
                }

                if (lastCheckedMillis > 0L) {
                    Text(
                        text = "마지막 확인\n${dateFmt.format(Date(lastCheckedMillis))}",
                        fontFamily = Pretendard,
                        fontWeight = FontWeight.Normal,
                        fontSize = 11.sp,
                        lineHeight = 16.sp,
                        color = palette.inkTertiary,
                        textAlign = androidx.compose.ui.text.style.TextAlign.End,
                    )
                }
            }

            // Status frame (editorial hairline paper surface — pitch-black #0B0B0B in dark mode)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(palette.surface, RoundedCornerShape(4.dp))
                    .border(0.75.dp, palette.hairline, RoundedCornerShape(4.dp))
                    .padding(20.dp),
            ) {
                when (val phase = updateState.phase) {
                    UpdatePhase.Idle -> {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "GitHub 릴리스에서 새 버전을 확인합니다.",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.inkPrimary,
                            )
                            Text(
                                text = "앱을 열 때 하루 한 번 자동으로 확인하며, 내려받은 APK는 크기와 SHA-256을 검증한 뒤 설치합니다.",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.inkSecondary,
                            )
                        }
                    }

                    UpdatePhase.Checking -> {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "최신 버전을 확인하는 중입니다…",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.inkPrimary,
                            )
                            Text(
                                text = BuildConfig.GITHUB_REPO,
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.inkTertiary,
                            )
                        }
                    }

                    is UpdatePhase.UpToDate -> {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "현재 최신 버전입니다.",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.inkPrimary,
                            )
                            Text(
                                text = if (phase.latestTag != null) {
                                    "등록된 최신 릴리스(${phase.latestTag})와 같은 버전입니다."
                                } else {
                                    "아직 등록된 GitHub 릴리스가 없습니다. 새 버전이 배포되면 이곳에서 바로 설치할 수 있습니다."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.inkSecondary,
                            )
                        }
                    }

                    is UpdatePhase.Available -> {
                        ReleaseDetailsBlock(
                            tagName = phase.release.tagName,
                            title = phase.release.title,
                            notes = phase.release.notes,
                            sizeBytes = phase.release.apkSizeBytes,
                            hasSha256 = !phase.release.expectedSha256.isNullOrBlank(),
                        )
                    }

                    is UpdatePhase.Downloading -> {
                        val fraction = if (phase.totalBytes > 0L) {
                            (phase.downloadedBytes.toFloat() / phase.totalBytes.toFloat()).coerceIn(0f, 1f)
                        } else {
                            0f
                        }
                        val pct = (fraction * 100).toInt()
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(
                                text = "${phase.release.tagName} 내려받는 중 ($pct%)",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.inkPrimary,
                            )

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(2.5.dp)
                                    .background(palette.hairline),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(fraction)
                                        .height(2.5.dp)
                                        .background(palette.seal),
                                )
                            }

                            Text(
                                text = "${formatBytes(phase.downloadedBytes)} / ${formatBytes(phase.totalBytes)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.inkSecondary,
                            )
                        }
                    }

                    is UpdatePhase.Verifying -> {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "파일 무결성을 확인하는 중입니다…",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.inkPrimary,
                            )
                            Text(
                                text = "크기와 SHA-256 해시를 릴리스 정보와 대조하고 있습니다.",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.inkSecondary,
                            )
                        }
                    }

                    is UpdatePhase.ReadyToInstall -> {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                text = "${phase.release.tagName} 설치 준비가 끝났습니다.",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.inkPrimary,
                            )
                            Text(
                                text = if (phase.needsPermissionGuide) {
                                    "이 앱에서 알 수 없는 앱 설치를 허용한 뒤 돌아와 아래 '설치하기'를 눌러 주세요."
                                } else {
                                    "파일 검증을 마쳤습니다. 아래 버튼을 누르면 안드로이드 설치 화면이 열립니다."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = if (phase.needsPermissionGuide) palette.seal else palette.inkSecondary,
                            )
                        }
                    }

                    is UpdatePhase.Error -> {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "업데이트를 완료하지 못했습니다.",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.seal,
                            )
                            Text(
                                text = phase.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.inkSecondary,
                            )
                        }
                    }
                }
            }

            // Primary action button(s)
            when (val phase = updateState.phase) {
                is UpdatePhase.Available -> {
                    PrimaryActionButton(
                        label = "내려받아 설치하기",
                        enabled = true,
                        onClick = onDownloadAndInstall,
                    )
                }

                is UpdatePhase.Downloading -> {
                    SecondaryActionButton(
                        label = "다운로드 취소",
                        onClick = onCancelDownload,
                    )
                }

                is UpdatePhase.ReadyToInstall -> {
                    PrimaryActionButton(
                        label = if (phase.needsPermissionGuide) "권한 허용 후 설치하기" else "설치하기",
                        enabled = true,
                        onClick = onInstallReadyApk,
                    )
                }

                UpdatePhase.Checking, is UpdatePhase.Verifying -> {
                    PrimaryActionButton(
                        label = "확인 중…",
                        enabled = false,
                        onClick = {},
                    )
                }

                UpdatePhase.Idle, is UpdatePhase.UpToDate, is UpdatePhase.Error -> {
                    PrimaryActionButton(
                        label = "지금 업데이트 확인",
                        enabled = true,
                        onClick = onCheckNow,
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Quiet link to GitHub Releases page
            val releaseUrl = when (val phase = updateState.phase) {
                is UpdatePhase.Available -> phase.release.htmlUrl
                is UpdatePhase.Downloading -> phase.release.htmlUrl
                is UpdatePhase.ReadyToInstall -> phase.release.htmlUrl
                else -> "https://github.com/${BuildConfig.GITHUB_REPO}/releases"
            }

            Text(
                text = "GitHub 릴리스 페이지 열기",
                fontFamily = Pretendard,
                fontWeight = FontWeight.Medium,
                fontSize = 13.sp,
                color = palette.inkTertiary,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .clickable { onOpenReleasesPage(releaseUrl) }
                    .padding(vertical = 4.dp),
            )
        }
    }
}

@Composable
private fun ReleaseDetailsBlock(
    tagName: String,
    title: String,
    notes: String,
    sizeBytes: Long,
    hasSha256: Boolean,
) {
    val palette = LocalGeumnangPalette.current

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "새 버전 $tagName",
                fontFamily = GowunBatang,
                fontWeight = FontWeight.Bold,
                fontSize = 19.sp,
                color = palette.inkPrimary,
            )
            if (sizeBytes > 0L) {
                Text(
                    text = formatBytes(sizeBytes),
                    fontFamily = Pretendard,
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.sp,
                    color = palette.inkTertiary,
                )
            }
        }

        if (title.isNotBlank() && title != tagName) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = palette.inkSecondary,
            )
        }

        if (notes.isNotBlank()) {
            HorizontalDivider(thickness = 0.75.dp, color = palette.hairline)
            Text(
                text = notes,
                style = MaterialTheme.typography.bodyMedium,
                color = palette.inkSecondary,
            )
        }

        if (hasSha256) {
            Text(
                text = "설치 전 크기 및 SHA-256 무결성 검증을 지원합니다.",
                fontFamily = Pretendard,
                fontWeight = FontWeight.Normal,
                fontSize = 11.sp,
                color = palette.inkTertiary,
            )
        }
    }
}

@Composable
private fun PrimaryActionButton(
    label: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val palette = LocalGeumnangPalette.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(4.dp))
            .background(if (enabled) palette.inkPrimary else palette.muted)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(vertical = 15.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            fontFamily = Pretendard,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            color = if (enabled) palette.ground else palette.inkTertiary,
        )
    }
}

@Composable
private fun SecondaryActionButton(
    label: String,
    onClick: () -> Unit,
) {
    val palette = LocalGeumnangPalette.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(4.dp))
            .border(0.75.dp, palette.hairline, RoundedCornerShape(4.dp))
            .background(palette.surface)
            .clickable(onClick = onClick)
            .padding(vertical = 14.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            fontFamily = Pretendard,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            color = palette.inkSecondary,
        )
    }
}

private fun formatBytes(bytes: Long): String {
    if (bytes <= 0L) return "0 MB"
    val mb = bytes / (1024.0 * 1024.0)
    return String.format(Locale.US, "%.1f MB", mb)
}
