package com.yourpackage.name // ⚠️ 注意：這行保留你原本的套件名稱，不要覆蓋掉

/**
 * Just Fitness+ 核心 AI 推薦引擎
 * 結合 BMI、WSR (腰辛比) 與體型分類 (Somatotype) 進行醫學級體態分析
 */
object AiRecommendationEngine {

    // 1. 定義體型問卷的三種結果 (外胚、中胚、內胚)
    enum class BodyType {
        ECTOMORPH, // 骨架小、吃不胖 (泡芙人潛力)
        MESOMORPH, // 骨架大、易長肉 (運動員潛力)
        ENDOMORPH  // 易胖體質 (減脂需求大)
    }

    // 2. 定義系統要回傳給畫面的「分析報告包裹」
    data class RecommendationResult(
        val bmi: Double,
        val wsr: Double,
        val userTag: String,
        val trainingPath: String
    )

    // 3. 核心運算邏輯
    fun calculatePlan(
        heightCm: Double,
        weightKg: Double,
        waistCm: Double,
        bodyType: BodyType
    ): RecommendationResult {
        // 將身高換算為公尺以計算 BMI
        val heightM = heightCm / 100.0
        val bmi = weightKg / (heightM * heightM)

        // 計算 WSR (腰辛比 = 腰圍 ÷ 身高)，醫學黃金標準為 0.5
        val wsr = waistCm / heightCm

        val tag: String
        val path: String

        // 💡 決策樹邏輯：優先判斷「腹部肥胖與腰椎風險 (WSR > 0.5)」
        if (wsr > 0.5) {
            // 肚子偏大
            if (bmi >= 24.0 || bodyType == BodyType.ENDOMORPH) {
                tag = "🚨 減脂先導型"
                path = "全身性多關節阻力訓練 + 中強度連續有氧\n(註：為保護膝蓋，系統已排除高衝擊跳躍動作)"
            } else {
                tag = "⚠️ 代謝潛在警戒型"
                path = "核心穩定訓練 + 大肌群阻力\n(註：腹部脂肪易導致骨盆前傾，已排除仰臥起坐，改為等長核心訓練)"
            }
        } else {
            // 肚子在安全範圍內 (WSR <= 0.5)
            if (bodyType == BodyType.ECTOMORPH || bmi < 20.0) {
                tag = "🧁 泡芙增肌型"
                path = "漸進式超負荷阻力訓練\n(著重 8-12 下肌肥大區間，拉長組間休息時間)"
            } else {
                tag = "👑 進階運動員型"
                path = "週期化進階訓練\n(專注爆發力、單側弱點強化、高難度徒手動作)"
            }
        }

        // 回傳最終結果 (將小數點格式化)
        return RecommendationResult(
            bmi = String.format("%.1f", bmi).toDouble(),
            wsr = String.format("%.2f", wsr).toDouble(),
            userTag = tag,
            trainingPath = path
        )
    }
}