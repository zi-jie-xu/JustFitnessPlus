package com.justfitness.app

import java.io.Serializable

// 1. 使用者 (對應 Users 表)
data class User(
    val userId: String,        // DB: UserId
    val name: String,          // DB: Name
    val role: Int = 0,         // DB: Role (0:學生, 1:教練)
    val memberLevel: Int = 0,  // DB: MemberLevel (0:一般, 1:VIP) - 關鍵判斷欄位
    val accountStatus: Int = 1 // DB: AccountStatus
) : Serializable

// 2. 學生詳細檔案 (對應 StudentProfile 表) - AI 運算都在這
data class StudentProfile(
    val userId: String,        // DB: UserId
    val height: Float,         // DB: Height
    val weight: Float,         // DB: Weight
    val waist: Float,          // DB: Waist (核心肥胖關鍵)
    val hip: Float,            // DB: Hip (腰臀比關鍵)
    val goal: String = "健康"   // DB: Goal
) : Serializable {

    // 計算 BMI
    fun getBmi(): Float {
        if (height == 0f) return 0f
        val h = height / 100
        return weight / (h * h)
    }

    // 計算腰臀比 (Waist-to-Hip Ratio)
    fun getWhr(): Float {
        if (hip == 0f) return 0f
        return waist / hip
    }

    // AI 核心邏輯：產生建議文字
    fun getAiAdvice(): String {
        val bmi = getBmi()
        val whr = getWhr()

        return when {
            whr > 0.9 -> "⚠️ 檢測到腹部脂肪堆積 (蘋果型)。建議：優先進行核心強化訓練，搭配有氧。"
            bmi > 24 -> "⚠️ BMI 顯示過重。建議：全身性 HIIT 燃脂運動，減少膝蓋負擔。"
            else -> "✅ 體態標準！建議：可進行局部肌力訓練 (胸、背、腿) 來雕塑線條。"
        }
    }
}

// 3. 課程 (對應 Courses 表)
data class Course(
    val courseId: String,      // DB: CourseId (這裡先用 String 方便 Mock，之後資料庫轉 Int)
    val title: String,         // DB: Title
    val description: String,   // DB: Description
    val bodyPart: String,      // DB: BodyPart (Abs/Chest/Legs/Full) - 一般會員篩選用
    val difficulty: String,    // DB: Difficulty
    val videoUrl: String,      // DB: VideoUrl
    val isPremium: Boolean,    // DB: IsPremium (VIP 限定鎖)
    val durationMin: Int,      // DB: DurationMin
    val calories: Int          // DB: Calories
) : Serializable