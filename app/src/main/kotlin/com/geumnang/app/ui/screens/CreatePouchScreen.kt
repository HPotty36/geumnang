package com.geumnang.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.geumnang.app.data.PersonalPouch
import com.geumnang.app.ui.components.GeumnangIcons
import com.geumnang.app.ui.components.SilkPouchEnvelope
import com.geumnang.app.ui.theme.GowunBatang
import com.geumnang.app.ui.theme.LocalGeumnangPalette
import com.geumnang.app.ui.theme.Pretendard
import com.geumnang.app.ui.theme.SilkDye

private val QuickTriggerSuggestions = listOf(
    "사표 던지고 싶을 때",
    "남과 비교하며 무너질 때",
    "실수로 자책이 멈추지 않을 때",
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CreatePouchScreen(
    editingPouch: PersonalPouch?,
    onSave: (triggerLabel: String, headline: String, actionStep: String, dye: SilkDye) -> Unit,
    onDelete: ((String) -> Unit)?,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalGeumnangPalette.current
    val haptic = LocalHapticFeedback.current
    val scrollState = rememberScrollState()

    var triggerLabel by remember(editingPouch?.id) {
        mutableStateOf(editingPouch?.triggerLabel.orEmpty())
    }
    var headline by remember(editingPouch?.id) {
        mutableStateOf(editingPouch?.headline.orEmpty())
    }
    var actionStep by remember(editingPouch?.id) {
        mutableStateOf(editingPouch?.actionStep.orEmpty())
    }
    var selectedDye by remember(editingPouch?.id) {
        mutableStateOf(editingPouch?.dye ?: SilkDye.INDIGO)
    }

    val canSave = triggerLabel.isNotBlank() && headline.isNotBlank()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(palette.ground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding(),
    ) {
        // Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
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
                    contentDescription = "취소",
                    tint = palette.inkPrimary,
                    modifier = Modifier.size(20.dp),
                )
                Text(
                    text = if (editingPouch == null) "새 꾀주머니 묶기" else "주머니 고쳐 쓰기",
                    fontFamily = Pretendard,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                    color = palette.inkPrimary,
                )
            }

            if (editingPouch != null && onDelete != null) {
                Text(
                    text = "삭제",
                    fontFamily = Pretendard,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp,
                    color = palette.seal,
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .clickable { onDelete(editingPouch.id) }
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                )
            }
        }

        HorizontalDivider(thickness = 0.75.dp, color = palette.hairline)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            // Live silk pouch preview
            SilkPouchEnvelope(
                title = triggerLabel.ifBlank { "언제 열어볼 주머니인가요?" },
                subtitle = "봉인 후에는 매듭을 풀어야 안의 글이 보입니다",
                sealChar = "封",
                dye = selectedDye,
                isSealedBadge = true,
                onClick = {},
            )

            // 1. Trigger condition
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "언제 열어볼 주머니인가요?",
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.inkPrimary,
                )
                EditorialField(
                    value = triggerLabel,
                    onValueChange = { triggerLabel = it },
                    placeholder = "예: 면접에서 떨어져 위축될 때",
                    textStyle = TextStyle(
                        fontFamily = GowunBatang,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        lineHeight = 25.sp,
                        color = palette.inkPrimary,
                    ),
                    minLines = 1,
                )

                if (triggerLabel.isBlank()) {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        QuickTriggerSuggestions.forEach { suggestion ->
                            Text(
                                text = suggestion,
                                fontFamily = Pretendard,
                                fontWeight = FontWeight.Normal,
                                fontSize = 12.sp,
                                color = palette.inkSecondary,
                                maxLines = 1,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(3.dp))
                                    .border(0.75.dp, palette.hairline, RoundedCornerShape(3.dp))
                                    .background(palette.surface)
                                    .clickable { triggerLabel = suggestion }
                                    .padding(horizontal = 10.dp, vertical = 6.dp),
                            )
                        }
                    }
                }
            }

            // 2. Strategy message for future self
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "그때의 나에게 건네는 꾀",
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.inkPrimary,
                )
                EditorialField(
                    value = headline,
                    onValueChange = { headline = it },
                    placeholder = "맑은 정신일 때만 할 수 있는 솔직하고 차분한 조언을 적어두세요.",
                    textStyle = TextStyle(
                        fontFamily = GowunBatang,
                        fontWeight = FontWeight.Normal,
                        fontSize = 16.sp,
                        lineHeight = 27.sp,
                        color = palette.inkPrimary,
                    ),
                    minLines = 4,
                )
            }

            // 3. Optional concrete 1-minute action
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "지금 당장 할 한 수 (선택)",
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.inkPrimary,
                )
                EditorialField(
                    value = actionStep,
                    onValueChange = { actionStep = it },
                    placeholder = "예: 산책 15분 다녀오기, 1시간 뒤에 다시 생각하기",
                    textStyle = TextStyle(
                        fontFamily = Pretendard,
                        fontWeight = FontWeight.Normal,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        color = palette.inkPrimary,
                    ),
                    minLines = 2,
                )
            }

            // 4. Natural Korean Silk Dye Picker
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "비단 빛깔",
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.inkPrimary,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SilkDye.entries.forEach { dye ->
                        val isSelected = dye == selectedDye
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(4.dp))
                                .border(
                                    width = if (isSelected) 1.5.dp else 0.75.dp,
                                    color = if (isSelected) palette.seal else palette.hairline,
                                    shape = RoundedCornerShape(4.dp),
                                )
                                .background(palette.surface)
                                .clickable {
                                    selectedDye = dye
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                }
                                .padding(vertical = 8.dp, horizontal = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(22.dp)
                                    .clip(RoundedCornerShape(2.dp))
                                    .background(dye.fabric),
                            )
                            Text(
                                text = dye.displayName,
                                fontFamily = Pretendard,
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                fontSize = 11.sp,
                                color = if (isSelected) palette.inkPrimary else palette.inkSecondary,
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        // Bottom commit bar
        HorizontalDivider(thickness = 0.75.dp, color = palette.hairline)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.ground)
                .padding(horizontal = 20.dp, vertical = 14.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(4.dp))
                    .background(if (canSave) palette.inkPrimary else palette.muted)
                    .clickable(enabled = canSave) {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        onSave(triggerLabel, headline, actionStep, selectedDye)
                    }
                    .padding(vertical = 15.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = if (editingPouch == null) "매듭 묶어 봉인하기" else "고쳐서 다시 봉인하기",
                    fontFamily = Pretendard,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                    color = if (canSave) palette.ground else palette.inkTertiary,
                )
            }
        }
    }
}

@Composable
private fun EditorialField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    textStyle: TextStyle,
    minLines: Int,
) {
    val palette = LocalGeumnangPalette.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(palette.surface, RoundedCornerShape(4.dp))
            .border(0.75.dp, palette.hairline, RoundedCornerShape(4.dp))
            .padding(horizontal = 14.dp, vertical = 13.dp),
    ) {
        if (value.isEmpty()) {
            Text(
                text = placeholder,
                style = textStyle.copy(
                    color = palette.inkTertiary,
                    fontWeight = FontWeight.Normal,
                ),
            )
        }
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            textStyle = textStyle,
            cursorBrush = SolidColor(palette.seal),
            minLines = minLines,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
