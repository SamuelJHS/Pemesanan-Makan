package com.example.pemesananmakan

import android.app.DatePickerDialog
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pemesananmakan.ui.theme.StatusBaruBg
import com.example.pemesananmakan.ui.theme.StatusBaruContent
import com.example.pemesananmakan.ui.theme.StatusBatalBg
import com.example.pemesananmakan.ui.theme.StatusBatalContent
import com.example.pemesananmakan.ui.theme.StatusDiprosesBg
import com.example.pemesananmakan.ui.theme.StatusDiprosesContent
import com.example.pemesananmakan.ui.theme.StatusSelesaiBg
import com.example.pemesananmakan.ui.theme.StatusSelesaiContent
import java.time.LocalDate

// ============================================================================
// CUSTOM CULINARY VECTOR ICONS (Tanpa perlu dependency berat material-icons-extended)
// ============================================================================

private val IconRestaurantMenu: ImageVector by lazy {
    ImageVector.Builder(
        name = "RestaurantMenu",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).apply {
        path(fill = SolidColor(Color.Black)) {
            // Fork & Knife classic silhouette
            moveTo(11f, 9f)
            horizontalLineTo(9f)
            verticalLineTo(2f)
            horizontalLineTo(7f)
            verticalLineToRelative(7f)
            horizontalLineTo(5f)
            verticalLineTo(2f)
            horizontalLineTo(3f)
            verticalLineToRelative(7f)
            curveToRelative(0f, 2.12f, 1.66f, 3.84f, 3.75f, 3.97f)
            verticalLineTo(22f)
            horizontalLineToRelative(2.5f)
            verticalLineToRelative(-9.03f)
            curveTo(11.34f, 12.84f, 13f, 11.12f, 13f, 9f)
            verticalLineTo(2f)
            horizontalLineToRelative(-2f)
            verticalLineToRelative(7f)
            close()
            moveTo(16f, 6f)
            verticalLineToRelative(8f)
            horizontalLineToRelative(2.5f)
            verticalLineToRelative(8f)
            horizontalLineTo(21f)
            verticalLineTo(2f)
            curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 4f)
            close()
        }
    }.build()
}

private val IconReceiptHistory: ImageVector by lazy {
    ImageVector.Builder(
        name = "ReceiptHistory",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(19.5f, 3.5f)
            lineTo(18f, 2f)
            lineToRelative(-1.5f, 1.5f)
            lineTo(15f, 2f)
            lineToRelative(-1.5f, 1.5f)
            lineTo(12f, 2f)
            lineToRelative(-1.5f, 1.5f)
            lineTo(9f, 2f)
            lineTo(7.5f, 3.5f)
            lineTo(6f, 2f)
            verticalLineToRelative(14f)
            horizontalLineTo(3f)
            verticalLineToRelative(3f)
            curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
            horizontalLineToRelative(12f)
            curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
            verticalLineTo(2f)
            lineToRelative(-1.5f, 1.5f)
            close()
            moveTo(19f, 19f)
            curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
            reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
            verticalLineToRelative(-3f)
            horizontalLineTo(8f)
            verticalLineTo(5f)
            horizontalLineToRelative(11f)
            verticalLineToRelative(14f)
            close()
            moveTo(9f, 7f)
            horizontalLineToRelative(6f)
            verticalLineToRelative(2f)
            horizontalLineTo(9f)
            verticalLineTo(7f)
            close()
            moveTo(16f, 7f)
            horizontalLineToRelative(2f)
            verticalLineToRelative(2f)
            horizontalLineToRelative(-2f)
            verticalLineTo(7f)
            close()
            moveTo(9f, 10f)
            horizontalLineToRelative(6f)
            verticalLineToRelative(2f)
            horizontalLineTo(9f)
            verticalLineToRelative(-2f)
            close()
            moveTo(16f, 10f)
            horizontalLineToRelative(2f)
            verticalLineToRelative(2f)
            horizontalLineToRelative(-2f)
            verticalLineToRelative(-2f)
            close()
        }
    }.build()
}

private val IconAnalyticsChart: ImageVector by lazy {
    ImageVector.Builder(
        name = "AnalyticsChart",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(19f, 3f)
            horizontalLineTo(5f)
            curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
            verticalLineToRelative(14f)
            curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
            horizontalLineToRelative(14f)
            curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
            verticalLineTo(5f)
            curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
            close()
            moveTo(9f, 17f)
            horizontalLineTo(7f)
            verticalLineToRelative(-7f)
            horizontalLineToRelative(2f)
            verticalLineToRelative(7f)
            close()
            moveTo(13f, 17f)
            horizontalLineToRelative(-2f)
            verticalLineTo(7f)
            horizontalLineToRelative(2f)
            verticalLineToRelative(10f)
            close()
            moveTo(17f, 17f)
            horizontalLineToRelative(-2f)
            verticalLineToRelative(-4f)
            horizontalLineToRelative(2f)
            verticalLineToRelative(4f)
            close()
        }
    }.build()
}

private val IconTableSeat: ImageVector by lazy {
    ImageVector.Builder(
        name = "TableSeat",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(22f, 7.5f)
            curveTo(22f, 5.57f, 17.52f, 4f, 12f, 4f)
            reflectiveCurveTo(2f, 5.57f, 2f, 7.5f)
            curveToRelative(0f, 1.81f, 3.95f, 3.31f, 9f, 3.48f)
            verticalLineTo(15f)
            horizontalLineTo(9.35f)
            curveToRelative(-0.82f, 0f, -1.55f, 0.5f, -1.86f, 1.26f)
            lineTo(6f, 20f)
            horizontalLineToRelative(2f)
            lineToRelative(1.2f, -3f)
            horizontalLineToRelative(5.6f)
            lineToRelative(1.2f, 3f)
            horizontalLineToRelative(2f)
            lineToRelative(-1.5f, -3.74f)
            curveToRelative(-0.3f, -0.76f, -1.04f, -1.26f, -1.85f, -1.26f)
            horizontalLineTo(13f)
            verticalLineToRelative(-4.02f)
            curveToRelative(5.05f, -0.17f, 9f, -1.67f, 9f, -3.48f)
            close()
        }
    }.build()
}

