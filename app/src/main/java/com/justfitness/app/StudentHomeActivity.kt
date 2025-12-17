package com.justfitness.app

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class StudentHomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_home)

        // 1. 讀取使用者資料
        val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val userName = sharedPref.getString("USER_NAME", "同學")
        val userGoal = sharedPref.getString("USER_GOAL", "減脂")
        val userWeight = sharedPref.getFloat("USER_WEIGHT", 60f)

        // 2. 智慧問候語
        val tvGreeting = findViewById<TextView>(R.id.tvGreeting)
        updateGreeting(tvGreeting, userName)

        // 3. 綁定按鈕與跳轉事件
        setupButtons()

        // 4. 【核心功能】啟動 AI 推薦引擎
        generateAiRecommendations(userGoal, userWeight)
    }

    // --- AI 推薦引擎核心邏輯 ---
    private fun generateAiRecommendations(goal: String?, weight: Float) {
        val btnCourse1 = findViewById<LinearLayout>(R.id.btnCourse1)
        val btnCourse2 = findViewById<LinearLayout>(R.id.btnCourse2)
        val btnCourse3 = findViewById<LinearLayout>(R.id.btnCourse3)

        // 邏輯判斷
        if (goal == "增肌") {
            // 增肌課表
            updateCardUi(btnCourse1, "啞鈴手臂轟炸", "力量 · 二頭肌")
            updateCardUi(btnCourse2, "百下伏地挺身", "高強度 · 胸肌")
            updateCardUi(btnCourse3, "腹肌撕裂者", "核心 · 無氧")
        } else {
            // 減脂課表 (預設)
            if (weight > 80) {
                // AI 判斷：體重過重，推薦保護關節課程
                updateCardUi(btnCourse1, "低衝擊燃脂", "護膝 · 全身 (AI推薦)")
                updateCardUi(btnCourse2, "快走有氧", "低強度 · 持續")
                updateCardUi(btnCourse3, "椅子瑜珈", "放鬆 · 伸展")
            } else {
                // AI 判斷：體重標準，推薦高強度
                updateCardUi(btnCourse1, "15分鐘HIIT", "高強度 · 爆汗 (AI推薦)")
                updateCardUi(btnCourse2, "波比跳挑戰", "心肺 · 全身")
                updateCardUi(btnCourse3, "TABATA 間歇", "極速 · 燃脂")
            }
        }
    }

    // --- 輔助函式：修改卡片文字與點擊事件 ---
    private fun updateCardUi(layout: LinearLayout, title: String, tag: String) {
        // 抓取 LinearLayout 裡面的 TextView
        // 假設 XML 結構固定：第0個是標題，第1個是標籤
        val titleView = layout.getChildAt(0) as TextView
        val tagView = layout.getChildAt(1) as TextView

        titleView.text = title
        tagView.text = tag

        // 設定點擊事件
        layout.setOnClickListener { startTraining(title) }
    }

    // --- 其他基礎設定 ---
    private fun setupButtons() {
        // 個人設定
        val btnProfile = findViewById<ImageView>(R.id.btnProfile)
        btnProfile.setOnClickListener {
            startActivity(Intent(this, SetupProfileActivity::class.java))
        }

        // 儀表板 (週報)
        val cardDashboard = findViewById<LinearLayout>(R.id.cardDashboard)
        cardDashboard.setOnClickListener {
            startActivity(Intent(this, WeeklyReportActivity::class.java))
        }

        // 底部按鈕 (計畫)
        val btnHistory = findViewById<Button>(R.id.btnHistory)
        btnHistory.setOnClickListener {
            startActivity(Intent(this, PlanActivity::class.java))
        }
    }

    private fun startTraining(courseName: String) {
        val intent = Intent(this, TrainingActivity::class.java)
        intent.putExtra("LESSON_NAME", courseName)
        startActivity(intent)
    }

    private fun updateGreeting(textView: TextView, name: String?) {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val prefix = when (hour) {
            in 5..11 -> "早安"
            in 12..17 -> "午安"
            else -> "晚安"
        }
        textView.text = "$prefix， $name ☀️"
    }
}