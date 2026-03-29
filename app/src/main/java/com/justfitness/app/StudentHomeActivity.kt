package com.justfitness.app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class StudentHomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_home)

        // 🔥 防呆機制：確保有登入資料
        val user = MockDB.currentUser ?: run {
            finish()
            return
        }
        val profile = MockDB.currentProfile ?: run {
            finish()
            return
        }

        // 綁定 UI
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val cardAiSection = findViewById<CardView>(R.id.cardAiSection)
        val tvAiAdvice = findViewById<TextView>(R.id.tvAiAdvice)

        tvWelcome.text = "早安，${user.name}！"

        // 編輯個人檔案按鈕
        val btnEditProfile = findViewById<Button>(R.id.btnEditProfile)
        btnEditProfile?.setOnClickListener {
            startActivity(Intent(this, SetupProfileActivity::class.java))
        }

        // VIP 專屬區塊判斷
        if (user.memberLevel == 1) {
            cardAiSection.visibility = View.VISIBLE
            tvAiAdvice.text = profile.getAiAdvice()

            // 🔥【關鍵修改】點擊 AI 卡片 -> 跳轉到「AI 視覺化報告頁」
            cardAiSection.setOnClickListener {
                val intent = Intent(this, AiReportActivity::class.java)
                startActivity(intent)
            }
        } else {
            cardAiSection.visibility = View.GONE
        }

        // 部位選擇 (自由訓練)
        findViewById<Button>(R.id.btnPartSelection).setOnClickListener {
            startActivity(Intent(this, PartSelectionActivity::class.java))
        }

        // VIP 預約功能
        findViewById<Button>(R.id.btnVipBooking).setOnClickListener {
            if (user.memberLevel == 1) {
                startActivity(Intent(this, BookingActivity::class.java))
            } else {
                Toast.makeText(this, "🔒 此為 VIP 專屬功能", Toast.LENGTH_SHORT).show()
            }
        }

        // 每週報表
        findViewById<Button>(R.id.btnWeeklyReport).setOnClickListener {
            startActivity(Intent(this, WeeklyReportActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        val profile = MockDB.currentProfile
        if (profile != null) {
            findViewById<TextView>(R.id.tvAiAdvice).text = profile.getAiAdvice()
        }
    }
}