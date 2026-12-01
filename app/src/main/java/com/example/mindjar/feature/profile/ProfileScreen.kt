package com.example.mindjar.feature.profile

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

private val Bg = Color(0xFFF7F7F8)
private val Ink = Color(0xFF293631)
private val Muted = Color(0xFF78827E)
private val Green = Color(0xFF80A18C)

@Composable
fun ProfileScreen(onHome: () -> Unit = {}, onJournal: () -> Unit = {}, onDoctor: () -> Unit = {}) {
    var reminders by remember { mutableStateOf(true) }
    var report by remember { mutableStateOf(false) }
    var dialog by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().background(Bg).windowInsetsPadding(WindowInsets.statusBars)) {
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
            Row(Modifier.fillMaxWidth().padding(top = 14.dp, bottom = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Cá nhân", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Ink, modifier = Modifier.weight(1f))
                Surface(shape = CircleShape, color = Color.White, shadowElevation = 3.dp) { Text("⚙", fontSize = 18.sp, color = Green, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) }
            }
            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
                Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(64.dp).clip(CircleShape).background(Color(0xFFE8F0EB)), contentAlignment = Alignment.Center) { Text("N", color = Green, fontSize = 28.sp) }
                    Column(Modifier.weight(1f).padding(start = 14.dp)) { Text("Nam", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold); Text("Đã đồng hành cùng MindJar 21 ngày", color = Muted, fontSize = 12.sp) }
                    Text("Sửa", color = Green, fontSize = 12.sp, modifier = Modifier.clip(CircleShape).background(Color(0xFFE8F0EB)).clickable { dialog = "Chỉnh sửa hồ sơ" }.padding(horizontal = 14.dp, vertical = 8.dp))
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Stat("7", "Ngày liên tiếp", Color(0xFFF4C936), Modifier.weight(1f)); Stat("64", "Viên bi đã thả", Color(0xFFA8D9D9), Modifier.weight(1f)); Stat("12", "Hũ đã lưu", Color(0xFF9C4DE0), Modifier.weight(1f))
            }
            Spacer(Modifier.height(12.dp))
            Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
                Column(Modifier.fillMaxWidth().padding(16.dp)) {
                    Text("Cảm xúc 7 ngày qua", color = Ink, fontSize = 15.sp, fontWeight = FontWeight.Bold); Spacer(Modifier.height(14.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        listOf("T4" to Color(0xFFA8D9D9), "T5" to Color(0xFFF4C936), "T6" to Color(0xFFEF6C55), "T7" to Color(0xFFA8D9D9), "CN" to Color(0xFF4C91E8), "T2" to Color(0xFFA8D9D9), "T3" to Color(0xFFA8D9D9)).forEach { (day, color) ->
                            Column(horizontalAlignment = Alignment.CenterHorizontally) { Box(Modifier.size(34.dp).clip(CircleShape).background(color), contentAlignment = Alignment.TopStart) { Box(Modifier.padding(7.dp).size(10.dp).clip(CircleShape).background(Color.White.copy(alpha = .55f))) }; Spacer(Modifier.height(5.dp)); Text(day, color = Muted, fontSize = 10.sp) }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
                Column(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    SwitchRow("💎", "Nhắc nhở hằng ngày", "VIP", reminders) { reminders = it }
                    SwitchRow("●", "Gửi báo cáo cho bác sĩ", null, report) { report = it }
                    OptionRow("▣", "Lịch hẹn của tôi") { dialog = "Lịch hẹn của tôi" }
                    OptionRow("●", "Quyền riêng tư & bảo mật") { dialog = "Quyền riêng tư & bảo mật" }
                    OptionRow("↪", "Đăng xuất", true) { dialog = "Bạn có chắc muốn đăng xuất?" }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
        BottomBar("Cá nhân", onHome, onJournal, onDoctor)
    }
    if (dialog.isNotEmpty()) AlertDialog(onDismissRequest = { dialog = "" }, title = { Text(dialog) }, text = { Text(when(dialog) { "Lịch hẹn của tôi" -> "Bạn chưa có lịch hẹn sắp tới."; "Quyền riêng tư & bảo mật" -> "Quản lý quyền truy cập và bảo vệ dữ liệu cảm xúc cá nhân."; else -> "Tính năng này có thể được kết nối với tài khoản của bạn." }) }, confirmButton = { TextButton(onClick = { dialog = "" }) { Text("Đóng") } })
}

@Composable private fun Stat(value: String, label: String, accent: Color, modifier: Modifier) {
    Card(modifier, shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(1.dp)) { Column(Modifier.fillMaxWidth().padding(vertical = 12.dp), horizontalAlignment = Alignment.CenterHorizontally) { Text(value, color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold); Text(label, color = Muted, fontSize = 10.sp); Spacer(Modifier.height(5.dp)); Box(Modifier.width(24.dp).height(4.dp).clip(CircleShape).background(accent)) } }
}
@Composable private fun SwitchRow(icon: String, title: String, tag: String?, checked: Boolean, change: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().height(58.dp), verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(34.dp).clip(RoundedCornerShape(10.dp)).background(Color(0xFFF0E8FA)), contentAlignment = Alignment.Center) { Text(icon, color = Color(0xFF9950D5)) }; Text(title, color = Ink, fontSize = 13.sp, modifier = Modifier.weight(1f).padding(start = 12.dp)); if (tag != null) Text(tag, color = Color(0xFF9950D5), fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(end = 5.dp)); Switch(checked, change, colors = SwitchDefaults.colors(checkedTrackColor = Green, checkedThumbColor = Color.White)) }
}
@Composable private fun OptionRow(icon: String, title: String, danger: Boolean = false, click: () -> Unit) {
    Row(Modifier.fillMaxWidth().height(54.dp).clickable(onClick = click), verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(34.dp).clip(RoundedCornerShape(10.dp)).background(if (danger) Color(0xFFFCE8E4) else Color(0xFFEAF1FD)), contentAlignment = Alignment.Center) { Text(icon, color = if (danger) Color(0xFFEF6C55) else Green) }; Text(title, color = if (danger) Color(0xFFEF6C55) else Ink, fontSize = 13.sp, modifier = Modifier.weight(1f).padding(start = 12.dp)); if (!danger) Text("›", color = Muted, fontSize = 22.sp) }
}

@Composable internal fun BottomBar(selected: String, onHome: () -> Unit, onJournal: () -> Unit, onDoctor: () -> Unit) {
    Row(Modifier.fillMaxWidth().height(64.dp).background(Color.White).windowInsetsPadding(WindowInsets.navigationBars), verticalAlignment = Alignment.CenterVertically) {
        listOf("Trang chủ", "Nhật ký hũ", "Tư vấn Bác sĩ", "Cá nhân").forEachIndexed { i, label -> Column(Modifier.weight(1f).fillMaxHeight().clickable { when(i) { 0 -> onHome(); 1 -> onJournal(); 2 -> onDoctor() } }, horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) { Text(listOf("▢", "▯", "◯", "♙")[i], color = if (selected == label) Green else Muted, fontSize = 20.sp); Text(label, color = if (selected == label) Green else Muted, fontSize = 9.sp) } }
    }
}
