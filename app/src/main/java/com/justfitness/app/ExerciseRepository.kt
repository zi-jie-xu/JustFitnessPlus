package com.yourpackage.name // ⚠️ 記得保留你原本的 package 名稱

object ExerciseRepository {

    // 定義動作的資料格式
    data class Exercise(
        val name: String,        // 動作名稱
        val description: String  // 推薦依據或簡單說明
    )

    // 建立一個對照表 (Map)，把「部位」當作鑰匙，對應到一串「動作清單」
    val exerciseDatabase: Map<String, List<Exercise>> = mapOf(
        "胸部 (Chest)" to listOf(
            Exercise("一般伏地挺身", "典型自體重量「推」動作，訓練胸大肌、前三角肌。"),
            Exercise("膝蓋伏地挺身", "適合初學者的降階推動動作。"),
            Exercise("上斜伏地挺身", "手放桌子或牆上，減輕負重。"),
            Exercise("下斜伏地挺身", "腳抬高，增加胸大肌上胸負荷。"),
            Exercise("寬距伏地挺身", "增加胸大肌外側刺激。"),
            Exercise("窄距伏地挺身", "增加肱三頭肌與胸肌內側刺激。")
        ),
        "背部 (Back)" to listOf(
            Exercise("超人式 (Superman)", "訓練脊柱伸肌與上背，預防下背痛。"),
            Exercise("俯臥 Y/T/W 抬手", "強化肩胛控制能力與中下斜方肌。"),
            Exercise("趴姿划船", "肘向後拉擠肩胛，模擬划船動作。"),
            Exercise("Bird-dog (鳥狗式)", "對側手腳伸展，訓練核心抗旋轉與背部穩定。"),
            Exercise("反向平板撐", "身體仰臥撐起，強化後側動力鏈。"),
            Exercise("牆上拉伸 + 等長出力", "無器材情境下的背部等長收縮。")
        ),
        "下肢 (股四頭/臀)" to listOf(
            Exercise("徒手深蹲", "下肢阻力訓練核心，多關節動作。"),
            Exercise("相撲深蹲", "站距加寬，增加大腿內側與臀部刺激。"),
            Exercise("弓箭步 (Lunge)", "單側下肢訓練，改善左右失衡。"),
            Exercise("保加利亞分腿蹲", "後腳放椅子上，高強度單側訓練。"),
            Exercise("臀橋 (Glute Bridge)", "喚醒臀大肌，改善久坐無力。"),
            Exercise("登階", "利用階梯或穩固椅子，訓練股四頭與臀肌。")
        ),
        "下肢 (腿後/小腿)" to listOf(
            Exercise("單腿硬舉 (徒手)", "訓練腿後側肌群與平衡控制。"),
            Exercise("腿後勾等長", "俯臥勾腳，感受腿後側收縮。"),
            Exercise("單腳提踵", "踮腳尖動作，強化小腿肌群。")
        ),
        "肩部與手臂" to listOf(
            Exercise("斜角伏地挺身 (Pike push-up)", "身體呈倒V型，將重心轉移至三角肌。"),
            Exercise("牆壁天使 (Wall angel)", "背靠牆滑動手臂，改善圓肩與活動度。"),
            Exercise("鑽石伏地挺身", "雙手併攏呈菱形，極大化肱三頭肌負荷。"),
            Exercise("椅上反向撐體 (Bench dip)", "利用床沿或椅子訓練肱三頭肌。"),
            Exercise("徒手等長彎舉", "另一手給予阻力，進行肱二頭肌等長收縮。")
        ),
        "核心 (Core)" to listOf(
            Exercise("平板支撐 (Plank)", "高安全性核心等長訓練，保護下背。"),
            Exercise("死蟲式 (Dead bug)", "仰臥四肢交替伸展，訓練深層核心。"),
            Exercise("側棒式 (Side plank)", "訓練側腹與抗側彎能力。"),
            Exercise("俄羅斯轉體 (Russian twist)", "訓練核心抗旋轉與腹外斜肌。")
        ),
        "全身有氧 (Full Body)" to listOf(
            Exercise("開合跳", "結合阻力與有氧，快速提高心率。"),
            Exercise("波比跳 (Burpee)", "全身性高強度間歇訓練(HIIT)首選。"),
            Exercise("登山者 (Mountain climber)", "強化核心同時具備有氧消耗。")
        )
    )

    // 取得所有部位的名稱清單 (用來顯示在第一個畫面的按鈕上)
    fun getAllBodyParts(): List<String> {
        return exerciseDatabase.keys.toList()
    }

    // 根據使用者選的部位，取得對應的動作清單 (用來顯示在第二個畫面的列表)
    fun getExercisesByPart(partName: String): List<Exercise> {
        return exerciseDatabase[partName] ?: emptyList()
    }
}