private val IconMinus: ImageVector by lazy {
    ImageVector.Builder(
        name = "Minus",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).apply {
        path(
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 2.4f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round
        ) {
            moveTo(5f, 12f)
            horizontalLineTo(19f)
        }
    }.build()
}

private val IconAdd: ImageVector by lazy {
    ImageVector.Builder("Add", 24.dp, 24.dp, 24f, 24f).apply {
        path(
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 2.4f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round
        ) {
            moveTo(12f, 5f)
            verticalLineTo(19f)
            moveTo(5f, 12f)
            horizontalLineTo(19f)
        }
    }.build()
}

private val IconArrowBack: ImageVector by lazy {
    ImageVector.Builder("ArrowBack", 24.dp, 24.dp, 24f, 24f).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(20f, 11f)
            horizontalLineTo(7.83f)
            lineToRelative(5.59f, -5.59f)
            lineTo(12f, 4f)
            lineToRelative(-8f, 8f)
            lineToRelative(8f, 8f)
            lineToRelative(1.41f, -1.41f)
            lineTo(7.83f, 13f)
            horizontalLineTo(20f)
            verticalLineToRelative(-2f)
            close()
        }
    }.build()
}

private val IconCheck: ImageVector by lazy {
    ImageVector.Builder("Check", 24.dp, 24.dp, 24f, 24f).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(9f, 16.17f)
            lineTo(4.83f, 12f)
            lineToRelative(-1.42f, 1.41f)
            lineTo(9f, 19f)
            lineTo(21f, 7f)
            lineToRelative(-1.41f, -1.41f)
            close()
        }
    }.build()
}

private val IconCheckCircle: ImageVector by lazy {
    ImageVector.Builder("CheckCircle", 24.dp, 24.dp, 24f, 24f).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(12f, 2f)
            curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
            reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
            reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
            reflectiveCurveTo(17.52f, 2f, 12f, 2f)
            close()
            moveTo(10f, 17f)
            lineToRelative(-5f, -5f)
            lineToRelative(1.41f, -1.41f)
            lineTo(10f, 14.17f)
            lineToRelative(7.59f, -7.59f)
            lineTo(19f, 8f)
            lineToRelative(-9f, 9f)
            close()
        }
    }.build()
}

private val IconClear: ImageVector by lazy {
    ImageVector.Builder("Clear", 24.dp, 24.dp, 24f, 24f).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(19f, 6.41f)
            lineTo(17.59f, 5f)
            lineTo(12f, 10.59f)
            lineTo(6.41f, 5f)
            lineTo(5f, 6.41f)
            lineTo(10.59f, 12f)
            lineTo(5f, 17.59f)
            lineTo(6.41f, 19f)
            lineTo(12f, 13.41f)
            lineTo(17.59f, 19f)
            lineTo(19f, 17.59f)
            lineTo(13.41f, 12f)
            close()
        }
    }.build()
}

private val IconDateRange: ImageVector by lazy {
    ImageVector.Builder("DateRange", 24.dp, 24.dp, 24f, 24f).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(9f, 11f)
            horizontalLineTo(7f)
            verticalLineToRelative(2f)
            horizontalLineToRelative(2f)
            verticalLineToRelative(-2f)
            close()
            moveTo(13f, 11f)
            horizontalLineToRelative(-2f)
            verticalLineToRelative(2f)
            horizontalLineToRelative(2f)
            verticalLineToRelative(-2f)
            close()
            moveTo(17f, 11f)
            horizontalLineToRelative(-2f)
            verticalLineToRelative(2f)
            horizontalLineToRelative(2f)
            verticalLineToRelative(-2f)
            close()
            moveTo(19f, 4f)
            horizontalLineToRelative(-1f)
            verticalLineTo(2f)
            horizontalLineToRelative(-2f)
            verticalLineToRelative(2f)
            horizontalLineTo(8f)
            verticalLineTo(2f)
            horizontalLineTo(6f)
            verticalLineToRelative(2f)
            horizontalLineTo(5f)
            curveToRelative(-1.11f, 0f, -1.99f, 0.9f, -1.99f, 2f)
            lineTo(3f, 20f)
            curveToRelative(0f, 1.1f, 0.89f, 2f, 2f, 2f)
            horizontalLineToRelative(14f)
            curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
            verticalLineTo(6f)
            curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
            close()
            moveTo(19f, 20f)
            horizontalLineTo(5f)
            verticalLineTo(9f)
            horizontalLineToRelative(14f)
            verticalLineToRelative(11f)
            close()
        }
    }.build()
}

private val IconInfo: ImageVector by lazy {
    ImageVector.Builder("Info", 24.dp, 24.dp, 24f, 24f).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(12f, 2f)
            curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
            reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
            reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
            reflectiveCurveTo(17.52f, 2f, 12f, 2f)
            close()
            moveTo(13f, 17f)
            horizontalLineToRelative(-2f)
            verticalLineToRelative(-6f)
            horizontalLineToRelative(2f)
            verticalLineToRelative(6f)
            close()
            moveTo(13f, 9f)
            horizontalLineToRelative(-2f)
            verticalLineTo(7f)
            horizontalLineToRelative(2f)
            verticalLineToRelative(2f)
            close()
        }
    }.build()
}

private val IconRefresh: ImageVector by lazy {
    ImageVector.Builder("Refresh", 24.dp, 24.dp, 24f, 24f).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(17.65f, 6.35f)
            curveTo(16.2f, 4.9f, 14.21f, 4f, 12f, 4f)
            curveToRelative(-4.42f, 0f, -7.99f, 3.58f, -7.99f, 8f)
            reflectiveCurveToRelative(3.57f, 8f, 7.99f, 8f)
            curveToRelative(3.73f, 0f, 6.84f, -2.55f, 7.73f, -6f)
            horizontalLineToRelative(-2.08f)
            curveToRelative(-0.82f, 2.33f, -3.04f, 4f, -5.65f, 4f)
            curveToRelative(-3.31f, 0f, -6f, -2.69f, -6f, -6f)
            reflectiveCurveToRelative(2.69f, -6f, 6f, -6f)
            curveToRelative(1.66f, 0f, 3.14f, 0.69f, 4.22f, 1.78f)
            lineTo(13f, 11f)
            horizontalLineToRelative(7f)
            verticalLineTo(4f)
            lineToRelative(-2.35f, 2.35f)
            close()
        }
    }.build()
}

