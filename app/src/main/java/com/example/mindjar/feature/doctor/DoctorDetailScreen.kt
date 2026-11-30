package com.example.mindjar.feature.doctor

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DetailCanvas = Color(0xFFF4F6F5)
private val DetailInk = Color(0xFF26332F)
private val DetailMuted = Color(0xFF7E8985)
private val DetailGreen = Color(0xFF80A18C)
private val DetailLine = Color(0xFFE7EBE9)

@Composable
fun DoctorDetailScreen(doctor: DoctorProfile, onBack: () -> Unit) {
    var selectedTab by remember { mutableStateOf("Bằng cấp") }
    var consultationType by remember { mutableStateOf("Chat 1:1") }
    var sendEmotionReport by remember { mutableStateOf(true) }
    var showBookingDialog by remember { mutableStateOf(false) }
    var selectedSlot by remember { mutableStateOf("Hôm nay · 16:00") }
    var bookingConfirmed by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DetailCanvas)
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().height(56.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(40.dp).clickable(onClick = onBack),
                shape = CircleShape,
                color = Color.White
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("←", color = DetailInk, fontSize = 18.sp)
                }
            }
            Spacer(Modifier.width(12.dp))
            Text("Hồ sơ & Đặt lịch", color = DetailInk, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(10.dp))
        DetailPrimaryButton(
            text = if (bookingConfirmed) "Đã đặt lịch tư vấn" else "Chọn khung giờ & Đặt lịch",
            onClick = { showBookingDialog = true }
        )
        Spacer(Modifier.height(28.dp))

        Column(
            modifier = Modifier.fillMaxWidth().weight(1f).verticalScroll(rememberScrollState()).padding(top = 4.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DoctorProfileCard(doctor)
            DoctorCredentialsCard(
                doctor = doctor,
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Hình thức tư vấn", color = DetailInk, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    ConsultationOption(
                        title = "Chat 1:1",
                        selected = consultationType == "Chat 1:1",
                        modifier = Modifier.weight(1f)
                    ) { consultationType = "Chat 1:1" }
                    ConsultationOption(
                        title = "Khám tại phòng khám",
                        selected = consultationType == "Khám tại phòng khám",
                        modifier = Modifier.weight(1f)
                    ) { consultationType = "Khám tại phòng khám" }
                }
            }
            EmotionReportOption(checked = sendEmotionReport) { sendEmotionReport = !sendEmotionReport }
        }
    }

    if (showBookingDialog) {
        AlertDialog(
            onDismissRequest = { showBookingDialog = false },
            title = { Text("Chọn khung giờ", color = DetailInk, fontSize = 17.sp, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Hôm nay · 16:00", "Ngày mai · 09:30", "Ngày mai · 14:00").forEach { slot ->
                        Surface(
                            modifier = Modifier.fillMaxWidth().clickable { selectedSlot = slot },
                            shape = RoundedCornerShape(10.dp),
                            color = if (selectedSlot == slot) Color(0xFFEAF2ED) else Color.White,
                            border = androidx.compose.foundation.BorderStroke(1.dp, if (selectedSlot == slot) DetailGreen else DetailLine)
                        ) {
                            Text(slot, color = if (selectedSlot == slot) DetailGreen else DetailInk, fontSize = 13.sp, modifier = Modifier.padding(12.dp))
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    bookingConfirmed = true
                    showBookingDialog = false
                }) { Text("Xác nhận", color = DetailGreen) }
            },
            dismissButton = {
                TextButton(onClick = { showBookingDialog = false }) { Text("Để sau", color = DetailMuted) }
            },
            containerColor = Color.White
        )
    }
}

