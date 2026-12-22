package com.geumnang.app.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.geumnang.app.data.OpenedRecord
import com.geumnang.app.ui.components.GeumnangIcons
import com.geumnang.app.ui.components.HeroSilkPouchCanvas
import com.geumnang.app.ui.components.SealStamp
import com.geumnang.app.ui.theme.GowunBatang
import com.geumnang.app.ui.theme.LocalGeumnangPalette
import com.geumnang.app.ui.theme.Pretendard
import com.geumnang.app.ui.theme.SilkDye
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PouchOpenScreen(
    pouchLabel: String,
    pouchHint: String,
    sealChar: String,
    dye: SilkDye,
    isPersonal: Boolean,
    activeRecord: OpenedRecord?,
    onUnsealComplete: () -> Unit,
    onDrawAnother: (() -> Unit)?,
    onToggleBookmark: (String) -> Unit,
    onSaveMemo: (String, String) -> Unit,
    onShare: (OpenedRecord) -> Unit,
    onResealPersonal: (() -> Unit)?,
    onEditPersonal: (() -> Unit)?,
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
        // Minimal top navigation bar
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
                    contentDescription = "돌아가기",
                    tint = palette.inkPrimary,
                    modifier = Modifier.size(20.dp),
                )
                Text(
                    text = if (activeRecord == null) "주머니함" else "닫기",
                    fontFamily = Pretendard,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = palette.inkPrimary,
                )
            }

            if (activeRecord != null && isPersonal && onEditPersonal != null) {
                Text(
                    text = "고쳐 쓰기",
                    fontFamily = Pretendard,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp,
                    color = palette.inkSecondary,
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .clickable(onClick = onEditPersonal)
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                )
            }
        }

        AnimatedContent(
            targetState = activeRecord,
            transitionSpec = {
                (fadeIn(tween(340, easing = FastOutSlowInEasing)) +
                    slideInVertically(tween(380, easing = FastOutSlowInEasing)) { it / 12 }) togetherWith
                    fadeOut(tween(180))
            },
            label = "pouch_unseal_transition",
            modifier = Modifier.weight(1f),
        ) { record ->
            if (record == null) {
                SealedRitualStage(
                    pouchLabel = pouchLabel,
                    pouchHint = pouchHint,
                    sealChar = sealChar,
                    dye = dye,
                    isPersonal = isPersonal,
                    onUnsealComplete = onUnsealComplete,
                )
            } else {
                UnfoldedSlipStage(
                    record = record,
                    isPersonal = isPersonal,
                    onDrawAnother = onDrawAnother,
                    onToggleBookmark = { onToggleBookmark(record.id) },
                    onSaveMemo = { text -> onSaveMemo(record.id, text) },
                    onShare = { onShare(record) },
                    onResealPersonal = onResealPersonal,
                    onFinish = onClose,
                )
            }
        }
    }
}

