package com.justfitness.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

// 🏫 [類別] 教練端首頁
class CoachHomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_coach_home)

        // ==========================================
        // 1. 原有的功能：學員名單
        // ==========================================
        val btnStudentList = findViewById<Button>(R.id.btnStudentList)
        btnStudentList.setOnClickListener {
            val intent = Intent(this, StudentListActivity::class.java)
            startActivity(intent)
        }

        // ==========================================
        // 2. 🔥 新增的功能：預約審核 (Booking Requests)
        // ==========================================

        // 綁定 XML 裡的按鈕 ID (請確認 activity_coach_home.xml 有這個 ID)
        val btnBookingRequests = findViewById<Button>(R.id.btnBookingRequests)

        // 設定點擊事件
        btnBookingRequests.setOnClickListener {
            // 跳轉到「教練審核頁面」
            val intent = Intent(this, CoachBookingActivity::class.java)
            startActivity(intent)
        }

        // (排課按鈕目前還沒有功能，先保留)
        val btnSchedule = findViewById<Button>(R.id.btnSchedule)
        btnSchedule.setOnClickListener {
            // 這裡未來可以加功能，現在先不做動作
        }
    }
}