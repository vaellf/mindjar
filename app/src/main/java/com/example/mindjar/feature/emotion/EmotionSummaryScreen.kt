package com.example.mindjar.feature.emotion

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val PageBackground = Color(0xFFF9F9FB)
private val Ink = Color(0xFF293631)
private val MutedInk = Color(0xFF78827E)
private val JarGreen = Color(0xFF80A18C)
private val CalmTeal = Color(0xFFA8D9D9)
private val Coral = Color(0xFFEF6C55)
private val SunYellow = Color(0xFFF4C936)
private val Violet = Color(0xFF9C4DE0)

/** Daily emotion summary screen based on page 2 of the MindJar design. */
@Composable
fun EmotionSummaryScreen(
    modifier: Modifier = Modifier,
    onShare: () -> Unit = {},
    onClose: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PageBackground)
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Tổng kết ngày 06/10",
                color = Ink,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            RoundAction(label = "Chia sẻ", symbol = "↗", onClick = onShare)
            Spacer(Modifier.width(10.dp))
            RoundAction(label = "Đóng", symbol = "×", onClick = onClose)
        }

        Spacer(Modifier.height(4.dp))
        JarSummaryCard()
        Spacer(Modifier.height(12.dp))
        MoodInsightCard()
        Spacer(Modifier.height(12.dp))
        Text(
            text = "Lời khuyên cho bạn",
            color = Ink,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 4.dp, top = 8.dp, bottom = 12.dp)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            RecommendationCard(
                width = 240,
                accent = CalmTeal,
                title = "Bài tập thở 4-7-8",
                description = "3 phút · Giảm căng thẳng nhanh",
                action = "Tập ngay"
            )
            RecommendationCard(
                width = 240,
                accent = Violet,
                title = "Nhạc sóng não Alpha",
                description = "Thư giãn · 10 phút",
                action = "Phát nhạc"
            )
        }
        }
    }
}
@Composable
private fun RoundAction(label: String, symbol: String, onClick: () -> Unit) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(40.dp)
            .shadow(5.dp, CircleShape)
            .background(Color.White, CircleShape)
    ) {
        Text(text = symbol, color = Ink, fontSize = 19.sp, lineHeight = 20.sp)
    }
}

@Composable
private fun JarSummaryCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            JarIllustration(modifier = Modifier.size(width = 117.dp, height = 148.dp))
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(CircleShape)
            ) {
                Box(Modifier.weight(0.5f).fillMaxSize().background(CalmTeal))
                Box(Modifier.weight(0.3f).fillMaxSize().background(Coral))
                Box(Modifier.weight(0.2f).fillMaxSize().background(SunYellow))
            }
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LegendItem(CalmTeal, "Bình yên 50%")
                LegendItem(Coral, "Căng thẳng 30%")
                LegendItem(SunYellow, "Vui vẻ 20%")
            }
        }
    }
}

