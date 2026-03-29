package com.justfitness.app

import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.animation.DecelerateInterpolator
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// 📊 [類別] AI 體能分析報告頁
class AiReportActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_report)

        // 1. 取得學生資料
        val profile = MockDB.currentProfile
        if (profile == null) {
            Toast.makeText(this, "請先建立個人檔案", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // 2. 透過 AI 演算法計算五維分數 (這裡模擬運算邏輯)
        // 核心分數：WHR 0.8 是 80分, 0.9 是 60分, 1.0 是 40分 (越低越危險)
        val coreScore = ((1.2f - profile.getWhr()) * 200).toInt().coerceIn(30, 95)

        // 耐力分數：BMI 越標準分數越高 (BMI 22 為 90分)
        val bmi = profile.getBmi()
        val enduranceScore = (100 - Math.abs(22 - bmi) * 3).toInt().coerceIn(40, 95)

        // 爆發力：假設體重越重爆發力略低
        val powerScore = (90 - (profile.weight * 0.2)).toInt().coerceIn(50, 90)

        // 3. 執行跑條動畫
        animateProgress(R.id.progressCore, R.id.tvScoreCore, coreScore)
        animateProgress(R.id.progressEndurance, R.id.tvScoreEndurance, enduranceScore)
        animateProgress(R.id.progressPower, R.id.tvScorePower, powerScore)

        // 4. 生成 AI 建議文字
        val tvConclusion = findViewById<TextView>(R.id.tvAiConclusion)
        val advice = StringBuilder()

        advice.append("根據分析，您的「核心穩定度」評分為 $coreScore 分。\n\n")
        if (coreScore < 60) {
            advice.append("⚠️ 警訊：核心肌群偏弱，容易導致腰痠背痛。\n👉 系統已自動將「腹部訓練」權重提升 50%。")
        } else {
            advice.append("✅ 狀態良好：請維持目前的訓練強度，可嘗試進階 HIIT。")
        }

        tvConclusion.text = advice.toString()

        // 5. 按鈕功能
        findViewById<Button>(R.id.btnGeneratePlan).setOnClickListener {
            Toast.makeText(this, "已根據 AI 模型生成專屬課表！", Toast.LENGTH_LONG).show()
            finish()
        }
    }

    // 🔧 [工具函式] 讓進度條動起來
    private fun animateProgress(barId: Int, textId: Int, score: Int) {
        val progressBar = findViewById<ProgressBar>(barId)
        val textView = findViewById<TextView>(textId)

        // 設定動畫：從 0 跑到 目標分數
        val animation = ObjectAnimator.ofInt(progressBar, "progress", 0, score)
        animation.duration = 1500 // 動畫時間 1.5 秒
        animation.interpolator = DecelerateInterpolator() // 一開始快，後面慢
        animation.start()

        // 讓文字也跟著跳 (簡單直接設值)
        textView.text = score.toString()
    }
}