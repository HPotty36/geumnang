package com.geumnang.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.geumnang.app.ui.theme.GowunBatang
import com.geumnang.app.ui.theme.LocalGeumnangPalette
import com.geumnang.app.ui.theme.Pretendard
import com.geumnang.app.ui.theme.SilkDye

/**
 * Crisp traditional Korean square ink stamp (낙관).
 * Reserved strictly for brand mark, seal state, and active bookmark cues.
 */
@Composable
fun SealStamp(
    char: String,
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
    filled: Boolean = false,
    color: Color = LocalGeumnangPalette.current.seal,
) {
    val palette = LocalGeumnangPalette.current
    val shape = RoundedCornerShape(2.dp)
    Box(
        modifier = modifier
            .size(size)
            .clip(shape)
            .then(
                if (filled) {
                    Modifier.background(color)
                } else {
                    Modifier.border(width = 1.dp, color = color, shape = shape)
                },
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = char,
            fontFamily = GowunBatang,
            fontWeight = FontWeight.Bold,
            fontSize = (size.value * 0.52f).sp,
            lineHeight = (size.value * 0.56f).sp,
            color = if (filled) Color(0xFFFAF9F5) else color,
            textAlign = TextAlign.Center,
        )
    }
}

/**
 * Tactile horizontal dyed-silk pouch envelope (비단 꾀주머니) with stitched drawstring edge
 * and pinned Hanji paper label band (봉인 띠).
 * Designed to avoid generic white rounded cards and reflect physical Korean book/cloth craft.
 */
@Composable
fun SilkPouchEnvelope(
    title: String,
    subtitle: String,
    sealChar: String,
    dye: SilkDye,
    modifier: Modifier = Modifier,
    isSealedBadge: Boolean = false,
    onClick: () -> Unit,
) {
    val palette = LocalGeumnangPalette.current
    val shape = RoundedCornerShape(6.dp)
    val sealRed = palette.seal
    val bandBackground = if (palette.isDark) Color(0xFF0A0A0A) else dye.bandPaper
    val bandTitleColor = if (palette.isDark) palette.inkPrimary else dye.bandInk
    val bandSubtitleColor = if (palette.isDark) palette.inkSecondary else dye.bandSubInk
    val bandBorderColor = if (palette.isDark) {
        dye.weaveSheen.copy(alpha = 0.45f)
    } else {
        dye.bandInk.copy(alpha = 0.14f)
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clip(shape)
            .clickable(onClick = onClick),
    ) {
        // Woven silk fabric background + drawstring stitch on left side
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Base dyed silk gradient (subtle natural fabric fold depth)
            drawRect(
                brush = Brush.horizontalGradient(
                    colors = listOf(dye.fabricDeep, dye.fabric, dye.fabricDeep),
                ),
            )
            // Delicate woven silk horizontal weft lines
            val stepPx = 3.dp.toPx()
            var y = stepPx
            while (y < size.height) {
                drawLine(
                    color = dye.weaveSheen.copy(alpha = 0.22f),
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 0.6.dp.toPx(),
                )
                y += stepPx
            }
            // Subtle vertical silk warp shimmer on right edge
            drawLine(
                color = dye.weaveSheen.copy(alpha = 0.35f),
                start = Offset(size.width - 10.dp.toPx(), 0f),
                end = Offset(size.width - 10.dp.toPx(), size.height),
                strokeWidth = 0.75.dp.toPx(),
            )
            // Left drawstring channel & stitched cord seam
            val seamX = 24.dp.toPx()
            drawLine(
                color = dye.cord.copy(alpha = 0.55f),
                start = Offset(seamX, 8.dp.toPx()),
                end = Offset(seamX, size.height - 8.dp.toPx()),
                strokeWidth = 1.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f),
            )
            // Small traditional cord knot loop (생쪽매듭) centered on left seam
            val cy = size.height / 2f
            drawCircle(
                color = dye.cord.copy(alpha = 0.85f),
                radius = 3.2.dp.toPx(),
                center = Offset(seamX - 9.dp.toPx(), cy),
                style = Stroke(width = 1.3.dp.toPx()),
            )
            drawLine(
                color = dye.cord.copy(alpha = 0.85f),
                start = Offset(seamX - 5.8.dp.toPx(), cy),
                end = Offset(seamX, cy),
                strokeWidth = 1.3.dp.toPx(),
                cap = StrokeCap.Round,
            )
        }

        // Content: Pinned Hanji paper seal band (봉인 띠) resting cleanly across the silk
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 34.dp, end = 12.dp, top = 11.dp, bottom = 11.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(2.dp))
                    .background(bandBackground)
                    .border(
                        width = 0.75.dp,
                        color = bandBorderColor,
                        shape = RoundedCornerShape(2.dp),
                    )
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        color = bandTitleColor,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = subtitle,
                        fontFamily = Pretendard,
                        fontWeight = FontWeight.Normal,
                        fontSize = 12.sp,
                        lineHeight = 16.sp,
                        color = bandSubtitleColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    SealStamp(
                        char = sealChar,
                        size = 24.dp,
                        filled = isSealedBadge,
                        color = sealRed,
                    )
                    if (isSealedBadge) {
                        Text(
                            text = "봉인",
                            fontFamily = Pretendard,
                            fontWeight = FontWeight.Medium,
                            fontSize = 10.sp,
                            color = sealRed,
                        )
                    }
                }
            }
        }
    }
}

