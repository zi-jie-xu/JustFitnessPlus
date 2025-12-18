package com.justfitness.app

object MockDB {

    // --- 模擬使用者 ---

    // 1. 一般會員 (小明)
    val userNormal = User("S001", "王小明", role = 0, memberLevel = 0)
    val profileNormal = StudentProfile("S001", 170f, 65f, 80f, 90f) // 標準身材

    // 2. VIP 會員 (大壯)
    val userVip = User("S002", "李大壯", role = 0, memberLevel = 1)
    val profileVip = StudentProfile("S002", 175f, 85f, 100f, 95f) // 腹部肥胖

    // *目前登入的使用者 (切換這裡來測試不同身分)*
    // var currentUser: User = userNormal // <-- 測試一般會員用這行
    var currentUser: User = userVip    // <-- 測試 VIP 用這行

    // 對應的 Profile
    var currentProfile: StudentProfile = if (currentUser.userId == "S001") profileNormal else profileVip


    // --- 模擬課程資料庫 (包含部位與VIP標籤) ---
    val allCourses = listOf(
        // 一般課程 (IsPremium = false)
        Course("C01", "居家腹肌初階", "喚醒沉睡的腹肌", "Abs", "Easy", "3p8EBPd2S_g", false, 10, 80),
        Course("C02", "徒手練胸肌", "伏地挺身變化式", "Chest", "Medium", "W4eKQK4Z298", false, 12, 120),
        Course("C03", "深蹲腿部訓練", "強化下肢力量", "Legs", "Medium", "p3g4wAsu0R4", false, 15, 150),

        // VIP 課程 (IsPremium = true)
        Course("C04", "AI 智能燃脂 HIIT", "高強度全身燃燒", "Full", "Hard", "MvpwtJ98jwc", true, 20, 300),
        Course("C05", "核心撕裂者 Lv.Pro", "針對腹部頑固脂肪", "Abs", "Hard", "hxjKdZ8s8sM", true, 18, 250)
    )

    // 查詢功能：依部位篩選 (給一般會員用)
    fun getCoursesByPart(part: String): List<Course> {
        return allCourses.filter { it.bodyPart == part }
    }

    // 查詢功能：AI 推薦 (給 VIP 用)
    // 這裡模擬 AI 邏輯：如果是蘋果型身材，就推薦 Abs 和 Full 類型的課
    fun getAiRecommendations(profile: StudentProfile): List<Course> {
        val whr = profile.getWhr()
        return if (whr > 0.9) {
            // 推薦核心與全身燃脂
            allCourses.filter { it.bodyPart == "Abs" || it.bodyPart == "Full" }
        } else {
            // 推薦肌力
            allCourses.filter { it.bodyPart == "Chest" || it.bodyPart == "Legs" }
        }
    }
}