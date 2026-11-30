package com.example.mindjar.feature.doctor

import androidx.compose.foundation.background
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DoctorCanvas = Color(0xFFF9F9FB)
private val DoctorInk = Color(0xFF26332F)
private val DoctorMuted = Color(0xFF7E8985)
private val DoctorGreen = Color(0xFF80A18C)
private val DoctorLine = Color(0xFFE8ECEA)

private fun String.normalizedForSearch(): String =
    java.text.Normalizer.normalize(this, java.text.Normalizer.Form.NFD)
        .replace("\\p{Mn}+".toRegex(), "")
        .replace('đ', 'd')
        .replace('Đ', 'D')
        .lowercase()

private fun String.priceValue(): Int = filter(Char::isDigit).toIntOrNull() ?: Int.MAX_VALUE

data class DoctorProfile(
    val initials: String,
    val name: String,
    val specialty: String,
    val experience: String,
    val rating: String,
    val reviews: String,
    val price: String,
    val tags: List<String>,
    val color: Color,
    val specialtyCategory: String = "Tâm lý học",
    val availableTimes: Set<String> = emptySet()
)

internal val sampleDoctors = listOf(
    DoctorProfile(
        initials = "MA",
        name = "ThS. Nguyễn Minh Anh",
        specialty = "Thạc sĩ Tâm lý lâm sàng · 8 năm kinh nghiệm",
        experience = "Tâm lý học lâm sàng, lo âu",
        rating = "4.9",
        reviews = "128",
        price = "400.000đ/giờ",
        tags = listOf("Căng thẳng học đường", "Lo âu"),
        color = Color(0xFFA8D9D9),
        specialtyCategory = "Tâm lý học",
        availableTimes = setOf("Hôm nay", "Ngày mai")
    ),
    DoctorProfile(
        initials = "OB",
        name = "BS CKI. Trần Quốc Bảo",
        specialty = "Bác sĩ Chuyên khoa I Tâm thần · 12 năm kinh nghiệm",
        experience = "Trầm cảm, rối loạn lo âu",
        rating = "4.9",
        reviews = "215",
        price = "550.000đ/giờ",
        tags = listOf("Trầm cảm", "Rối loạn giấc ngủ"),
        color = Color(0xFF4C91E8),
        specialtyCategory = "Tâm thần",
        availableTimes = setOf("Ngày mai", "Cuối tuần")
    ),
    DoctorProfile(
        initials = "TH",
        name = "ThS. Lê Thu Hà",
        specialty = "Thạc sĩ Tâm lý học · 6 năm kinh nghiệm",
        experience = "Tư vấn cặp đôi, gia đình",
        rating = "4.8",
        reviews = "94",
        price = "350.000đ/giờ",
        tags = listOf("Tư vấn cặp đôi", "Gia đình"),
        color = Color(0xFF9950D5),
        specialtyCategory = "Tham vấn",
        availableTimes = setOf("Hôm nay", "Cuối tuần")
    ),
    DoctorProfile(
        initials = "HT",
        name = "ThS. Phạm Hoàng Thư",
        specialty = "Thạc sĩ Tâm lý học · 7 năm kinh nghiệm",
        experience = "Sức khỏe tinh thần, mất ngủ",
        rating = "4.9",
        reviews = "84",
        price = "420.000đ/giờ",
        tags = listOf("Mất ngủ", "Căng thẳng"),
        color = Color(0xFFE79B6B),
        specialtyCategory = "Tâm lý học",
        availableTimes = setOf("Ngày mai")
    ),
    DoctorProfile(
        initials = "VA",
        name = "BS. Vũ Anh Tuấn",
        specialty = "Bác sĩ Tâm thần · 10 năm kinh nghiệm",
        experience = "Lo âu, sức khỏe tinh thần",
        rating = "4.8",
        reviews = "173",
        price = "500.000đ/giờ",
        tags = listOf("Lo âu", "Tham vấn cá nhân"),
        color = Color(0xFF648E7A),
        specialtyCategory = "Tâm thần",
        availableTimes = setOf("Hôm nay")
    ),
    DoctorProfile(
        initials = "LN",
        name = "ThS. Nguyễn Lan Nhi",
        specialty = "Thạc sĩ Tham vấn · 6 năm kinh nghiệm",
        experience = "Tâm lý thanh thiếu niên",
        rating = "4.9",
        reviews = "67",
        price = "380.000đ/giờ",
        tags = listOf("Tuổi teen", "Gia đình"),
        color = Color(0xFFDE7890),
        specialtyCategory = "Tham vấn",
        availableTimes = setOf("Cuối tuần")
    )
)

