package com.geumnang.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.geumnang.app.data.PersonalPouch
import com.geumnang.app.data.SituationPouch
import com.geumnang.app.ui.components.GeumnangIcons
import com.geumnang.app.ui.components.SealStamp
import com.geumnang.app.ui.components.SilkPouchEnvelope
import com.geumnang.app.ui.theme.GowunBatang
import com.geumnang.app.ui.theme.LocalGeumnangPalette
import com.geumnang.app.ui.theme.Pretendard
import com.geumnang.app.update.ReleaseInfo

@Composable
fun HomeScreen(
    situationPouches: List<SituationPouch>,
    personalPouches: List<PersonalPouch>,
    availableUpdate: ReleaseInfo?,
    onOpenSituation: (SituationPouch) -> Unit,
    onOpenPersonal: (PersonalPouch) -> Unit,
    onCreatePersonal: () -> Unit,
    onOpenUpdate: () -> Unit,
    onToggleTheme: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalGeumnangPalette.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(palette.ground),
        contentPadding = PaddingValues(
            start = 20.dp,
            end = 20.dp,
            top = 12.dp,
            bottom = 36.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // Quiet editorial header
        item(key = "header") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp, bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = "금낭",
                        fontFamily = GowunBatang,
                        fontWeight = FontWeight.Bold,
                        fontSize = 23.sp,
                        letterSpacing = (-0.3).sp,
                        color = palette.inkPrimary,
                    )
                    SealStamp(
                        char = "錦",
                        size = 20.dp,
                        filled = true,
                        color = palette.seal,
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .clickable(onClick = onOpenUpdate),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = GeumnangIcons.Update,
                            contentDescription = "업데이트 확인",
                            tint = palette.inkSecondary,
                            modifier = Modifier.size(18.dp),
                        )
                        if (availableUpdate != null) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(top = 6.dp, end = 6.dp)
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(palette.seal),
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .clickable { onToggleTheme(palette.isDark) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = if (palette.isDark) GeumnangIcons.Sun else GeumnangIcons.Moon,
                            contentDescription = if (palette.isDark) "낮 종이로 전환" else "밤 화면으로 전환",
                            tint = palette.inkSecondary,
                            modifier = Modifier.size(19.dp),
                        )
                    }

                    Spacer(modifier = Modifier.width(2.dp))

                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .border(
                                width = 0.75.dp,
                                color = palette.hairline,
                                shape = RoundedCornerShape(4.dp),
                            )
                            .background(palette.surface)
                            .clickable(onClick = onCreatePersonal)
                            .padding(horizontal = 11.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = GeumnangIcons.Plus,
                            contentDescription = null,
                            tint = palette.inkPrimary,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = "꾀 묶기",
                            fontFamily = Pretendard,
                            fontWeight = FontWeight.Medium,
                            fontSize = 13.sp,
                            color = palette.inkPrimary,
                        )
                    }
                }
            }
        }

        // Quiet hairline notice when a newer GitHub release is available
        if (availableUpdate != null) {
            item(key = "update_banner") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(4.dp))
                        .border(0.75.dp, palette.hairline, RoundedCornerShape(4.dp))
                        .background(palette.surface)
                        .clickable(onClick = onOpenUpdate)
                        .padding(horizontal = 14.dp, vertical = 11.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(palette.seal),
                        )
                        Text(
                            text = "새 버전 ${availableUpdate.tagName}을 설치할 수 있습니다",
                            fontFamily = Pretendard,
                            fontWeight = FontWeight.Medium,
                            fontSize = 13.sp,
                            color = palette.inkPrimary,
                        )
                    }
                    Text(
                        text = "업데이트",
                        fontFamily = Pretendard,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp,
                        color = palette.seal,
                    )
                }
            }
        }

        // Direct editorial prompt — no English kicker, no streak metrics
        item(key = "lead") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp, bottom = 10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = "지금, 어떤 순간인가요?",
                    style = MaterialTheme.typography.displaySmall,
                    color = palette.inkPrimary,
                )
                Text(
                    text = "마음이 흔들릴 때 주머니를 골라 매듭을 풀어보세요.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.inkSecondary,
                )
            }
        }

        // Five curated situational silk pouches
        items(
            items = situationPouches,
            key = { "curated_${it.id}" },
        ) { pouch ->
            SilkPouchEnvelope(
                title = pouch.label,
                subtitle = pouch.hint,
                sealChar = pouch.sealChar,
                dye = pouch.dye,
                onClick = { onOpenSituation(pouch) },
            )
        }

        // Hairline divider separating curated pouches & user's own pre-sealed pouches
        item(key = "personal_divider") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp, bottom = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                HorizontalDivider(thickness = 0.75.dp, color = palette.hairline)
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "내가 미리 묶어둔 주머니",
                        style = MaterialTheme.typography.headlineSmall,
                        color = palette.inkPrimary,
                    )
                    Text(
                        text = "평온한 날 미래의 나에게 적어 봉인해 둔 꾀입니다.",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.inkSecondary,
                    )
                }
            }
        }

        if (personalPouches.isEmpty()) {
            item(key = "personal_empty") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(4.dp))
                        .border(0.75.dp, palette.hairline, RoundedCornerShape(4.dp))
                        .background(palette.surface)
                        .clickable(onClick = onCreatePersonal)
                        .padding(horizontal = 18.dp, vertical = 22.dp),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "아직 묶어둔 주머니가 없습니다.",
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.inkPrimary,
                        )
                        Text(
                            text = "제갈량이 조운에게 미리 비단 주머니를 건넸듯, 흔들릴 날의 나를 위해 한 줄을 남겨두세요.",
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.inkSecondary,
                        )
                    }
                }
            }
        } else {
            items(
                items = personalPouches,
                key = { "personal_${it.id}" },
            ) { personal ->
                SilkPouchEnvelope(
                    title = personal.triggerLabel,
                    subtitle = if (personal.isSealed) {
                        "내용이 봉인되어 있습니다 · 눌러서 매듭 풀기"
                    } else {
                        "열어본 횟수 ${personal.openedCount}회 · 다시 꺼내 보기"
                    },
                    sealChar = if (personal.isSealed) "封" else "私",
                    dye = personal.dye,
                    isSealedBadge = personal.isSealed,
                    onClick = { onOpenPersonal(personal) },
                )
            }
        }

        item(key = "add_personal_footer") {
            Spacer(modifier = Modifier.height(2.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(4.dp))
                    .border(0.75.dp, palette.hairline, RoundedCornerShape(4.dp))
                    .background(palette.surface)
                    .clickable(onClick = onCreatePersonal)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                Icon(
                    imageVector = GeumnangIcons.Plus,
                    contentDescription = null,
                    tint = palette.inkSecondary,
                    modifier = Modifier.size(15.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "미래의 나를 위해 새 꾀주머니 묶어두기",
                    fontFamily = Pretendard,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp,
                    color = palette.inkSecondary,
                )
            }
        }
    }
}
