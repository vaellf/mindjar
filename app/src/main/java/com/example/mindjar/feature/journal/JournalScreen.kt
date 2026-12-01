package com.example.mindjar.feature.journal

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mindjar.feature.profile.BottomBar
import androidx.compose.foundation.horizontalScroll

private val Bg = Color(0xFFF7F7F8)
private val Ink = Color(0xFF293631)
private val Muted = Color(0xFF78827E)
private val Green = Color(0xFF80A18C)
private data class Entry(val mood: String, val category: String, val time: String, val note: String, val color: Color)

@Composable
fun JournalScreen(onHome: () -> Unit = {}, onDoctor: () -> Unit = {}, onProfile: () -> Unit = {}) {
    var filter by remember { mutableStateOf("Tất cả") }
    val entries = listOf(
        Entry("Bình yên", "Học tập", "08:15", "Dậy sớm ôn lại phần hệ điều hành, uống ly cà phê và thấy đầu óc nhẹ nhàng hẳn.", Color(0xFFA8D9D9)),
        Entry("Căng thẳng", "Công việc", "10:40", "Nhóm báo nộp bài .NET sớm hơn dự kiến, mình thấy áp lực vì còn nhiều phần chưa xong.", Color(0xFFEF6C55)),
        Entry("Vui vẻ", "Gia đình", "12:05", "Mẹ gọi hỏi thăm và khoe món canh mới nấu, nghe giọng mẹ là thấy ấm lòng.", Color(0xFFF4C936)),
        Entry("Lo âu", "Tài chính", "15:30", "Tính lại tiền trọ và học phí tháng này, hơi lo vì chưa chắc đủ.", Color(0xFF9950D5)),
        Entry("Bình yên", "Học tập", "18:20", "Làm xong phần cơ sở dữ liệu, đi dạo một vòng quanh công viên cho thoáng đầu.", Color(0xFFA8D9D9))
    )
    val visible = if (filter == "Tất cả") entries else entries.filter { it.mood == filter }
    Column(Modifier.fillMaxSize().background(Bg).windowInsetsPadding(WindowInsets.statusBars)) {
        Column(Modifier.weight(1f)) {
            Row(Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 14.dp, bottom = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) { Text("Nhật ký hũ", color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold); Text("Hôm nay, 06/10 · 10 viên bi", color = Muted, fontSize = 12.sp) }
                Surface(shape = CircleShape, color = Color.White, shadowElevation = 2.dp) { Text("06/10", color = Green, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)) }
            }
            Row(Modifier.fillMaxWidth().padding(top = 10.dp, bottom = 12.dp).horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                listOf("Tất cả", "Bình yên", "Căng thẳng", "Vui vẻ", "Lo âu").forEach { mood ->
                    val active = filter == mood
                    Surface(shape = CircleShape, color = if (active) Green else Color.White, border = if (active) null else androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE5EAE7)), modifier = Modifier.clickable { filter = mood }) {
                        Text(mood, color = if (active) Color.White else Muted, fontSize = 12.sp, modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp))
                    }
                }
            }
            Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                visible.forEach { entry -> JournalEntry(entry) }
                if (visible.isEmpty()) Text("Chưa có nhật ký cho cảm xúc này.", color = Muted, modifier = Modifier.padding(16.dp))
                Spacer(Modifier.height(8.dp))
            }
        }
        BottomBar("Nhật ký hũ", onHome, {}, onDoctor)
    }
}

@Composable private fun JournalEntry(entry: Entry) {
    Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 13.dp), verticalAlignment = Alignment.Top) {
            Box(Modifier.padding(top = 1.dp).size(40.dp).clip(CircleShape).background(entry.color), contentAlignment = Alignment.TopStart) { Box(Modifier.padding(8.dp).size(11.dp).clip(CircleShape).background(Color.White.copy(alpha = .55f))) }
            Column(Modifier.weight(1f).padding(start = 12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(entry.mood, color = entry.color, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text(entry.category, color = Green, fontSize = 10.sp, modifier = Modifier.padding(start = 8.dp).clip(CircleShape).background(Color(0xFFE8F0EB)).padding(horizontal = 9.dp, vertical = 4.dp))
                    Spacer(Modifier.weight(1f)); Text(entry.time, color = Muted, fontSize = 11.sp)
                }
                Spacer(Modifier.height(7.dp)); Text(entry.note, color = Ink, fontSize = 12.sp, lineHeight = 18.sp)
            }
        }
    }
}