@Composable
fun DoctorListScreen(
    onDoctorSelected: (DoctorProfile) -> Unit,
    onHome: () -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var specialtyFilter by remember { mutableStateOf("Tất cả") }
    var availabilityFilter by remember { mutableStateOf("Tất cả") }
    var priceOrder by remember { mutableStateOf("Mặc định") }
    var ratingOrder by remember { mutableStateOf("Mặc định") }
    var selectedTab by remember { mutableStateOf("Tư vấn bác sĩ") }

    val normalizedQuery = searchQuery.normalizedForSearch()
    val visibleDoctors = sampleDoctors
        .filter { doctor ->
            val searchableText = listOf(doctor.name, doctor.specialty, doctor.experience, doctor.tags.joinToString(" "))
                .joinToString(" ")
                .normalizedForSearch()
            (normalizedQuery.isBlank() || searchableText.contains(normalizedQuery)) &&
                (specialtyFilter == "Tất cả" || doctor.specialtyCategory == specialtyFilter) &&
                (availabilityFilter == "Tất cả" || availabilityFilter in doctor.availableTimes) &&
                (ratingOrder != "Từ 4.9 sao" || doctor.rating.toFloatOrNull()?.let { it >= 4.9f } == true)
        }
        .let { doctors ->
            when (priceOrder) {
                "Giá thấp đến cao" -> doctors.sortedBy { it.price.priceValue() }
                "Giá cao đến thấp" -> doctors.sortedByDescending { it.price.priceValue() }
                else -> when (ratingOrder) {
                    "Đánh giá cao nhất" -> doctors.sortedByDescending { it.rating.toFloatOrNull() ?: 0f }
                    else -> doctors
                }
            }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DoctorCanvas)
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.weight(1f).height(45.dp),
                shape = RoundedCornerShape(20.dp),
                color = Color.White,
                shadowElevation = 1.dp
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 10.dp)) {
                    DoctorSearchIcon()
                    Spacer(Modifier.width(6.dp))
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                        if (searchQuery.isEmpty()) {
                            Text("Tìm bác sĩ, chuyên khoa...", color = DoctorMuted, fontSize = 14.sp, maxLines = 1)
                        }
                        BasicTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            singleLine = true,
                            textStyle = TextStyle(color = DoctorInk, fontSize = 14.sp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    if (searchQuery.isNotEmpty()) {
                        Text(
                            "×",
                            color = DoctorMuted,
                            fontSize = 18.sp,
                            modifier = Modifier.clickable { searchQuery = "" }.padding(start = 5.dp)
                        )
                    }
                }
            }
            Spacer(Modifier.width(10.dp))
            Surface(
                shape = CircleShape,
                color = DoctorGreen,
                modifier = Modifier.size(48.dp).clickable { }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    DoctorFilterIcon()
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterMenuChip(
                title = "Chuyên khoa",
                value = specialtyFilter,
                options = listOf("Tất cả", "Tâm lý học", "Tâm thần", "Tham vấn"),
                onSelect = { specialtyFilter = it }
            )
            FilterMenuChip(
                title = "Mức giá",
                value = priceOrder,
                options = listOf("Mặc định", "Giá thấp đến cao", "Giá cao đến thấp"),
                onSelect = { priceOrder = it }
            )
            FilterMenuChip(
                title = "Khung giờ rảnh",
                value = availabilityFilter,
                options = listOf("Tất cả", "Hôm nay", "Ngày mai", "Cuối tuần"),
                onSelect = { availabilityFilter = it }
            )
            FilterMenuChip(
                title = "Đánh giá",
                value = ratingOrder,
                options = listOf("Mặc định", "Đánh giá cao nhất", "Từ 4.9 sao"),
                onSelect = { ratingOrder = it }
            )
        }
        Spacer(Modifier.height(4.dp))

        Card(
            modifier = Modifier.fillMaxWidth().height(60.dp),
            shape = RoundedCornerShape(13.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF0E8)),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(Modifier.size(32.dp), shape = CircleShape, color = Color(0xFFF39A58)) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("!", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.width(8.dp))
                Column {
                    Text("Bạn đang trải qua chuỗi ngày căng thẳng?", color = DoctorInk, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    Text("Kết nối ngay với chuyên gia", color = Color(0xFFDA8750), fontSize = 12.sp)
                }
            }
        }
        Spacer(Modifier.height(12.dp))

        Column(
            modifier = Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            visibleDoctors.forEach { doctor ->
                DoctorListCard(
                    doctor = doctor,
                    onProfile = { onDoctorSelected(doctor) },
                    onBook = { onDoctorSelected(doctor) }
                )
            }
            if (visibleDoctors.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Không tìm thấy bác sĩ phù hợp", color = DoctorMuted, fontSize = 11.sp)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Xóa bộ lọc",
                            color = DoctorGreen,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.clickable {
                                searchQuery = ""
                                specialtyFilter = "Tất cả"
                                availabilityFilter = "Tất cả"
                                priceOrder = "Mặc định"
                                ratingOrder = "Mặc định"
                            }
                        )
                    }
                }
            }
        }

        DoctorBottomBar(selectedTab = selectedTab) { tab ->
            selectedTab = tab
            if (tab == "Trang chủ") onHome()
        }
    }
}