private val IconSearch: ImageVector by lazy {
    ImageVector.Builder("Search", 24.dp, 24.dp, 24f, 24f).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(15.5f, 14f)
            horizontalLineToRelative(-0.79f)
            lineToRelative(-0.28f, -0.27f)
            curveTo(15.41f, 12.59f, 16f, 11.11f, 16f, 9.5f)
            curveTo(16f, 5.91f, 13.09f, 3f, 9.5f, 3f)
            reflectiveCurveTo(3f, 5.91f, 3f, 9.5f)
            reflectiveCurveTo(5.91f, 16f, 9.5f, 16f)
            curveToRelative(1.61f, 0f, 3.09f, -0.59f, 4.23f, -1.57f)
            lineToRelative(0.27f, 0.28f)
            verticalLineToRelative(0.79f)
            lineToRelative(5f, 4.99f)
            lineTo(20.49f, 19f)
            lineToRelative(-4.99f, -5f)
            close()
            moveTo(9.5f, 14f)
            curveTo(7.01f, 14f, 5f, 11.99f, 5f, 9.5f)
            reflectiveCurveTo(7.01f, 5f, 9.5f, 5f)
            reflectiveCurveTo(14f, 7.01f, 14f, 9.5f)
            reflectiveCurveTo(11.99f, 14f, 9.5f, 14f)
            close()
        }
    }.build()
}

private val IconShoppingCart: ImageVector by lazy {
    ImageVector.Builder("ShoppingCart", 24.dp, 24.dp, 24f, 24f).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(7f, 18f)
            curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
            reflectiveCurveTo(5.9f, 22f, 7f, 22f)
            reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
            reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
            close()
            moveTo(1f, 2f)
            verticalLineToRelative(2f)
            horizontalLineToRelative(2f)
            lineToRelative(3.6f, 7.59f)
            lineToRelative(-1.35f, 2.45f)
            curveToRelative(-0.16f, 0.28f, -0.25f, 0.61f, -0.25f, 0.96f)
            curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
            horizontalLineToRelative(12f)
            verticalLineToRelative(-2f)
            horizontalLineTo(7.42f)
            curveToRelative(-0.14f, 0f, -0.25f, -0.11f, -0.25f, -0.25f)
            lineToRelative(0.03f, -0.12f)
            lineToRelative(0.9f, -1.63f)
            horizontalLineToRelative(7.45f)
            curveToRelative(0.75f, 0f, 1.41f, -0.41f, 1.75f, -1.03f)
            lineToRelative(3.58f, -6.49f)
            curveToRelative(0.08f, -0.14f, 0.12f, -0.31f, 0.12f, -0.48f)
            curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
            horizontalLineTo(5.21f)
            lineToRelative(-0.94f, -2f)
            horizontalLineTo(1f)
            close()
            moveTo(17f, 18f)
            curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
            reflectiveCurveToRelative(0.89f, 2f, 1.99f, 2f)
            reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
            reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
            close()
        }
    }.build()
}

private val IconWarning: ImageVector by lazy {
    ImageVector.Builder("Warning", 24.dp, 24.dp, 24f, 24f).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(1f, 21f)
            horizontalLineToRelative(22f)
            lineTo(12f, 2f)
            lineTo(1f, 21f)
            close()
            moveTo(13f, 18f)
            horizontalLineToRelative(-2f)
            verticalLineToRelative(-2f)
            horizontalLineToRelative(2f)
            verticalLineToRelative(2f)
            close()
            moveTo(13f, 14f)
            horizontalLineToRelative(-2f)
            verticalLineToRelative(-4f)
            horizontalLineToRelative(2f)
            verticalLineToRelative(4f)
            close()
        }
    }.build()
}

// ============================================================================
// HELPER UI FUNCTIONS (Avatar Kuliner & Badge Status)
// ============================================================================

private data class StatusVisual(
    val label: String,
    val bgColor: Color,
    val textColor: Color
)

private fun getStatusVisual(status: String): StatusVisual {
    return when (status.lowercase().trim()) {
        "baru" -> StatusVisual("Pesanan Baru", StatusBaruBg, StatusBaruContent)
        "diproses" -> StatusVisual("Sedang Dimasak", StatusDiprosesBg, StatusDiprosesContent)
        "selesai" -> StatusVisual("Selesai", StatusSelesaiBg, StatusSelesaiContent)
        "dibatalkan" -> StatusVisual("Dibatalkan", StatusBatalBg, StatusBatalContent)
        else -> StatusVisual(status.replaceFirstChar { it.uppercase() }, StatusBaruBg, StatusBaruContent)
    }
}

private fun getCulinaryIconEmoji(nama: String): String {
    val lower = nama.lowercase()
    return when {
        lower.contains("kopi") || lower.contains("latte") || lower.contains("americano") -> "☕"
        lower.contains("teh") || lower.contains("es ") || lower.contains("jus") || lower.contains("jeruk") || lower.contains("minum") -> "🥤"
        lower.contains("mie") || lower.contains("bakmi") || lower.contains("ramen") || lower.contains("kwetiau") -> "🍜"
        lower.contains("bakso") || lower.contains("soto") || lower.contains("sop") || lower.contains("sup") || lower.contains("rawon") -> "🍲"
        lower.contains("ayam") || lower.contains("bebek") -> "🍗"
        lower.contains("sate") || lower.contains("kambing") || lower.contains("sapi") || lower.contains("rendang") || lower.contains("steak") -> "🥩"
        lower.contains("ikan") || lower.contains("udang") || lower.contains("cumi") || lower.contains("seafood") || lower.contains("lele") -> "🍤"
        lower.contains("nasi") || lower.contains("tumpeng") -> "🍛"
        lower.contains("burger") || lower.contains("roti") || lower.contains("sandwich") -> "🍔"
        lower.contains("kentang") || lower.contains("gorengan") || lower.contains("tempe") || lower.contains("tahu") || lower.contains("pisang") -> "🍟"
        lower.contains("kue") || lower.contains("puding") || lower.contains("ice cream") || lower.contains("dessert") -> "🍰"
        lower.contains("salad") || lower.contains("sayur") || lower.contains("gado") || lower.contains("capcay") -> "🥗"
        else -> "🍽️"
    }
}