@Composable
private fun JarIllustration(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val canvasWidth = size.width
            val canvasHeight = size.height
            val jarLeft = canvasWidth * .15f
            val jarRight = canvasWidth * .85f
            val neckLeft = canvasWidth * .23f
            val neckRight = canvasWidth * .77f
            val bodyTop = canvasHeight * .18f
            val jarShortening = 10.dp.toPx()
            val bodyBottom = canvasHeight * .94f - jarShortening
            val topCorner = 22.dp.toPx()
            val bottomCorner = 12.dp.toPx()

            // Soft contact shadow beneath the flat glass base.
            drawOval(
                color = Color(0x2452736A),
                topLeft = Offset(jarLeft - 8.dp.toPx(), bodyBottom - 2.dp.toPx()),
                size = Size(jarRight - jarLeft + 16.dp.toPx(), 13.dp.toPx())
            )

            // The body has its own rounded top edge; the separate neck rests on that edge.
            val jarPath = Path().apply {
                moveTo(jarLeft + topCorner, bodyTop)
                lineTo(jarRight - topCorner, bodyTop)
                quadraticTo(jarRight, bodyTop, jarRight, bodyTop + topCorner)
                lineTo(jarRight, bodyBottom - bottomCorner)
                quadraticTo(jarRight, bodyBottom, jarRight - bottomCorner, bodyBottom)
                lineTo(jarLeft + bottomCorner, bodyBottom)
                quadraticTo(jarLeft, bodyBottom, jarLeft, bodyBottom - bottomCorner)
                lineTo(jarLeft, bodyTop + topCorner)
                quadraticTo(jarLeft, bodyTop, jarLeft + topCorner, bodyTop)
                close()
            }
            drawPath(
                path = jarPath,
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFF7FBF9), Color(0xFFDCEAE6)),
                    startY = canvasHeight * .16f,
                    endY = bodyBottom
                )
            )
            drawPath(path = jarPath, color = Color(0xFFD2E1DC), style = Stroke(width = 1.5.dp.toPx()))

            // Short neck rim and glass reflections.
            drawLine(
                color = Color.White.copy(alpha = .88f),
                start = Offset(neckLeft + 2.dp.toPx(), bodyTop + 1.dp.toPx()),
                end = Offset(neckRight - 2.dp.toPx(), bodyTop + 1.dp.toPx()),
                strokeWidth = 1.5.dp.toPx()
            )
            drawLine(
                color = Color.White.copy(alpha = .82f),
                start = Offset(jarLeft + 9.dp.toPx(), canvasHeight * .42f),
                end = Offset(jarLeft + 9.dp.toPx(), canvasHeight * .76f),
                strokeWidth = 2.dp.toPx()
            )

            val marbles = listOf(
                Triple(.50f, .493f, Coral),
                Triple(.42f, .620f, SunYellow),
                Triple(.58f, .620f, CalmTeal),
                Triple(.34f, .747f, CalmTeal),
                Triple(.50f, .747f, Coral),
                Triple(.66f, .747f, CalmTeal),
                Triple(.26f, .874f, CalmTeal),
                Triple(.42f, .874f, Coral),
                Triple(.58f, .874f, CalmTeal),
                Triple(.74f, .874f, SunYellow)
            )
            val radius = 9.dp.toPx()
            marbles.forEach { (x, y, color) ->
                val center = Offset(canvasWidth * x, canvasHeight * y - jarShortening)
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(color.copy(alpha = .72f), color, color.copy(alpha = .94f)),
                        center = center - Offset(radius * .3f, radius * .35f),
                        radius = radius * 1.6f
                    ),
                    radius = radius,
                    center = center
                )
                drawCircle(Color.White.copy(alpha = .63f), radius = radius * .22f, center = center - Offset(radius * .35f, radius * .4f))
            }
        }
        // The neck is a separate glass piece, partly hidden by the overlapping lid.
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 12.dp)
                .width(68.dp)
                .height(19.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(
                    Brush.verticalGradient(listOf(Color(0xFFF5FAF8), Color(0xFFE4EFEB)))
                )
                .border(1.dp, Color(0xFFD2E1DC), RoundedCornerShape(4.dp))
        )
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 12.dp)
                .width(72.dp)
                .height(20.dp * (2f / 3f))
                .shadow(2.dp, RoundedCornerShape(8.dp))
                .clip(RoundedCornerShape(8.dp))
                .background(JarGreen)
        )
    }
}

@Composable
private fun LegendItem(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Box(Modifier.size(6.dp).background(color, CircleShape))
        Text(text = label, color = MutedInk, fontSize = 8.sp, maxLines = 1)
    }
}

@Composable
private fun MoodInsightCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Chỉ số trạng thái tâm lý", color = MutedInk, fontSize = 12.sp)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Cân bằng", color = JarGreen, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Surface(color = Color(0xFFFFE9E3), shape = CircleShape) {
                    Text("Căng thẳng nhẹ", color = Coral, fontSize = 12.sp, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
                }
            }
            Text(
                text = "Hôm nay phần lớn thời gian bạn cảm thấy bình yên, xen lẫn vài khoảnh khắc căng thẳng, có thể liên quan đến công việc và học tập. Hãy dành vài phút thư giãn để giữ nhịp cân bằng này nhé.",
                color = Ink,
                fontSize = 13.sp,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
private fun RecommendationCard(
    width: Int,
    accent: Color,
    title: String,
    description: String,
    action: String
) {
    Card(
        modifier = Modifier.width(width.dp).height(146.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(accent.copy(alpha = .3f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Box(Modifier.size(14.dp).background(accent, CircleShape))
            }
            Text(title, color = Ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(description, color = MutedInk, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.weight(1f))
            Surface(color = JarGreen, shape = CircleShape) {
                Text(action, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
            }
        }
    }
}