@Composable
private fun FilterMenuChip(
    title: String,
    value: String,
    options: List<String>,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val defaultValue = if (title == "Chuyên khoa" || title == "Khung giờ rảnh") "Tất cả" else "Mặc định"
    val active = value != defaultValue

    Box {
        Surface(
        modifier = Modifier.height(34.dp).clickable { expanded = true },
            shape = CircleShape,
            color = if (active) Color(0xFFE8F1EC) else Color.White,
            border = androidx.compose.foundation.BorderStroke(1.dp, if (active) DoctorGreen.copy(alpha = .45f) else DoctorLine)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(title, color = if (active) DoctorGreen else DoctorMuted, fontSize = 12.sp, maxLines = 1)
            }
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = if (option == value) "✓  $option" else option,
                            color = if (option == value) DoctorGreen else DoctorInk,
                            fontSize = 12.sp
                        )
                    },
                    onClick = {
                        onSelect(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun DoctorSearchIcon() {
    Canvas(Modifier.size(16.dp)) {
        val stroke = 1.4.dp.toPx()
        drawCircle(
            color = DoctorMuted,
            radius = size.width * .29f,
            center = Offset(size.width * .42f, size.height * .42f),
            style = Stroke(stroke)
        )
        drawLine(
            color = DoctorMuted,
            start = Offset(size.width * .63f, size.height * .63f),
            end = Offset(size.width * .9f, size.height * .9f),
            strokeWidth = stroke
        )
    }
}

@Composable
private fun DoctorFilterIcon() {
    Canvas(Modifier.size(width = 20.dp, height = 20.dp)) {
        val bars = listOf(.28f to .72f, .5f to .52f, .72f to .32f)
        bars.forEach { (centerX, barHeight) ->
            val barWidth = 3.dp.toPx()
            val barHeightPx = size.height * barHeight
            drawRoundRect(
                color = Color.White,
                topLeft = Offset(size.width * centerX - barWidth / 2f, (size.height - barHeightPx) / 2f),
                size = Size(barWidth, barHeightPx),
                cornerRadius = CornerRadius(barWidth)
            )
        }
    }
}

@Composable
private fun DoctorListCard(doctor: DoctorProfile, onProfile: () -> Unit, onBook: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)) {
            val infoHeight = if (doctor.initials == "TH") 58.dp else 75.dp
            Row(verticalAlignment = Alignment.Top, modifier = Modifier.fillMaxWidth().height(infoHeight)) {
                DoctorAvatar(doctor, 56.dp)
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(doctor.name, color = DoctorInk, fontSize = 16.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(doctor.specialty, color = DoctorMuted, fontSize = 12.sp, lineHeight = 17.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Text("★", color = Color(0xFFFFC447), fontSize = 13.sp)
                        Spacer(Modifier.width(5.dp))
                        Text(doctor.rating, color = DoctorInk, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(5.dp))
                        Text("(${doctor.reviews})", color = DoctorMuted, fontSize = 12.sp)
                        Box(Modifier.weight(1f).padding(horizontal = 5.dp).height(1.dp).background(DoctorLine))
                        Text(doctor.price, color = DoctorGreen, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                doctor.tags.forEach { Tag(it) }
            }
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SmallAction("Xem hồ sơ", filled = false, modifier = Modifier.weight(1f), onClick = onProfile)
                SmallAction("Đặt lịch", filled = true, modifier = Modifier.weight(1f), onClick = onBook)
            }
        }
    }
}

@Composable
internal fun DoctorAvatar(doctor: DoctorProfile, size: androidx.compose.ui.unit.Dp) {
    Box(
        modifier = Modifier.size(size).clip(CircleShape).background(doctor.color),
        contentAlignment = Alignment.Center
    ) {
        Text(doctor.initials, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun Tag(label: String) {
    Surface(color = Color(0xFFEAF2ED), shape = CircleShape) {
    Text(label, color = DoctorGreen, fontSize = 12.sp, maxLines = 1, modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp))
    }
}

@Composable
private fun SmallAction(label: String, filled: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(
        modifier = modifier.height(42.dp).clickable(onClick = onClick),
        shape = CircleShape,
        color = if (filled) DoctorGreen else Color.White,
        border = if (filled) null else androidx.compose.foundation.BorderStroke(1.dp, DoctorGreen.copy(alpha = .7f))
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(label, color = if (filled) Color.White else DoctorGreen, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
private fun DoctorBottomBar(selectedTab: String, onTabSelected: (String) -> Unit) {
    val tabs = listOf("Trang chủ" to "home", "Nhật ký hũ" to "journal", "Tư vấn bác sĩ" to "doctor", "Cá nhân" to "profile")
    Row(
        modifier = Modifier.fillMaxWidth().height(55.dp).background(Color.White).padding(horizontal = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        tabs.forEach { (label, icon) ->
            val selected = selectedTab == label
            Column(
                modifier = Modifier.weight(1f).clickable { onTabSelected(label) },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                DoctorTabIcon(icon, if (selected) DoctorGreen else DoctorMuted)
                Spacer(Modifier.height(3.dp))
                Text(label, color = if (selected) DoctorGreen else DoctorMuted, fontSize = 10.sp, maxLines = 1)
            }
        }
    }
}

@Composable
private fun DoctorTabIcon(type: String, color: Color) {
    Canvas(Modifier.size(width = 24.dp, height = 24.dp)) {
        val stroke = 1.2.dp.toPx()
        val width = size.width
        val height = size.height
        when (type) {
            "home" -> {
                val roof = Path().apply {
                    moveTo(width * .12f, height * .48f)
                    lineTo(width * .5f, height * .12f)
                    lineTo(width * .88f, height * .48f)
                }
                drawPath(roof, color, style = Stroke(stroke))
                drawLine(color, Offset(width * .25f, height * .43f), Offset(width * .25f, height * .88f), stroke)
                drawLine(color, Offset(width * .75f, height * .43f), Offset(width * .75f, height * .88f), stroke)
                drawLine(color, Offset(width * .25f, height * .88f), Offset(width * .75f, height * .88f), stroke)
            }
            "journal" -> {
                drawRoundRect(color, Offset(width * .2f, height * .12f), Size(width * .65f, height * .76f), CornerRadius(2.dp.toPx()), style = Stroke(stroke))
                drawLine(color, Offset(width * .38f, height * .38f), Offset(width * .72f, height * .38f), stroke)
                drawLine(color, Offset(width * .38f, height * .58f), Offset(width * .72f, height * .58f), stroke)
                drawLine(color, Offset(width * .38f, height * .78f), Offset(width * .66f, height * .78f), stroke)
            }
            "doctor" -> {
                drawCircle(color, radius = width * .13f, center = Offset(width * .5f, height * .23f), style = Stroke(stroke))
                val shoulders = Path().apply {
                    moveTo(width * .2f, height * .87f)
                    cubicTo(width * .2f, height * .55f, width * .8f, height * .55f, width * .8f, height * .87f)
                }
                drawPath(shoulders, color, style = Stroke(stroke))
                drawLine(color, Offset(width * .5f, height * .48f), Offset(width * .5f, height * .78f), stroke)
                drawLine(color, Offset(width * .38f, height * .63f), Offset(width * .62f, height * .63f), stroke)
            }
            else -> {
                drawCircle(color, radius = width * .18f, center = Offset(width * .5f, height * .27f), style = Stroke(stroke))
                val shoulders = Path().apply {
                    moveTo(width * .15f, height * .9f)
                    cubicTo(width * .15f, height * .5f, width * .85f, height * .5f, width * .85f, height * .9f)
                }
                drawPath(shoulders, color, style = Stroke(stroke))
            }
        }
    }
}
