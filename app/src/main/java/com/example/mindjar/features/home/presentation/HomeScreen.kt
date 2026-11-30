package com.example.mindjar.features.home.presentation

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mindjar.features.home.domain.model.EmotionRecord
import com.example.mindjar.features.home.domain.model.EmotionType
import com.example.mindjar.features.home.presentation.components.CauseSelector
import com.example.mindjar.features.home.presentation.components.EmotionJar
import com.example.mindjar.features.home.presentation.components.EmotionPicker
import com.example.mindjar.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HomeScreen(viewModel: HomeViewModel, todayCount: Int, onSummaryClick: () -> Unit) {
    val context = LocalContext.current

    JarHomeContent(
        records = viewModel.records,
        todayCount = todayCount,
        selectedCause = viewModel.selectedCause,
        onCauseChanged = viewModel::selectCause,
        onEmotionSelected = viewModel::selectEmotion,
        onSummaryClick = onSummaryClick
    )

    val editingEmotion = viewModel.selectedEmotion
    if (editingEmotion != null) {
        var note by remember(editingEmotion) { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = viewModel::dismissEmotion,
            shape = RoundedCornerShape(24.dp),
            title = { Text("Ghi nhận ${editingEmotion.label.lowercase()}", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier.size(22.dp).background(editingEmotion.tint(), CircleShape)
                        )
                        Spacer(Modifier.width(10.dp))
                        Text("Nguyên nhân: ${viewModel.selectedCause}", fontSize = 13.sp)
                    }
                    OutlinedTextField(
                        value = note,
                        onValueChange = { note = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Ghi chú (không bắt buộc)") },
                        placeholder = { Text("Hôm nay đã có chuyện gì?") },
                        maxLines = 3,
                        shape = RoundedCornerShape(14.dp)
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val success = viewModel.saveEmotion(note)
                    Toast.makeText(
                        context,
                        if (success) "Đã lưu cảm xúc vào hũ!" else "Không thể lưu dữ liệu. Hãy thử lại.",
                        Toast.LENGTH_SHORT
                    ).show()
                }) { Text("Lưu cảm xúc", color = JarSageDark) }
            },
            dismissButton = {
                TextButton(onClick = viewModel::dismissEmotion) { Text("Hủy", color = JarMuted) }
            }
        )
    }
}

@Composable
internal fun JournalScreen(viewModel: HomeViewModel) {
    var confirmClear by rememberSaveable { mutableStateOf(false) }
    val context = LocalContext.current
    JournalPreview(records = viewModel.records, onClearClick = { confirmClear = true })
    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text("Xóa toàn bộ nhật ký?") },
            text = { Text("Các bản ghi đã lưu trên thiết bị này sẽ bị xóa và không thể khôi phục.") },
            confirmButton = {
                TextButton(onClick = {
                    val success = viewModel.clearRecords()
                    if (success) confirmClear = false
                    Toast.makeText(context, if (success) "Đã xóa nhật ký" else "Không thể xóa dữ liệu", Toast.LENGTH_SHORT).show()
                }) { Text("Xóa", color = JarCoral) }
            },
            dismissButton = {
                TextButton(onClick = { confirmClear = false }) { Text("Hủy") }
            }
        )
    }
}

@Composable
private fun JarHomeContent(
    records: List<EmotionRecord>,
    todayCount: Int,
    selectedCause: String,
    onCauseChanged: (String) -> Unit,
    onEmotionSelected: (EmotionType) -> Unit,
    onSummaryClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(JarBackground)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(43.dp).background(JarSageLight, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("N", fontSize = 22.sp, color = JarSageDark, fontWeight = FontWeight.Medium)
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Chào bạn 👋", color = JarMuted, fontSize = 12.sp)
                Text(
                    "Hôm nay bạn thấy thế nào?",
                    color = JarInk,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
            }
            Box(
                modifier = Modifier
                    .background(Color.White, RoundedCornerShape(16.dp))
                    .clickable(onClickLabel = "Mở tổng kết ngày", onClick = onSummaryClick)
                    .padding(horizontal = 11.dp, vertical = 9.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(9.dp).background(JarTeal, CircleShape))
                    Spacer(Modifier.width(5.dp))
                    Text(
                        todayCount.toString(),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = JarSageDark
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            EmotionJar(
                records = records,
                modifier = Modifier.fillMaxSize()
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 7.dp,
                    shape = RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp)
                )
                .background(
                    Color.White,
                    RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp)
                )
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Text(
                "Chạm một viên bi để ghi nhận cảm xúc",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                color = JarMuted,
                fontSize = 12.sp
            )
            Spacer(Modifier.height(15.dp))
            EmotionPicker(onEmotionSelected = onEmotionSelected)
            Spacer(Modifier.height(17.dp))
            Text("Nguyên nhân", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = JarInk)
            Spacer(Modifier.height(10.dp))
            CauseSelector(value = selectedCause, onChange = onCauseChanged)
            Spacer(Modifier.height(2.dp))
        }
    }
}

@Composable
private fun JournalPreview(records: List<EmotionRecord>, onClearClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(24.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Nhật ký hũ", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = JarInk)
                Spacer(Modifier.height(4.dp))
                Text("${records.size} cảm xúc đã lưu trên thiết bị", color = JarMuted, fontSize = 12.sp)
            }
            if (records.isNotEmpty()) {
                TextButton(onClick = onClearClick) { Text("Xóa tất cả", color = JarCoral) }
            }
        }
        Spacer(Modifier.height(18.dp))
        if (records.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    "Chưa có ghi nhận nào.\nHãy thêm viên bi ở Trang chủ nhé!",
                    textAlign = TextAlign.Center,
                    color = JarMuted
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(records.asReversed(), key = { it.id }) { record ->
                    Surface(
                        color = Color.White,
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(15.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(Modifier.size(34.dp).background(record.emotion.tint(), CircleShape))
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(record.emotion.label, color = JarInk, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(4.dp))
                                Text("${record.cause} · ${formatTime(record.createdAt)}", color = JarMuted, fontSize = 12.sp)
                                if (record.note.isNotBlank()) {
                                    Spacer(Modifier.height(7.dp))
                                    Text(record.note, fontSize = 13.sp, color = JarInk)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
internal fun ProfilePlaceholder() {
    Box(Modifier.fillMaxSize().padding(26.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Cá nhân", color = JarInk, fontWeight = FontWeight.Bold, fontSize = 23.sp)
            Spacer(Modifier.height(12.dp))
            Text(
                "Thông tin tài khoản và cài đặt sẽ được triển khai ở Page 4.",
                color = JarMuted,
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

private fun formatTime(timestamp: Long): String =
    SimpleDateFormat("dd/MM/yyyy · HH:mm", Locale.forLanguageTag("vi-VN")).format(Date(timestamp))
