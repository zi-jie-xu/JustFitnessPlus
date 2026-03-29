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

// ... (上面是原本的 User, StudentProfile, Course，保持不動)

// 4. 預約單 (對應 Bookings 表) - 這是 O2O 互動的關鍵
data class Booking(
    val id: String,          // 預約單唯一編號 (例如: B-1234，用來找特定的單子)
    val studentId: String,   // 學生 ID (關聯 User 表，知道是誰預約的)
    val studentName: String, // 學生姓名 (直接存名字，教練列表顯示比較快，不用再查 User 表)
    val date: String,        // 預約日期 (格式: 2025/06/01)
    val time: String,        // 預約時段 (格式: 10:00 - 11:00)
    val note: String,        // 學生填寫的備註 (例如: 想練胸肌)

    // 🔥 重要：這裡用 var (變數)，因為狀態會被教練修改
    // 預設值為 "Pending" (待審核)
    var status: String = "Pending"
) : Serializable