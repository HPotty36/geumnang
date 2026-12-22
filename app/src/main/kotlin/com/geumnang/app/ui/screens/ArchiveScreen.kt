package com.geumnang.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.geumnang.app.data.OpenedRecord
import com.geumnang.app.ui.ArchiveFilter
import com.geumnang.app.ui.components.GeumnangIcons
import com.geumnang.app.ui.theme.GowunBatang
import com.geumnang.app.ui.theme.LocalGeumnangPalette
import com.geumnang.app.ui.theme.Pretendard
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Daygram-inspired chronological Drawer (서랍):
 * Left date anchor + hairline timeline stem + editorial slip summary & user memo.
 */
@Composable
fun ArchiveScreen(
    records: List<OpenedRecord>,
    activeFilter: ArchiveFilter,
    onSelectFilter: (ArchiveFilter) -> Unit,
    onOpenRecord: (OpenedRecord) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalGeumnangPalette.current

    val filtered = remember(records, activeFilter) {
        when (activeFilter) {
            ArchiveFilter.ALL -> records
            ArchiveFilter.BOOKMARKED -> records.filter { it.isBookmarked }
            ArchiveFilter.PERSONAL -> records.filter { it.isPersonal }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(palette.ground),
    ) {
        // Editorial header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom,
            ) {
                Text(
                    text = "서랍",
                    fontFamily = GowunBatang,
                    fontWeight = FontWeight.Bold,
                    fontSize = 23.sp,
                    letterSpacing = (-0.3).sp,
                    color = palette.inkPrimary,
                )
                Text(
                    text = "꺼내 본 기록 ${filtered.size}",
                    fontFamily = Pretendard,
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp,
                    color = palette.inkTertiary,
                )
            }

            // Hairline-underlined filter tabs (clean editorial style, no chunky pill chips)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                ArchiveFilter.entries.forEach { filter ->
                    val selected = filter == activeFilter
                    Column(
                        modifier = Modifier
                            .clickable { onSelectFilter(filter) }
                            .padding(top = 2.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = filter.label,
                            fontFamily = Pretendard,
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                            fontSize = 14.sp,
                            color = if (selected) palette.inkPrimary else palette.inkTertiary,
                            modifier = Modifier.padding(bottom = 8.dp),
                        )
                        Box(
                            modifier = Modifier
                                .width(28.dp)
                                .height(1.5.dp)
                                .background(if (selected) palette.inkPrimary else palette.ground),
                        )
                    }
                }
            }
        }

        HorizontalDivider(thickness = 0.75.dp, color = palette.hairline)

        if (filtered.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 32.dp),
                contentAlignment = Alignment.Center,
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = when (activeFilter) {
                            ArchiveFilter.ALL -> "아직 열어본 주머니가 없습니다."
                            ArchiveFilter.BOOKMARKED -> "간직해 둔 꾀가 아직 없습니다."
                            ArchiveFilter.PERSONAL -> "직접 묶어 열어본 기록이 아직 없습니다."
                        },
                        style = MaterialTheme.typography.titleLarge,
                        color = palette.inkPrimary,
                    )
                    Text(
                        text = "힘든 순간이 올 때 주머니의 매듭을 풀어 꺼내보면 이곳에 차곡차곡 쌓입니다.",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.inkSecondary,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 8.dp),
            ) {
                items(
                    items = filtered,
                    key = { it.id },
                ) { record ->
                    DaygramTimelineRow(
                        record = record,
                        onClick = { onOpenRecord(record) },
                    )
                    HorizontalDivider(
                        thickness = 0.75.dp,
                        color = palette.hairline.copy(alpha = 0.7f),
                        modifier = Modifier.padding(start = 74.dp, end = 20.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun DaygramTimelineRow(
    record: OpenedRecord,
    onClick: () -> Unit,
) {
    val palette = LocalGeumnangPalette.current
    val dayFmt = remember { SimpleDateFormat("MM.dd", Locale.KOREA) }
    val weekdayFmt = remember { SimpleDateFormat("E", Locale.KOREA) }
    val dateObj = remember(record.openedAtMillis) { Date(record.openedAtMillis) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        // Left date anchor column (Daygram style)
        Column(
            modifier = Modifier.width(40.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = dayFmt.format(dateObj),
                fontFamily = Pretendard,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                color = palette.inkPrimary,
            )
            Text(
                text = weekdayFmt.format(dateObj),
                fontFamily = Pretendard,
                fontWeight = FontWeight.Normal,
                fontSize = 11.sp,
                color = palette.inkTertiary,
            )
        }

        // Subtle vertical silk-dye marker
        Box(
            modifier = Modifier
                .padding(top = 4.dp)
                .width(2.dp)
                .fillMaxHeight()
                .background(record.dye.fabric.copy(alpha = if (palette.isDark) 0.9f else 0.7f)),
        )

        // Right editorial content block
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = record.situationLabel,
                    fontFamily = Pretendard,
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.sp,
                    color = palette.inkSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )

                if (record.isBookmarked) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(palette.seal),
                    )
                }
            }

            Text(
                text = record.headline.replace("\n", " "),
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 15.sp,
                    lineHeight = 23.sp,
                ),
                color = palette.inkPrimary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )

            if (record.memo.isNotBlank()) {
                Text(
                    text = record.memo,
                    fontFamily = Pretendard,
                    fontWeight = FontWeight.Normal,
                    fontSize = 13.sp,
                    lineHeight = 19.sp,
                    color = palette.inkSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
fun ArchiveDetailScreen(
    record: OpenedRecord,
    onToggleBookmark: () -> Unit,
    onSaveMemo: (String) -> Unit,
    onShare: () -> Unit,
    onDelete: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalGeumnangPalette.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(palette.ground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding(),
    ) {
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
                    contentDescription = "서랍으로 돌아가기",
                    tint = palette.inkPrimary,
                    modifier = Modifier.size(20.dp),
                )
                Text(
                    text = "서랍",
                    fontFamily = Pretendard,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = palette.inkPrimary,
                )
            }
        }

        UnfoldedSlipStage(
            record = record,
            isPersonal = record.isPersonal,
            onDrawAnother = null,
            onToggleBookmark = onToggleBookmark,
            onSaveMemo = onSaveMemo,
            onShare = onShare,
            onResealPersonal = null,
            onFinish = onClose,
            onDeleteRecord = onDelete,
            modifier = Modifier.weight(1f),
        )
    }
}