@Composable
private fun SealedRitualStage(
    pouchLabel: String,
    pouchHint: String,
    sealChar: String,
    dye: SilkDye,
    isPersonal: Boolean,
    onUnsealComplete: () -> Unit,
) {
    val palette = LocalGeumnangPalette.current
    val haptic = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()

    val progress = remember { Animatable(0f) }
    var isHolding by remember { mutableStateOf(false) }
    var triggered by remember { mutableStateOf(false) }

    // Smooth hold-to-untie loop with progressive subtle haptics
    LaunchedEffect(isHolding) {
        if (isHolding && !triggered) {
            var lastStep = 0
            while (isHolding && progress.value < 1f) {
                val next = (progress.value + 0.032f).coerceAtMost(1f)
                progress.snapTo(next)
                val step = when {
                    next >= 0.85f -> 3
                    next >= 0.55f -> 2
                    next >= 0.25f -> 1
                    else -> 0
                }
                if (step > lastStep) {
                    lastStep = step
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                }
                delay(24L)
            }
            if (progress.value >= 1f && !triggered) {
                triggered = true
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                delay(110L)
                onUnsealComplete()
            }
        } else if (!isHolding && !triggered && progress.value > 0f) {
            progress.animateTo(
                targetValue = 0f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium,
                ),
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        // Quiet situation subtitle
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text(
                text = if (isPersonal) "내가 미리 묶어둔 주머니" else pouchHint,
                style = MaterialTheme.typography.bodySmall,
                color = palette.inkTertiary,
                textAlign = TextAlign.Center,
            )
            Text(
                text = pouchLabel,
                style = MaterialTheme.typography.headlineMedium,
                color = palette.inkPrimary,
                textAlign = TextAlign.Center,
            )
        }

        // Interactive silk pouch: press-and-hold OR pull downward to untie the knot
        Box(
            modifier = Modifier
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = {
                            if (triggered) return@detectTapGestures
                            isHolding = true
                            tryAwaitRelease()
                            isHolding = false
                        },
                    )
                }
                .pointerInput(Unit) {
                    detectVerticalDragGestures(
                        onDragEnd = {
                            if (!triggered) {
                                scope.launch {
                                    if (progress.value >= 0.85f) {
                                        triggered = true
                                        progress.animateTo(1f, tween(120))
                                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                        onUnsealComplete()
                                    } else {
                                        progress.animateTo(0f, spring())
                                    }
                                }
                            }
                        },
                        onDragCancel = {
                            if (!triggered) {
                                scope.launch { progress.animateTo(0f, spring()) }
                            }
                        },
                        onVerticalDrag = { _, dragAmount ->
                            if (triggered) return@detectVerticalDragGestures
                            if (dragAmount > 0f) {
                                scope.launch {
                                    val next = (progress.value + dragAmount / 320f).coerceIn(0f, 1f)
                                    progress.snapTo(next)
                                    if (next >= 1f && !triggered) {
                                        triggered = true
                                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                        onUnsealComplete()
                                    }
                                }
                            }
                        },
                    )
                },
            contentAlignment = Alignment.Center,
        ) {
            HeroSilkPouchCanvas(
                dye = dye,
                label = pouchLabel,
                sealChar = sealChar,
                unsealProgress = progress.value,
            )
        }

        // Tactile instruction & hairline progress gauge + accessible single-tap option
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(
                text = when {
                    progress.value > 0.65f -> "조금만 더, 매듭이 풀리고 있습니다"
                    progress.value > 0.05f -> "천천히 숨을 고르며 매듭을 푸는 중"
                    else -> "주머니를 길게 누르거나 아래로 당겨 매듭을 푸세요"
                },
                style = MaterialTheme.typography.bodySmall,
                color = if (progress.value > 0.05f) palette.seal else palette.inkSecondary,
                textAlign = TextAlign.Center,
            )

            // Crisp hairline progress bar (zero bulky ring or neon glow)
            Box(
                modifier = Modifier
                    .width(160.dp)
                    .height(2.dp)
                    .background(palette.hairline),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress.value)
                        .height(2.dp)
                        .background(palette.seal),
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "바로 열어보기",
                fontFamily = Pretendard,
                fontWeight = FontWeight.Medium,
                fontSize = 13.sp,
                color = palette.inkTertiary,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .clickable {
                        if (!triggered) {
                            triggered = true
                            scope.launch {
                                progress.animateTo(1f, tween(280, easing = FastOutSlowInEasing))
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                onUnsealComplete()
                            }
                        }
                    }
                    .padding(horizontal = 12.dp, vertical = 6.dp),
            )
        }
    }
}

/**
 * Authentic Korean folded strategy slip (비책지) — reusable for both fresh unsealing and Archive viewing.
 */
