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

        // 1. 資料準備
        val user = MockDB.currentUser
        val profile = MockDB.currentProfile

        // 2. 綁定 UI
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val cardAiSection = findViewById<CardView>(R.id.cardAiSection)
        val tvAiAdvice = findViewById<TextView>(R.id.tvAiAdvice)

        // --- 按鈕區 ---
        val btnPartSelection = findViewById<Button>(R.id.btnPartSelection) // 橘色：開始訓練
        val btnVipBooking = findViewById<Button>(R.id.btnVipBooking)       // 綠色：預約教練
        val btnWeeklyReport = findViewById<Button>(R.id.btnWeeklyReport)   // 藍色：訓練成果 (新加的！)

        // 3. 畫面顯示邏輯
        tvWelcome.text = "早安，${user.name}！"

        // VIP 顯示控制
        if (user.memberLevel == 1) {
            cardAiSection.visibility = View.VISIBLE
            tvAiAdvice.text = profile.getAiAdvice()
        } else {
            cardAiSection.visibility = View.GONE
        }

        // 4. 按鈕跳轉邏輯

        // A. 自主訓練
        btnPartSelection.setOnClickListener {
            val intent = Intent(this, PartSelectionActivity::class.java)
            startActivity(intent)
        }

        // B. 教練預約 (VIP限定)
        btnVipBooking.setOnClickListener {
            if (user.memberLevel == 1) {
                val intent = Intent(this, BookingActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "🔒 此為 VIP 專屬功能，請升級解鎖！", Toast.LENGTH_LONG).show()
            }
        }

        // C. 訓練成果 (新功能！)
        // 點擊藍色「查看」按鈕，跳轉到週報表頁面
        btnWeeklyReport.setOnClickListener {
            val intent = Intent(this, WeeklyReportActivity::class.java)
            startActivity(intent)
        }
    }
}