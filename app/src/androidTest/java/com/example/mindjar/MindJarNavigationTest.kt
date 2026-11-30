package com.example.mindjar

import android.content.Context
import android.content.ContextWrapper
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.espresso.Espresso
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.mindjar.core.navigation.AppNavGraph
import com.example.mindjar.features.home.presentation.HomeViewModel
import com.example.mindjar.ui.theme.MindJarTheme
import java.util.UUID
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MindJarNavigationTest {
    @get:Rule val compose = createComposeRule()

    private val targetContext get() = InstrumentationRegistry.getInstrumentation().targetContext
    private val testPreferences = "mindjar_navigation_test_${UUID.randomUUID()}"

    @After
    fun removeTestData() {
        targetContext.deleteSharedPreferences(testPreferences)
    }

    @Test
    fun savedEmotionAppearsInSummaryAndJournal() {
        var sharedSummary = ""
        openApp { sharedSummary = it }
        compose.onNodeWithText("0").performClick()
        compose.onNodeWithText("Chưa có ghi nhận").assertIsDisplayed()
        compose.onNodeWithContentDescription("Đóng").performClick()

        compose.onNodeWithText("Vui vẻ").performClick()
        compose.onNodeWithText("Lưu cảm xúc").performClick()
        compose.onNodeWithText("1").performClick()
        compose.onNodeWithText("Vui vẻ 100%").assertIsDisplayed()
        compose.onNodeWithContentDescription("Chia sẻ").performClick()
        compose.runOnIdle { assertTrue(sharedSummary.contains("Vui vẻ: 1 lần (100%)")) }

        Espresso.pressBack()
        compose.onNodeWithContentDescription("Hũ cảm xúc").assertIsDisplayed().performClick()
        compose.onNodeWithText("Nhật ký hũ").performClick()
        compose.onNodeWithText("Vui vẻ").assertIsDisplayed()
        val restored = HomeViewModel().apply { initialize(isolatedContext()) }
        assertEquals(1, restored.records.size)
    }

    @Test
    fun doctorSearchAndBookingReturnToTheSameList() {
        openApp()
        compose.onNodeWithText("Tư vấn bác sĩ").performClick()
        compose.onNode(hasSetTextAction()).performTextInput("nguyen minh anh")
        Espresso.closeSoftKeyboard()
        compose.onNodeWithText("ThS. Nguyễn Minh Anh").assertIsDisplayed()
        compose.onNodeWithText("BS CKI. Trần Quốc Bảo").assertDoesNotExist()
        compose.onNodeWithText("Xem hồ sơ").performClick()
        compose.onNodeWithText("Hồ sơ & Đặt lịch").assertIsDisplayed()
        compose.onNodeWithContentDescription("Quay lại").performClick()
        compose.onNodeWithText("nguyen minh anh").assertIsDisplayed()

        compose.onNodeWithText("Đặt lịch").performClick()
        compose.onNodeWithText("Chọn khung giờ").assertIsDisplayed()
        compose.onNodeWithText("Ngày mai · 09:30").performClick()
        compose.onNodeWithText("Xác nhận").performClick()
        compose.onNodeWithText("Đã chọn lịch mẫu · Ngày mai · 09:30").assertIsDisplayed()
        Espresso.pressBack()
        compose.onNodeWithText("Trang chủ").performClick()
        compose.onNodeWithContentDescription("Hũ cảm xúc").assertIsDisplayed()
    }

    private fun openApp(onShareSummary: (String) -> Unit = {}) {
        val viewModel = HomeViewModel().apply { initialize(isolatedContext()) }
        compose.setContent {
            MindJarTheme {
                AppNavGraph(viewModel, onShareSummary)
            }
        }
    }

    private fun isolatedContext(): Context = object : ContextWrapper(targetContext) {
        override fun getApplicationContext(): Context = this

        override fun getSharedPreferences(name: String, mode: Int) =
            baseContext.getSharedPreferences(testPreferences, mode)
    }
}
