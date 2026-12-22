package com.geumnang.app.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Consistent 1.6dp single-weight vector icon set crafted for Geumnang.
 * Zero emoji, zero mismatched stock glyph weights.
 */
object GeumnangIcons {

    val Pouch: ImageVector by lazy {
        ImageVector.Builder(
            name = "Pouch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            // Ruffled collar
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9f, 4.5f)
                lineTo(15f, 4.5f)
                lineTo(14f, 8f)
                lineTo(10f, 8f)
                close()
            }
            // Pouch body
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(10f, 8f)
                curveTo(6.2f, 9.5f, 5f, 13f, 5.5f, 16.5f)
                curveTo(6f, 19.2f, 8.5f, 20.5f, 12f, 20.5f)
                curveTo(15.5f, 20.5f, 18f, 19.2f, 18.5f, 16.5f)
                curveTo(19f, 13f, 17.8f, 9.5f, 14f, 8f)
            }
            // Drawstring tie
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round,
            ) {
                moveTo(8.5f, 8.2f)
                lineTo(15.5f, 8.2f)
            }
            // Center seal square
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.4f,
                strokeLineJoin = StrokeJoin.Miter,
            ) {
                moveTo(10.5f, 12.5f)
                lineTo(13.5f, 12.5f)
                lineTo(13.5f, 15.5f)
                lineTo(10.5f, 15.5f)
                close()
            }
        }.build()
    }

    val Drawer: ImageVector by lazy {
        ImageVector.Builder(
            name = "Drawer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(4.5f, 5.5f)
                lineTo(19.5f, 5.5f)
                lineTo(19.5f, 18.5f)
                lineTo(4.5f, 18.5f)
                close()
                moveTo(4.5f, 12f)
                lineTo(19.5f, 12f)
                moveTo(10f, 8.8f)
                lineTo(14f, 8.8f)
                moveTo(10f, 15.3f)
                lineTo(14f, 15.3f)
            }
        }.build()
    }

    val Plus: ImageVector by lazy {
        ImageVector.Builder(
            name = "Plus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round,
            ) {
                moveTo(12f, 5.5f)
                lineTo(12f, 18.5f)
                moveTo(5.5f, 12f)
                lineTo(18.5f, 12f)
            }
        }.build()
    }

    val Back: ImageVector by lazy {
        ImageVector.Builder(
            name = "Back",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(15f, 5.5f)
                lineTo(8.5f, 12f)
                lineTo(15f, 18.5f)
            }
        }.build()
    }

    val Moon: ImageVector by lazy {
        ImageVector.Builder(
            name = "Moon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(19.2f, 14.6f)
                arcTo(7.4f, 7.4f, 0f, isMoreThanHalf = true, isPositiveArc = true, 9.4f, 4.8f)
                arcTo(5.8f, 5.8f, 0f, isMoreThanHalf = false, isPositiveArc = false, 19.2f, 14.6f)
                close()
            }
        }.build()
    }

    val Sun: ImageVector by lazy {
        ImageVector.Builder(
            name = "Sun",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round,
            ) {
                moveTo(12f, 8.2f)
                arcTo(3.8f, 3.8f, 0f, isMoreThanHalf = true, isPositiveArc = false, 12f, 15.8f)
                arcTo(3.8f, 3.8f, 0f, isMoreThanHalf = true, isPositiveArc = false, 12f, 8.2f)
                moveTo(12f, 3.5f)
                lineTo(12f, 5.3f)
                moveTo(12f, 18.7f)
                lineTo(12f, 20.5f)
                moveTo(3.5f, 12f)
                lineTo(5.3f, 12f)
                moveTo(18.7f, 12f)
                lineTo(20.5f, 12f)
                moveTo(6f, 6f)
                lineTo(7.3f, 7.3f)
                moveTo(16.7f, 16.7f)
                lineTo(18f, 18f)
                moveTo(18f, 6f)
                lineTo(16.7f, 7.3f)
                moveTo(7.3f, 16.7f)
                lineTo(6f, 18f)
            }
        }.build()
    }

    val BookmarkOutlined: ImageVector by lazy {
        ImageVector.Builder(
            name = "BookmarkOutlined",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(7f, 4.5f)
                lineTo(17f, 4.5f)
                lineTo(17f, 19.5f)
                lineTo(12f, 16f)
                lineTo(7f, 19.5f)
                close()
            }
        }.build()
    }

    val BookmarkFilled: ImageVector by lazy {
        ImageVector.Builder(
            name = "BookmarkFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.NonZero,
            ) {
                moveTo(7f, 4.5f)
                lineTo(17f, 4.5f)
                lineTo(17f, 19.5f)
                lineTo(12f, 16f)
                lineTo(7f, 19.5f)
                close()
            }
        }.build()
    }

    val Share: ImageVector by lazy {
        ImageVector.Builder(
            name = "Share",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 4.5f)
                lineTo(12f, 14.5f)
                moveTo(8.5f, 8f)
                lineTo(12f, 4.5f)
                lineTo(15.5f, 8f)
                moveTo(6f, 13.5f)
                lineTo(6f, 18.5f)
                lineTo(18f, 18.5f)
                lineTo(18f, 13.5f)
            }
        }.build()
    }

    val Swap: ImageVector by lazy {
        ImageVector.Builder(
            name = "Swap",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(5.5f, 9f)
                lineTo(18.5f, 9f)
                moveTo(15f, 5.8f)
                lineTo(18.5f, 9f)
                lineTo(15f, 12.2f)
                moveTo(18.5f, 15.5f)
                lineTo(5.5f, 15.5f)
                moveTo(9f, 12.3f)
                lineTo(5.5f, 15.5f)
                lineTo(9f, 18.7f)
            }
        }.build()
    }

    val Check: ImageVector by lazy {
        ImageVector.Builder(
            name = "Check",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(5.5f, 12.5f)
                lineTo(10f, 17f)
                lineTo(18.5f, 7.5f)
            }
        }.build()
    }

    val Update: ImageVector by lazy {
        ImageVector.Builder(
            name = "Update",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 4.5f)
                lineTo(12f, 15f)
                moveTo(8.5f, 11.5f)
                lineTo(12f, 15f)
                lineTo(15.5f, 11.5f)
                moveTo(5.5f, 18.5f)
                lineTo(18.5f, 18.5f)
            }
        }.build()
    }
}