/**
 * Full-scale hero silk pouch artwork for the Unseal Ritual screen.
 * Responds dynamically to [unsealProgress] (0f = tightly sealed, 1f = knot untied & slip emerging).
 */
@Composable
fun HeroSilkPouchCanvas(
    dye: SilkDye,
    label: String,
    sealChar: String,
    unsealProgress: Float,
    modifier: Modifier = Modifier,
) {
    val palette = LocalGeumnangPalette.current
    val progress = unsealProgress.coerceIn(0f, 1f)
    val sealRed = palette.seal
    val heroBandBackground = if (palette.isDark) Color(0xFF0A0A0A) else dye.bandPaper
    val heroBandInk = if (palette.isDark) palette.inkPrimary else dye.bandInk
    val heroBandBorder = if (palette.isDark) {
        dye.weaveSheen.copy(alpha = 0.55f)
    } else {
        dye.bandInk.copy(alpha = 0.16f)
    }
    val slipPaperColor = if (palette.isDark) Color(0xFF141414) else dye.bandPaper
    val slipBorderColor = if (palette.isDark) palette.inkTertiary.copy(alpha = 0.4f) else dye.bandInk.copy(alpha = 0.2f)

    Box(
        modifier = modifier
            .width(248.dp)
            .height(296.dp),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w / 2f

            // 1. Emerging folded Hanji strategy slip rising out of the mouth as knot loosens
            val slipRise = progress * 34.dp.toPx()
            val slipTop = h * 0.20f - slipRise
            val slipWidth = w * (0.42f + progress * 0.14f)
            val slipLeft = cx - slipWidth / 2f
            if (progress > 0.04f) {
                drawRoundRect(
                    color = slipPaperColor,
                    topLeft = Offset(slipLeft, slipTop),
                    size = Size(slipWidth, h * 0.34f),
                    cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()),
                )
                drawRoundRect(
                    color = slipBorderColor,
                    topLeft = Offset(slipLeft, slipTop),
                    size = Size(slipWidth, h * 0.34f),
                    cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()),
                    style = Stroke(width = 0.8.dp.toPx()),
                )
                // Delicate folded slip crease lines
                drawLine(
                    color = slipBorderColor,
                    start = Offset(slipLeft + 10.dp.toPx(), slipTop + 14.dp.toPx()),
                    end = Offset(slipLeft + slipWidth - 10.dp.toPx(), slipTop + 14.dp.toPx()),
                    strokeWidth = 0.8.dp.toPx(),
                )
            }

            // 2. Top silk ruffle / gathered collar (opens wider as progress increases)
            val mouthSpread = progress * 14.dp.toPx()
            val collarPath = Path().apply {
                moveTo(cx - w * 0.18f - mouthSpread, h * 0.15f)
                quadraticTo(cx - w * 0.09f, h * 0.11f, cx, h * 0.145f)
                quadraticTo(cx + w * 0.09f, h * 0.11f, cx + w * 0.18f + mouthSpread, h * 0.15f)
                lineTo(cx + w * 0.13f + mouthSpread * 0.5f, h * 0.29f)
                lineTo(cx - w * 0.13f - mouthSpread * 0.5f, h * 0.29f)
                close()
            }
            drawPath(
                path = collarPath,
                brush = Brush.verticalGradient(
                    colors = listOf(dye.weaveSheen, dye.fabricDeep),
                    startY = h * 0.11f,
                    endY = h * 0.30f,
                ),
            )

            // 3. Main silk pouch body (continuous smooth Korean 복주머니/금낭 silhouette)
            val neckHalf = w * 0.14f + mouthSpread * 0.55f
            val bodyPath = Path().apply {
                moveTo(cx - neckHalf, h * 0.28f)
                cubicTo(
                    cx - w * 0.45f, h * 0.37f,
                    cx - w * 0.47f, h * 0.80f,
                    cx - w * 0.20f, h * 0.90f,
                )
                cubicTo(
                    cx - w * 0.08f, h * 0.945f,
                    cx + w * 0.08f, h * 0.945f,
                    cx + w * 0.20f, h * 0.90f,
                )
                cubicTo(
                    cx + w * 0.47f, h * 0.80f,
                    cx + w * 0.45f, h * 0.37f,
                    cx + neckHalf, h * 0.28f,
                )
                close()
            }
            drawPath(
                path = bodyPath,
                brush = Brush.horizontalGradient(
                    colors = listOf(dye.fabricDeep, dye.fabric, dye.weaveSheen.copy(alpha = 0.85f), dye.fabricDeep),
                ),
            )

            // Soft interior drapery folds (subtle vertical silk creases)
            val foldStroke = Stroke(width = 1.dp.toPx(), cap = StrokeCap.Round)
            val leftFold = Path().apply {
                moveTo(cx - neckHalf * 0.55f, h * 0.31f)
                quadraticTo(cx - w * 0.23f, h * 0.58f, cx - w * 0.17f, h * 0.85f)
            }
            val rightFold = Path().apply {
                moveTo(cx + neckHalf * 0.55f, h * 0.31f)
                quadraticTo(cx + w * 0.23f, h * 0.58f, cx + w * 0.17f, h * 0.85f)
            }
            drawPath(leftFold, color = dye.fabricDeep.copy(alpha = 0.55f), style = foldStroke)
            drawPath(rightFold, color = dye.fabricDeep.copy(alpha = 0.55f), style = foldStroke)

            // Outer silk outline hairline for crispness on both light & dark grounds
            drawPath(
                path = bodyPath,
                color = dye.weaveSheen.copy(alpha = 0.5f),
                style = Stroke(width = 1.dp.toPx()),
            )

            // 4. Drawstring cord wrapped around the neck + animated knot & twin cords
            val cordY = h * 0.29f
            val cordSpread = progress * 34.dp.toPx()
            val cordDrop = progress * 14.dp.toPx()

            // Horizontal neck wrap
            drawLine(
                color = dye.cord,
                start = Offset(cx - neckHalf - 3.dp.toPx(), cordY),
                end = Offset(cx + neckHalf + 3.dp.toPx(), cordY),
                strokeWidth = 3.dp.toPx(),
                cap = StrokeCap.Round,
            )

            // Left & right knot loops pulling outward as user unties
            val loopOffset = 10.dp.toPx() + cordSpread * 0.45f
            val loopScale = (1f - progress * 0.55f).coerceAtLeast(0.35f)
            drawOval(
                color = dye.cord,
                topLeft = Offset(cx - loopOffset - 11.dp.toPx() * loopScale, cordY - 6.dp.toPx() * loopScale),
                size = Size(13.dp.toPx() * loopScale, 11.dp.toPx() * loopScale),
                style = Stroke(width = 2.2.dp.toPx()),
            )
            drawOval(
                color = dye.cord,
                topLeft = Offset(cx + loopOffset - 2.dp.toPx() * loopScale, cordY - 6.dp.toPx() * loopScale),
                size = Size(13.dp.toPx() * loopScale, 11.dp.toPx() * loopScale),
                style = Stroke(width = 2.2.dp.toPx()),
            )

            // Twin hanging silk cords (매듭 술)
            val leftTail = Path().apply {
                moveTo(cx - 3.dp.toPx() - cordSpread * 0.35f, cordY + 1.dp.toPx())
                quadraticTo(
                    cx - 18.dp.toPx() - cordSpread * 0.8f,
                    cordY + 26.dp.toPx() + cordDrop * 0.4f,
                    cx - 28.dp.toPx() - cordSpread,
                    cordY + 46.dp.toPx() + cordDrop,
                )
            }
            val rightTail = Path().apply {
                moveTo(cx + 3.dp.toPx() + cordSpread * 0.35f, cordY + 1.dp.toPx())
                quadraticTo(
                    cx + 18.dp.toPx() + cordSpread * 0.8f,
                    cordY + 26.dp.toPx() + cordDrop * 0.4f,
                    cx + 28.dp.toPx() + cordSpread,
                    cordY + 46.dp.toPx() + cordDrop,
                )
            }
            drawPath(
                leftTail,
                color = dye.cord,
                style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round),
            )
            drawPath(
                rightTail,
                color = dye.cord,
                style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round),
            )

            // Central knot bead
            drawCircle(
                color = dye.cord,
                radius = (4.2f - progress * 1.4f).dp.toPx(),
                center = Offset(cx, cordY),
            )
        }

        // Pinned seal band resting cleanly on the lower-center of the pouch
        Column(
            modifier = Modifier
                .padding(top = 68.dp)
                .width(172.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(heroBandBackground.copy(alpha = (1f - progress * 0.45f).coerceAtLeast(0.55f)))
                .border(
                    width = 0.75.dp,
                    color = heroBandBorder,
                    shape = RoundedCornerShape(2.dp),
                )
                .padding(horizontal = 12.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            SealStamp(
                char = sealChar,
                size = 24.dp,
                filled = true,
                color = sealRed,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    textAlign = TextAlign.Center,
                ),
                color = heroBandInk,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