@Composable
private fun DetailPrimaryButton(text: String, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().height(51.dp).clickable(onClick = onClick),
        shape = CircleShape,
        color = DetailGreen,
        shadowElevation = 1.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(text, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun DoctorProfileCard(doctor: DoctorProfile) {
    Card(
        modifier = Modifier.fillMaxWidth().height(100.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
            DoctorAvatar(doctor, 72.dp)
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(doctor.name, color = DetailInk, fontSize = 16.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(doctor.specialty, color = DetailMuted, fontSize = 12.sp, lineHeight = 16.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("★", color = Color(0xFFFFC447), fontSize = 13.sp)
                    Spacer(Modifier.width(5.dp))
                    Text(doctor.rating, color = DetailInk, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.width(4.dp))
                    Text("(${doctor.reviews}) · ${doctor.price}", color = DetailMuted, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
        }
    }
}

@Composable
private fun DoctorCredentialsCard(doctor: DoctorProfile, selectedTab: String, onTabSelected: (String) -> Unit) {
    val items = when (selectedTab) {
        "Chứng chỉ" -> listOf(
            "Chứng chỉ tham vấn và trị liệu tâm lý" to "Chứng nhận chuyên môn · 2018",
            "Đào tạo chuyên sâu về sức khỏe tinh thần" to "Chương trình đào tạo · 2020"
        )
        "Công tác" -> listOf(
            "Phòng khám Tâm lý An Yên" to "Chuyên viên tham vấn · 2020 – nay",
            "Tư vấn trực tuyến MindJar" to "Bác sĩ cộng tác · 2022 – nay"
        )
        else -> listOf(
            "Thạc sĩ Tâm lý học lâm sàng" to "ĐH KHXH&NV TP.HCM · 2016",
            "Cử nhân Tâm lý học" to "ĐH Sư phạm TP.HCM · 2013"
        )
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth().height(40.dp).clip(RoundedCornerShape(16.dp)).background(Color(0xFFF4F6F5)).padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                listOf("Bằng cấp", "Chứng chỉ", "Công tác").forEach { tab ->
                    DetailTab(tab, selectedTab == tab, modifier = Modifier.weight(1f)) { onTabSelected(tab) }
                }
            }
            Spacer(Modifier.height(12.dp))
            items.forEachIndexed { index, item ->
                DegreeItem(item.first, item.second)
                if (index != items.lastIndex) Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun DegreeItem(title: String, subtitle: String) {
    Row(modifier = Modifier.fillMaxWidth().height(34.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(8.dp).clip(CircleShape).background(DetailGreen))
        Spacer(Modifier.width(10.dp))
        Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
            Text(title, color = DetailInk, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(subtitle, color = DetailMuted, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun DetailTab(label: String, selected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(
        modifier = modifier.height(32.dp).clickable(onClick = onClick),
        shape = CircleShape,
        color = if (selected) DetailGreen else Color.Transparent
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(label, color = if (selected) Color.White else DetailMuted, fontSize = 12.sp, fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal, maxLines = 1)
        }
    }
}

@Composable
private fun ConsultationOption(title: String, selected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(
        modifier = modifier.height(88.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = if (selected) Color(0xFFEAF2ED) else Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, if (selected) DetailGreen else DetailLine)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Surface(
                modifier = Modifier.size(22.dp),
                shape = CircleShape,
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, if (selected) DetailGreen else DetailMuted.copy(alpha = .65f))
            ) {
                if (selected) Box(contentAlignment = Alignment.Center) {
                    Box(Modifier.size(8.dp).clip(CircleShape).background(DetailGreen))
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(title, color = DetailInk, fontSize = 12.sp, textAlign = androidx.compose.ui.text.style.TextAlign.Center, maxLines = 1)
        }
    }
}

@Composable
private fun EmotionReportOption(checked: Boolean, onToggle: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(64.dp).clickable(onClick = onToggle),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize().padding(horizontal = 14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(24.dp).clip(RoundedCornerShape(6.dp)).background(if (checked) DetailGreen else Color.White),
                contentAlignment = Alignment.Center
            ) {
                if (checked) Text("✓", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(12.dp))
            Text("Gửi báo cáo diễn biến Hũ cảm xúc 7 ngày qua cho Bác sĩ", color = DetailInk, fontSize = 12.sp, lineHeight = 16.sp, maxLines = 2)
        }
    }
}
