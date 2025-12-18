package com.justfitness.app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WeeklyReportActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_weekly_report)

        // 綁定 UI
        val tvTotalDuration = findViewById<TextView>(R.id.tvTotalDuration)
        val tvTotalCalories = findViewById<TextView>(R.id.tvTotalCalories)
        val tvEncouragement = findViewById<TextView>(R.id.tvEncouragement)
        val tvHistoryList = findViewById<TextView>(R.id.tvHistoryList)
        val btnBackHome = findViewById<Button>(R.id.btnBackHome)

        // --- 模擬數據 (因為我們還沒真的存資料庫，先假裝有練過) ---
        // 假設這週練了 3 次
        val totalMin = 45
        val totalKcal = 320

        tvTotalDuration.text = totalMin.toString()
        tvTotalCalories.text = totalKcal.toString()

        if (totalMin > 0) {
            tvEncouragement.text = "太棒了！繼續保持這個節奏！🔥"
            tvHistoryList.text = "1. 全身燃脂 HIIT (25分鐘)\n2. 居家腹肌初階 (10分鐘)\n3. 居家腹肌初階 (10分鐘)"
        }

        // 返回按鈕
        btnBackHome.setOnClickListener {
            finish() // 關閉這頁，回到上一頁
        }
    }
}