@Composable
fun UnfoldedSlipStage(
    record: OpenedRecord,
    isPersonal: Boolean,
    onDrawAnother: (() -> Unit)?,
    onToggleBookmark: () -> Unit,
    onSaveMemo: (String) -> Unit,
    onShare: () -> Unit,
    onResealPersonal: (() -> Unit)?,
    onFinish: () -> Unit,
    onDeleteRecord: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val palette = LocalGeumnangPalette.current
    val haptic = LocalHapticFeedback.current
    val scrollState = rememberScrollState()

    var memoText by remember(record.id) { mutableStateOf(record.memo) }
    var actionDone by remember(record.id) { mutableStateOf(false) }

    val dateFormatter = remember { SimpleDateFormat("yyyy.MM.dd", Locale.KOREA) }
    val dateText = remember(record.openedAtMillis) { dateFormatter.format(Date(record.openedAtMillis)) }

    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            // The folded Hanji strategy slip with double hairline border (전통 첩지)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(palette.surface, RoundedCornerShape(2.dp))
                    .border(0.75.dp, palette.hairline, RoundedCornerShape(2.dp))
                    .padding(5.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(0.75.dp, palette.hairline.copy(alpha = 0.75f), RoundedCornerShape(1.dp))
                        .padding(horizontal = 22.dp, vertical = 24.dp),
                ) {
                    // Slip header: situation label + date + small seal stamp
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = record.situationLabel,
                                fontFamily = Pretendard,
                                fontWeight = FontWeight.Medium,
                                fontSize = 12.sp,
                                color = palette.inkSecondary,
                            )
                            Text(
                                text = dateText,
                                fontFamily = Pretendard,
                                fontWeight = FontWeight.Normal,
                                fontSize = 11.sp,
                                color = palette.inkTertiary,
                            )
                        }

                        SealStamp(
                            char = if (isPersonal) "私" else "錦",
                            size = 24.dp,
                            filled = false,
                            color = palette.seal,
                        )
                    }

                    Spacer(modifier = Modifier.height(22.dp))

                    // Core aphorism / tactic in Gowun Batang
                    Text(
                        text = record.headline,
                        style = MaterialTheme.typography.headlineMedium,
                        color = palette.inkPrimary,
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Calm grounded perspective
                    Text(
                        text = record.perspective,
                        style = MaterialTheme.typography.bodyLarge,
                        color = palette.inkSecondary,
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Source attribution (right-aligned, editorial book style)
                    Text(
                        text = "— ${record.source}",
                        fontFamily = GowunBatang,
                        fontWeight = FontWeight.Normal,
                        fontSize = 13.sp,
                        color = palette.inkTertiary,
                        textAlign = TextAlign.End,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    // Concrete 1-minute action step (지금 바로 할 한 수)
                    if (record.actionStep.isNotBlank()) {
                        Spacer(modifier = Modifier.height(22.dp))
                        HorizontalDivider(thickness = 0.75.dp, color = palette.hairline)
                        Spacer(modifier = Modifier.height(18.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(4.dp))
                                .clickable {
                                    actionDone = !actionDone
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                }
                                .padding(vertical = 2.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.Top,
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 3.dp)
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .border(
                                        width = 1.dp,
                                        color = if (actionDone) palette.seal else palette.inkTertiary,
                                        shape = CircleShape,
                                    )
                                    .background(if (actionDone) palette.seal else palette.surface),
                                contentAlignment = Alignment.Center,
                            ) {
                                if (actionDone) {
                                    Icon(
                                        imageVector = GeumnangIcons.Check,
                                        contentDescription = "완료함",
                                        tint = palette.surface,
                                        modifier = Modifier.size(12.dp),
                                    )
                                }
                            }

                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = if (actionDone) "한 수를 두었습니다" else "지금 바로 할 한 수",
                                    fontFamily = Pretendard,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 12.sp,
                                    color = if (actionDone) palette.seal else palette.inkPrimary,
                                )
                                Text(
                                    text = record.actionStep,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (actionDone) palette.inkTertiary else palette.inkPrimary,
                                    textDecoration = if (actionDone) TextDecoration.LineThrough else TextDecoration.None,
                                )
                            }
                        }
                    }
                }
            }

            // Quiet inline reflection memo (stored directly into 서랍)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "이 순간의 짧은 메모",
                        fontFamily = Pretendard,
                        fontWeight = FontWeight.Medium,
                        fontSize = 12.sp,
                        color = palette.inkSecondary,
                    )
                    if (memoText != record.memo) {
                        Text(
                            text = "저장",
                            fontFamily = Pretendard,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 12.sp,
                            color = palette.seal,
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .clickable {
                                    onSaveMemo(memoText)
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                }
                                .padding(horizontal = 6.dp, vertical = 2.dp),
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(palette.surface, RoundedCornerShape(4.dp))
                        .border(0.75.dp, palette.hairline, RoundedCornerShape(4.dp))
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                ) {
                    if (memoText.isEmpty()) {
                        Text(
                            text = "지금 마음을 한 줄 남겨두면 서랍에 함께 보관됩니다.",
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.inkTertiary,
                        )
                    }
                    BasicTextField(
                        value = memoText,
                        onValueChange = {
                            memoText = it
                            onSaveMemo(it)
                        },
                        textStyle = TextStyle(
                            fontFamily = Pretendard,
                            fontWeight = FontWeight.Normal,
                            fontSize = 14.sp,
                            lineHeight = 22.sp,
                            color = palette.inkPrimary,
                        ),
                        cursorBrush = SolidColor(palette.seal),
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2,
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        // Bottom hairline editorial action bar
        HorizontalDivider(thickness = 0.75.dp, color = palette.hairline)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.ground)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                if (onDrawAnother != null) {
                    SlipActionItem(
                        icon = GeumnangIcons.Swap,
                        label = "다른 꾀",
                        tint = palette.inkSecondary,
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onDrawAnother()
                        },
                    )
                }

                SlipActionItem(
                    icon = if (record.isBookmarked) GeumnangIcons.BookmarkFilled else GeumnangIcons.BookmarkOutlined,
                    label = if (record.isBookmarked) "간직함" else "간직",
                    tint = if (record.isBookmarked) palette.seal else palette.inkSecondary,
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onToggleBookmark()
                    },
                )

                SlipActionItem(
                    icon = GeumnangIcons.Share,
                    label = "공유",
                    tint = palette.inkSecondary,
                    onClick = onShare,
                )

                if (onDeleteRecord != null) {
                    Text(
                        text = "삭제",
                        fontFamily = Pretendard,
                        fontWeight = FontWeight.Medium,
                        fontSize = 13.sp,
                        color = palette.inkTertiary,
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .clickable(onClick = onDeleteRecord)
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                    )
                }
            }

            if (isPersonal && onResealPersonal != null) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(palette.inkPrimary)
                        .clickable {
                            onSaveMemo(memoText)
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            onResealPersonal()
                        }
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                ) {
                    Text(
                        text = "다시 봉인하기",
                        fontFamily = Pretendard,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                        color = palette.ground,
                    )
                }
            } else {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(palette.inkPrimary)
                        .clickable {
                            onSaveMemo(memoText)
                            onFinish()
                        }
                        .padding(horizontal = 18.dp, vertical = 10.dp),
                ) {
                    Text(
                        text = "접어두기",
                        fontFamily = Pretendard,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                        color = palette.ground,
                    )
                }
            }
        }
    }
}

@Composable
private fun SlipActionItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    tint: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = tint,
            modifier = Modifier.size(17.dp),
        )
        Text(
            text = label,
            fontFamily = Pretendard,
            fontWeight = FontWeight.Medium,
            fontSize = 13.sp,
            color = tint,
        )
    }
}