@Composable
private fun StatusBadge(status: String, modifier: Modifier = Modifier) {
    val visual = getStatusVisual(status)
    Surface(
        color = visual.bgColor,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, visual.textColor.copy(alpha = 0.25f)),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(visual.textColor)
            )
            Text(
                text = visual.label,
                color = visual.textColor,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun CulinaryDishAvatar(namaMakanan: String, modifier: Modifier = Modifier) {
    val emoji = remember(namaMakanan) { getCulinaryIconEmoji(namaMakanan) }
    Box(
        modifier = modifier
            .size(54.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.secondaryContainer
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(text = emoji, fontSize = 26.sp)
    }
}

@Composable
private fun DashedReceiptDivider(modifier: Modifier = Modifier) {
    val dividerColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(2.dp)
    ) {
        drawLine(
            color = dividerColor,
            start = Offset(0f, size.height / 2f),
            end = Offset(size.width, size.height / 2f),
            strokeWidth = 2.5f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f), 0f)
        )
    }
}

// ============================================================================
// ROOT APP SHELL & NAVIGATION
// ============================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RestoranAppRoot(vm: OrderViewModel) {
    var tab by remember { mutableIntStateOf(0) }
    val judulTab = listOf("Katalog Menu", "Buat Pesanan", "Riwayat Pesanan", "Statistik Harian")
    val subJudulTab = listOf(
        "Daftar sajian hangat siap dipesan",
        "Pilih meja & porsi hidangan pelanggan",
        "Pantau antrean dapur & status meja",
        "Rekapitulasi performa & omzet harian"
    )
    val labelNav = listOf("Menu", "Pesan", "Riwayat", "Statistik")
    val iconNav = listOf(
        IconRestaurantMenu,
        IconShoppingCart,
        IconReceiptHistory,
        IconAnalyticsChart
    )

    val totalItemKeranjang = vm.keranjang.values.sum()

    if (vm.detailPesanan != null || vm.loadingDetail || vm.errorDetail != null) {
        DetailScreen(vm = vm)
        return
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 3.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 18.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(
                                            MaterialTheme.colorScheme.primary,
                                            MaterialTheme.colorScheme.secondary
                                        )
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = IconRestaurantMenu,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Column {
                            Text(
                                text = judulTab[tab],
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = subJudulTab[tab],
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    // Shortcut pill keranjang jika sedang di tab lain & ada isi keranjang
                    if (totalItemKeranjang > 0 && tab != 1) {
                        Surface(
                            onClick = { tab = 1 },
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = IconShoppingCart,
                                    contentDescription = "Keranjang",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "$totalItemKeranjang porsi",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 6.dp
            ) {
                labelNav.forEachIndexed { idx, label ->
                    val isSelected = tab == idx
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { tab = idx },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        label = {
                            Text(
                                text = label,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        icon = {
                            if (idx == 1 && totalItemKeranjang > 0) {
                                BadgedBox(
                                    badge = {
                                        Badge(
                                            containerColor = MaterialTheme.colorScheme.primary,
                                            contentColor = MaterialTheme.colorScheme.onPrimary
                                        ) {
                                            Text("$totalItemKeranjang")
                                        }
                                    }
                                ) {
                                    Icon(imageVector = iconNav[idx], contentDescription = label)
                                }
                            } else {
                                Icon(imageVector = iconNav[idx], contentDescription = label)
                            }
                        }
                    )
                }
            }
        }
    ) { pad ->
        Box(
            Modifier
                .padding(pad)
                .fillMaxSize()
        ) {
            when (tab) {
                0 -> MenuTabScreen(vm = vm, onGoToOrder = { tab = 1 })
                1 -> PesanTabScreen(vm = vm)
                2 -> RiwayatTabScreen(vm = vm)
                3 -> StatistikTabScreen(vm = vm)
            }
        }
    }
}

// ============================================================================
// TAB 1: KATALOG MENU MAKANAN
// ============================================================================

@Composable
private fun MenuTabScreen(vm: OrderViewModel, onGoToOrder: () -> Unit) {
    var searchQuery by remember { mutableStateOf("") }

    val filteredMenu = remember(vm.daftarMenu, searchQuery) {
        if (searchQuery.isBlank()) vm.daftarMenu
        else vm.daftarMenu.filter {
            it.namaMakanan.contains(searchQuery, ignoreCase = true) ||
                it.kodeMakanan.contains(searchQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(14.dp))

        // Appetizing Culinary Hero Banner
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.secondary
                            )
                        )
                    )
                    .padding(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Surface(
                            color = Color.White.copy(alpha = 0.22f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "SAJIAN TERSEDIA HARI INI",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "${vm.daftarMenu.size} Pilihan Hidangan Lezat",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = "Ketuk tombol + untuk langsung menambah ke pesanan",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }

                    FilledTonalIconButton(
                        onClick = { vm.muatMenu() },
                        enabled = !vm.loadingMenu,
                        colors = IconButtonDefaults.filledTonalIconButtonColors(
                            containerColor = Color.White.copy(alpha = 0.22f),
                            contentColor = Color.White
                        )
                    ) {
                        Icon(
                            imageVector = IconRefresh,
                            contentDescription = "Muat Ulang Menu"
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Cari nama makanan atau kode menu...") },
            leadingIcon = {
                Icon(
                    imageVector = IconSearch,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(imageVector = IconClear, contentDescription = "Hapus pencarian")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        // Error Banner
        vm.errorMenu?.let { err ->
            ErrorBannerCard(
                message = err,
                actionLabel = "Coba Lagi",
                onAction = { vm.muatMenu() }
            )
            Spacer(Modifier.height(10.dp))
        }

        if (vm.loadingMenu && vm.daftarMenu.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "Menyiapkan daftar menu...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            return
        }

        if (filteredMenu.isEmpty()) {
            EmptyStateBox(
                emoji = "🍲",
                title = if (searchQuery.isBlank()) "Belum Ada Menu Aktif" else "Menu Tidak Ditemukan",
                subtitle = if (searchQuery.isBlank()) {
                    "Tarik atau tekan tombol muat ulang di kanan atas untuk menyegarkan katalog."
                } else {
                    "Tidak ada hidangan yang cocok dengan kata kunci \"$searchQuery\"."
                }
            )
            return
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 18.dp)
        ) {
            items(filteredMenu, key = { it.kodeMakanan }) { menu ->
                val porsiDiKeranjang = vm.keranjang[menu.kodeMakanan] ?: 0
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
                    border = if (porsiDiKeranjang > 0) {
                        BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.6f))
                    } else {
                        BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                    }
                ) {
                    Row(
                        modifier = Modifier
                            .padding(14.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        CulinaryDishAvatar(namaMakanan = menu.namaMakanan)

                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = menu.kodeMakanan,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                )
                            }
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = menu.namaMakanan,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = formatIdr(menu.hargaRupiah),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        // Quick Add to Order Action (Tetap pakai fungsi resmi vm.ubahPorsi!)
                        if (porsiDiKeranjang == 0) {
                            FilledTonalButton(
                                onClick = { vm.ubahPorsi(menu.kodeMakanan, 1) },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.filledTonalButtonColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.primary
                                ),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                            ) {
                                Icon(
                                    imageVector = IconAdd,
                                    contentDescription = "Tambah",
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text("Pesan", fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Column(horizontalAlignment = Alignment.End) {
                                QuantityStepper(
                                    porsi = porsiDiKeranjang,
                                    enabledMinus = !vm.mengirimPesanan,
                                    enabledPlus = porsiDiKeranjang < 999 && !vm.mengirimPesanan,
                                    onMinus = { vm.ubahPorsi(menu.kodeMakanan, -1) },
                                    onPlus = { vm.ubahPorsi(menu.kodeMakanan, 1) }
                                )
                                TextButton(
                                    onClick = onGoToOrder,
                                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp),
                                    modifier = Modifier.height(26.dp)
                                ) {
                                    Text(
                                        "Lanjut meja →",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ============================================================================
// TAB 2: BUAT PESANAN BARU (POS / CHECKOUT)
// ============================================================================

@Composable
private fun PesanTabScreen(vm: OrderViewModel) {
    var searchMenu by remember { mutableStateOf("") }
    var hanyaYangDipilih by remember { mutableStateOf(false) }

    val estimasi = vm.keranjang.entries.sumOf { (kode, porsi) ->
        (vm.daftarMenu.find { it.kodeMakanan == kode }?.hargaRupiah ?: 0L) * porsi
    }
    val totalJenis = vm.keranjang.count { it.value > 0 }
    val totalPorsi = vm.keranjang.values.sum()

    val daftarTampil = remember(vm.daftarMenu, vm.keranjang, searchMenu, hanyaYangDipilih) {
        vm.daftarMenu.filter { menu ->
            val cocokCari = searchMenu.isBlank() ||
                menu.namaMakanan.contains(searchMenu, ignoreCase = true) ||
                menu.kodeMakanan.contains(searchMenu, ignoreCase = true)
            val cocokFilter = !hanyaYangDipilih || (vm.keranjang[menu.kodeMakanan] ?: 0) > 0
            cocokCari && cocokFilter
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // Bagian Atas: Input Nomor Meja + Notifikasi + Filter
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(12.dp))

            // Kartu Nomor Meja Pelanggan
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = IconTableSeat,
                            contentDescription = "Meja",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    OutlinedTextField(
                        value = vm.nomorMeja,
                        onValueChange = { vm.nomorMeja = it.filter { c -> c.isDigit() } },
                        label = { Text("Nomor Meja Pelanggan (1 - 999)") },
                        placeholder = { Text("Contoh: 12") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        trailingIcon = {
                            if (vm.nomorMeja.isNotEmpty()) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.padding(end = 8.dp)
                                ) {
                                    Text(
                                        text = "Meja #${vm.nomorMeja}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Banner Pesanan Sukses
            AnimatedVisibility(
                visible = vm.pesananSukses != null,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                vm.pesananSukses?.let { sukses ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = StatusSelesaiBg),
                        border = BorderStroke(1.dp, StatusSelesaiContent.copy(alpha = 0.35f)),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(14.dp)
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = IconCheckCircle,
                                contentDescription = null,
                                tint = StatusSelesaiContent,
                                modifier = Modifier.size(28.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Pesanan #${sukses.id} Berhasil Diterima Dapur!",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = StatusSelesaiContent
                                )
                                Text(
                                    text = "Total: ${formatIdr(sukses.total())} • Status: ${sukses.status.uppercase()}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = StatusSelesaiContent.copy(alpha = 0.9f)
                                )
                            }
                        }
                    }
                }
            }

            // Banner Error & Idempotency Retry
            vm.errorPesanan?.let { err ->
                Spacer(Modifier.height(10.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = StatusBatalBg),
                    border = BorderStroke(1.dp, StatusBatalContent.copy(alpha = 0.35f)),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(14.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = IconWarning,
                                contentDescription = null,
                                tint = StatusBatalContent,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = err,
                                style = MaterialTheme.typography.bodyMedium,
                                color = StatusBatalContent,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        if (vm.bisaRetry) {
                            Spacer(Modifier.height(10.dp))
                            Button(
                                onClick = { vm.retryPesanan() },
                                enabled = !vm.mengirimPesanan,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = StatusBatalContent,
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = IconRefresh,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text("Kirim Ulang Aman (Idempotency-Key Sama)")
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            // Baris Pencarian & Filter Keranjang
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = searchMenu,
                    onValueChange = { searchMenu = it },
                    placeholder = { Text("Cari hidangan...") },
                    leadingIcon = {
                        Icon(
                            imageVector = IconSearch,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    trailingIcon = {
                        if (searchMenu.isNotEmpty()) {
                            IconButton(onClick = { searchMenu = "" }) {
                                Icon(
                                    imageVector = IconClear,
                                    contentDescription = "Bersihkan",
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                    ),
                    modifier = Modifier.weight(1f)
                )

                FilterChip(
                    selected = hanyaYangDipilih,
                    onClick = { hanyaYangDipilih = !hanyaYangDipilih },
                    label = { Text("Dipilih ($totalJenis)") },
                    leadingIcon = if (hanyaYangDipilih) {
                        {
                            Icon(
                                imageVector = IconCheck,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    } else null,
                    shape = RoundedCornerShape(12.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.primary,
                        selectedLeadingIconColor = MaterialTheme.colorScheme.primary
                    )
                )
            }

            Spacer(Modifier.height(8.dp))
        }

        // Daftar Menu untuk Dipesan
        if (daftarTampil.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                EmptyStateBox(
                    emoji = if (hanyaYangDipilih) "🛒" else "🍽️",
                    title = if (hanyaYangDipilih) "Belum Ada Hidangan Dipilih" else "Hidangan Tidak Ditemukan",
                    subtitle = if (hanyaYangDipilih) {
                        "Matikan filter 'Dipilih' untuk mulai memilih porsi makanan."
                    } else {
                        "Coba kata kunci lain atau muat ulang menu di tab Menu."
                    }
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 12.dp)
            ) {
                items(daftarTampil, key = { it.kodeMakanan }) { menu ->
                    val porsi = vm.keranjang[menu.kodeMakanan] ?: 0
                    val isSelected = porsi > 0

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.28f)
                            } else {
                                MaterialTheme.colorScheme.surface
                            }
                        ),
                        border = BorderStroke(
                            width = if (isSelected) 1.5.dp else 1.dp,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                            }
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                CulinaryDishAvatar(
                                    namaMakanan = menu.namaMakanan,
                                    modifier = Modifier.size(48.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = menu.namaMakanan,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "${menu.kodeMakanan} • ${formatIdr(menu.hargaRupiah)}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    if (isSelected) {
                                        Text(
                                            text = "Subtotal: ${formatIdr(menu.hargaRupiah * porsi)}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            Spacer(Modifier.width(8.dp))

                            QuantityStepper(
                                porsi = porsi,
                                enabledMinus = porsi > 0 && !vm.mengirimPesanan,
                                enabledPlus = porsi < 999 && !vm.mengirimPesanan,
                                onMinus = { vm.ubahPorsi(menu.kodeMakanan, -1) },
                                onPlus = { vm.ubahPorsi(menu.kodeMakanan, 1) }
                            )
                        }
                    }
                }
            }
        }

        // Bottom Sticky Checkout Summary Bar
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 12.dp,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = if (totalPorsi > 0) {
                                "Estimasi Total ($totalJenis menu • $totalPorsi porsi)"
                            } else {
                                "Keranjang masih kosong"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = formatIdr(estimasi),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    if (vm.nomorMeja.isNotBlank()) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = "Meja ${vm.nomorMeja}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))

                Button(
                    onClick = { vm.kirimPesanan() },
                    enabled = !vm.mengirimPesanan && vm.keranjang.isNotEmpty(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    if (vm.mengirimPesanan) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.5.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Spacer(Modifier.width(10.dp))
                        Text("Mengirim Pesanan ke Dapur...", fontWeight = FontWeight.Bold)
                    } else {
                        Icon(
                            imageVector = IconShoppingCart,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = if (totalPorsi > 0) "Kirim Pesanan Sekarang" else "Pilih Hidangan Terlebih Dahulu",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

// ============================================================================
// TAB 3: RIWAYAT & ANTREAN PESANAN
// ============================================================================

@Composable
private fun RiwayatTabScreen(vm: OrderViewModel) {
    var selectedFilter by remember { mutableStateOf("semua") }
    val filterOptions = listOf(
        "semua" to "Semua",
        "baru" to "Baru",
        "diproses" to "Dimasak",
        "selesai" to "Selesai",
        "dibatalkan" to "Batal"
    )

    val filteredRiwayat = remember(vm.daftarRiwayat, selectedFilter) {
        if (selectedFilter == "semua") vm.daftarRiwayat
        else vm.daftarRiwayat.filter { it.status.equals(selectedFilter, ignoreCase = true) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(14.dp))

        // Header Bar Riwayat
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Daftar Transaksi (${vm.daftarRiwayat.size})",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Ketuk kartu pesanan untuk rincian & ubah status",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            FilledTonalIconButton(
                onClick = { vm.muatRiwayatAwal() },
                enabled = !vm.loadingRiwayat,
                colors = IconButtonDefaults.filledTonalIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.primary
                )
            ) {
                if (vm.loadingRiwayat) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.primary
                    )
                } else {
                    Icon(
                        imageVector = IconRefresh,
                        contentDescription = "Muat Ulang Riwayat"
                    )
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        // Filter Chips Status (UI-only filtering dari daftarRiwayat)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            filterOptions.forEach { (key, label) ->
                val count = if (key == "semua") {
                    vm.daftarRiwayat.size
                } else {
                    vm.daftarRiwayat.count { it.status.equals(key, ignoreCase = true) }
                }
                val active = selectedFilter == key
                FilterChip(
                    selected = active,
                    onClick = { selectedFilter = key },
                    label = {
                        Text(
                            text = "$label ($count)",
                            fontWeight = if (active) FontWeight.Bold else FontWeight.Medium
                        )
                    },
                    shape = RoundedCornerShape(50),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        }

        Spacer(Modifier.height(10.dp))

        vm.errorRiwayat?.let { err ->
            ErrorBannerCard(
                message = err,
                actionLabel = "Muat Ulang",
                onAction = { vm.muatRiwayatAwal() }
            )
            Spacer(Modifier.height(10.dp))
        }

        if (vm.loadingRiwayat && vm.daftarRiwayat.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
            return
        }

        if (filteredRiwayat.isEmpty()) {
            EmptyStateBox(
                emoji = "🧾",
                title = "Belum Ada Pesanan",
                subtitle = if (selectedFilter == "semua") {
                    "Pesanan yang baru dibuat akan langsung tercatat di sini."
                } else {
                    "Tidak ada pesanan dengan status \"$selectedFilter\" pada daftar yang dimuat."
                }
            )
            return
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 18.dp)
        ) {
            items(filteredRiwayat, key = { it.id }) { p ->
                val visual = getStatusVisual(p.status)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { vm.bukaDetail(p.id) },
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.22f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min)
                    ) {
                        // Accent Strip sesuai warna status
                        Box(
                            modifier = Modifier
                                .width(6.dp)
                                .fillMaxHeight()
                                .background(visual.textColor)
                        )

                        Column(
                            modifier = Modifier
                                .padding(14.dp)
                                .fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "Order #${p.id}",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Surface(
                                        color = MaterialTheme.colorScheme.secondaryContainer,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = "Meja ${p.nomorMeja ?: "-"}",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                }

                                StatusBadge(status = p.status)
                            }

                            Spacer(Modifier.height(10.dp))
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.18f))
                            Spacer(Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = p.dibuatPada ?: "Waktu tidak tercatat",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            if (vm.sebelumBerikutnya != null) {
                item {
                    OutlinedButton(
                        onClick = { vm.muatRiwayatBerikutnya() },
                        enabled = !vm.loadingMoreRiwayat,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .height(48.dp)
                    ) {
                        if (vm.loadingMoreRiwayat) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("Memuat riwayat lama...")
                        } else {
                            Text("Muat Lebih Banyak Pesanan", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

// ============================================================================
// LAYAR DETAIL PESANAN (ALA STRUK BISTRO / POS MODERN)
// ============================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DetailScreen(vm: OrderViewModel) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                ),
                title = {
                    Column {
                        Text(
                            text = vm.detailPesanan?.let { "Rincian Pesanan #${it.id}" } ?: "Detail Pesanan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Struk transaksi & kontrol status dapur",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { vm.tutupDetail() }) {
                        Icon(
                            imageVector = IconArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                }
            )
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .padding(pad)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            if (vm.loadingDetail) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
                return@Column
            }

            vm.errorDetail?.let { err ->
                ErrorBannerCard(
                    message = err,
                    actionLabel = "Tutup",
                    onAction = { vm.tutupDetail() }
                )
                Spacer(Modifier.height(12.dp))
            }

            val p = vm.detailPesanan ?: return@Column

            // Kartu Struk Restoran Modern
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(18.dp)
                ) {
                    // Header Struk
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Text(
                                text = "PESANAN #${p.id}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(Modifier.height(4.dp))
                            p.dibuatPada?.let {
                                Text(
                                    text = "Waktu: $it",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        StatusBadge(status = p.status)
                    }

                    Spacer(Modifier.height(12.dp))

                    // Info Meja & Jumlah Item
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(horizontal = 14.dp, vertical = 10.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = IconTableSeat,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = "Nomor Meja: ${p.nomorMeja ?: "-"}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            val totalPorsi = p.items.orEmpty().sumOf { it.jumlahPorsi }
                            Text(
                                text = "${p.items.orEmpty().size} menu ($totalPorsi porsi)",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(Modifier.height(14.dp))
                    DashedReceiptDivider()
                    Spacer(Modifier.height(12.dp))

                    Text(
                        text = "DAFTAR HIDANGAN",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))

                    // Daftar Item di dalam Struk
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(p.items.orEmpty()) { item ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    modifier = Modifier.weight(1f),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    CulinaryDishAvatar(
                                        namaMakanan = item.namaMakanan,
                                        modifier = Modifier.size(42.dp)
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = item.namaMakanan,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "${item.kodeMakanan} • ${item.jumlahPorsi} x ${formatIdr(item.hargaSatuanRupiah)}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Text(
                                    text = formatIdr(item.subtotal()),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(12.dp))
                    DashedReceiptDivider()
                    Spacer(Modifier.height(14.dp))

                    // Grand Total Struk
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "TOTAL TAGIHAN",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = formatIdr(p.total()),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Tombol Kontrol Perubahan Status (Sama persis alur bisnis backend: baru -> diproses/dibatalkan, diproses -> selesai)
            when (p.status) {
                "baru" -> {
                    Spacer(Modifier.height(14.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedButton(
                            onClick = { vm.ubahStatus(p.id, "dibatalkan") },
                            enabled = !vm.updatingStatus,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.5.dp, StatusBatalContent),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = StatusBatalContent),
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp)
                        ) {
                            Text("Batalkan", fontWeight = FontWeight.Bold)
                        }
                        Button(
                            onClick = { vm.ubahStatus(p.id, "diproses") },
                            enabled = !vm.updatingStatus,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier
                                .weight(1.35f)
                                .height(52.dp)
                        ) {
                            if (vm.updatingStatus) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = Color.White
                                )
                                Spacer(Modifier.width(8.dp))
                            }
                            Text("Proses Masak", fontWeight = FontWeight.Bold)
                        }
                    }
                }
                "diproses" -> {
                    Spacer(Modifier.height(14.dp))
                    Button(
                        onClick = { vm.ubahStatus(p.id, "selesai") },
                        enabled = !vm.updatingStatus,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.tertiary,
                            contentColor = MaterialTheme.colorScheme.onTertiary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        if (vm.updatingStatus) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = Color.White
                            )
                            Spacer(Modifier.width(8.dp))
                        } else {
                            Icon(
                                imageVector = IconCheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                        }
                        Text("Tandai Selesai & Disajikan", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

// ============================================================================
// TAB 4: STATISTIK & OMZET HARIAN
// ============================================================================

@Composable
private fun StatistikTabScreen(vm: OrderViewModel) {
    val ctx = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(vertical = 14.dp)
    ) {
        // Kartu Pilih Tanggal
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        text = "Periode Rekapitulasi (WIB)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Pilih tanggal untuk menghitung total pesanan & omzet bersih",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = vm.tanggalStatistik,
                            onValueChange = { vm.tanggalStatistik = it },
                            label = { Text("Tanggal (YYYY-MM-DD)") },
                            leadingIcon = {
                                Icon(
                                    imageVector = IconDateRange,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        )

                        FilledTonalButton(
                            onClick = {
                                val initDate = runCatching { LocalDate.parse(vm.tanggalStatistik) }
                                    .getOrDefault(LocalDate.now())
                                DatePickerDialog(
                                    ctx,
                                    { _, y, m, d ->
                                        vm.tanggalStatistik = String.format("%04d-%02d-%02d", y, m + 1, d)
                                    },
                                    initDate.year,
                                    initDate.monthValue - 1,
                                    initDate.dayOfMonth
                                ).show()
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.height(54.dp)
                        ) {
                            Text("Kalender", fontWeight = FontWeight.SemiBold)
                        }
                    }

                    Spacer(Modifier.height(12.dp))

                    Button(
                        onClick = { vm.hitungStatistik() },
                        enabled = !vm.loadingStatistik,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        if (vm.loadingStatistik) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("Menghitung Rekapitulasi...", fontWeight = FontWeight.Bold)
                        } else {
                            Icon(
                                imageVector = IconAnalyticsChart,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("Tampilkan Statistik Harian", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Pesan Error
        vm.errorStatistik?.let { err ->
            item {
                ErrorBannerCard(
                    message = err,
                    actionLabel = "Coba Lagi",
                    onAction = { vm.hitungStatistik() }
                )
            }
        }

        // Hasil Statistik Dashboard
        val s = vm.statistik
        if (s == null && !vm.loadingStatistik) {
            item {
                EmptyStateBox(
                    emoji = "📊",
                    title = "Siap Menampilkan Laporan",
                    subtitle = "Tekan tombol 'Tampilkan Statistik Harian' di atas untuk memuat performa penjualan tanggal ${vm.tanggalStatistik}."
                )
            }
        }

        s?.let { stat ->
            // Kartu Utama Pendapatan (Hero Revenue Card)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(
                                        MaterialTheme.colorScheme.primary,
                                        MaterialTheme.colorScheme.secondary
                                    )
                                )
                            )
                            .padding(20.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "PENDAPATAN SELESAI",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White.copy(alpha = 0.88f)
                                )
                                Surface(
                                    color = Color.White.copy(alpha = 0.22f),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = stat.tanggal,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = formatIdr(stat.pendapatanSelesai),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "Total ${stat.totalPesanan} pesanan masuk pada tanggal ini",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }

            // Grid 2x2 Breakdown Status
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatMetricCard(
                            title = "Pesanan Baru",
                            count = stat.baru,
                            total = stat.totalPesanan,
                            bgColor = StatusBaruBg,
                            accentColor = StatusBaruContent,
                            modifier = Modifier.weight(1f)
                        )
                        StatMetricCard(
                            title = "Sedang Dimasak",
                            count = stat.diproses,
                            total = stat.totalPesanan,
                            bgColor = StatusDiprosesBg,
                            accentColor = StatusDiprosesContent,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatMetricCard(
                            title = "Selesai Disajikan",
                            count = stat.selesai,
                            total = stat.totalPesanan,
                            bgColor = StatusSelesaiBg,
                            accentColor = StatusSelesaiContent,
                            modifier = Modifier.weight(1f)
                        )
                        StatMetricCard(
                            title = "Dibatalkan",
                            count = stat.dibatalkan,
                            total = stat.totalPesanan,
                            bgColor = StatusBatalBg,
                            accentColor = StatusBatalContent,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

// ============================================================================
// KOMPONEN REUSABLE UI
// ============================================================================

@Composable
private fun QuantityStepper(
    porsi: Int,
    enabledMinus: Boolean,
    enabledPlus: Boolean,
    onMinus: () -> Unit,
    onPlus: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Surface(
            onClick = onMinus,
            enabled = enabledMinus,
            shape = CircleShape,
            color = if (enabledMinus) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
            border = BorderStroke(
                1.dp,
                if (enabledMinus) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
            ),
            modifier = Modifier.size(34.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = IconMinus,
                    contentDescription = "Kurangi porsi",
                    tint = if (enabledMinus) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        Text(
            text = "$porsi",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center,
            color = if (porsi > 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.widthIn(min = 28.dp)
        )

        Surface(
            onClick = onPlus,
            enabled = enabledPlus,
            shape = CircleShape,
            color = if (enabledPlus) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primary.copy(alpha = 0.35f),
            modifier = Modifier.size(34.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = IconAdd,
                    contentDescription = "Tambah porsi",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun StatMetricCard(
    title: String,
    count: Int,
    total: Int,
    bgColor: Color,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    val ratio = if (total > 0) (count.toFloat() / total.toFloat()).coerceIn(0f, 1f) else 0f
    val pct = if (total > 0) ((count * 100f) / total).toInt() else 0

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.25f))
    ) {
        Column(Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = bgColor,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "$pct%",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = accentColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = "$count",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = accentColor
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Medium
            )
            Spacer(Modifier.height(10.dp))
            LinearProgressIndicator(
                progress = { ratio },
                color = accentColor,
                trackColor = bgColor,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(50))
            )
        }
    }
}

@Composable
private fun ErrorBannerCard(
    message: String,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = StatusBatalBg),
        border = BorderStroke(1.dp, StatusBatalContent.copy(alpha = 0.35f)),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = IconInfo,
                contentDescription = null,
                tint = StatusBatalContent
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodySmall,
                color = StatusBatalContent,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f)
            )
            if (actionLabel != null && onAction != null) {
                TextButton(onClick = onAction) {
                    Text(actionLabel, color = StatusBatalContent, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun EmptyStateBox(
    emoji: String,
    title: String,
    subtitle: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 36.dp, horizontal = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f))
                    .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = emoji, fontSize = 34.sp)
            }
            Spacer(Modifier.height(14.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}
