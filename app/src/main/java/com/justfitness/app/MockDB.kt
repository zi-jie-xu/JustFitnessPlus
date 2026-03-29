package com.justfitness.app

object MockDB {

    val userNormal = User("S001", "王小明", 0, 0)
    val profileNormal = StudentProfile("S001", 170f, 65f, 80f, 90f)

    val userVip = User("S002", "李大壯", 0, 1)
    val profileVip = StudentProfile("S002", 175f, 85f, 100f, 95f)

    var currentUser: User? = null
    var currentProfile: StudentProfile? = null

    fun login(inputId: String): Boolean {
        when (inputId) {
            "S001" -> {
                currentUser = userNormal
                currentProfile = profileNormal
                return true
            }
            "S002" -> {
                currentUser = userVip
                currentProfile = profileVip
                return true
            }
            else -> return false
        }
    }

    val bookings = mutableListOf<Booking>()

    val allCourses = listOf(
        Course("C01", "腹肌撕裂者 Lv.1", "躺在宿舍床上也能練", "Abs", "Easy", "3p8EBPd2S_g", false, 10, 80),
        Course("C04", "全身燃脂 HIIT", "高強度爆汗，燃燒卡路里", "Full", "Hard", "MvpwtJ98jwc", true, 20, 300),
        Course("C05", "核心毀滅者 Pro", "針對頑固啤酒肚設計", "Abs", "Hard", "hxjKdZ8s8sM", true, 18, 250),
        Course("C06", "宿舍靜音有氧", "不吵室友的燃脂運動", "Full", "Medium", "MvpwtJ98jwc", false, 15, 180),
        Course("C07", "人魚線雕塑", "側面腹斜肌特訓", "Abs", "Medium", "3p8EBPd2S_g", true, 12, 100),
        Course("C09", "Tabata 極速代謝", "4分鐘抵過跑步半小時", "Full", "Hard", "MvpwtJ98jwc", true, 4, 150),
        Course("C02", "徒手練胸肌", "伏地挺身變化式", "Chest", "Medium", "W4eKQK4Z298", false, 12, 120),
        Course("C03", "深蹲腿部訓練", "強化下肢，提升爆發力", "Legs", "Medium", "p3g4wAsu0R4", false, 15, 150),
        Course("C08", "蜜桃臀養成班", "深蹲進階版，無需器材", "Legs", "Medium", "p3g4wAsu0R4", false, 15, 140),
        Course("C10", "太平洋寬肩", "倒立撐與上肢訓練", "Chest", "Hard", "W4eKQK4Z298", true, 20, 200)
    )

    fun getCoursesByPart(part: String): List<Course> {
        return allCourses.filter { it.bodyPart == part }
    }

    fun getAiRecommendations(profile: StudentProfile): List<Course> {
        return if (profile.getWhr() > 0.9) {
            allCourses.filter { it.bodyPart == "Abs" || it.bodyPart == "Full" }
        } else {
            allCourses.filter { it.bodyPart == "Chest" || it.bodyPart == "Legs" }
        }
    }

    fun addCourse(title: String, bodyPart: String, difficulty: String) {}
}