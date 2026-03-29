package com.justfitness.app // 記得換成你的 package

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class PartSelectionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_part_selection)

        // 綁定畫面上的卡片
        val cardChest = findViewById<CardView>(R.id.cardChest)
        val cardBack = findViewById<CardView>(R.id.cardBack)
        val cardCore = findViewById<CardView>(R.id.cardCore)
        val cardLegs = findViewById<CardView>(R.id.cardLegs)

        // 設定點擊事件與動畫
        setupCardClick(cardChest, "胸部 (Chest)")
        setupCardClick(cardBack, "背部 (Back)")
        setupCardClick(cardCore, "核心 (Core)")
        setupCardClick(cardLegs, "下肢 (股四頭/臀)") // 對應我們剛剛寫的資料庫名稱
    }

    // 🌟 這個 Function 負責處理「彈跳動畫」跟「換頁」
    private fun setupCardClick(cardView: CardView, partName: String) {
        cardView.setOnClickListener { view ->
            // 1. 執行縮放彈跳動畫 (Pop 效果)
            view.animate()
                .scaleX(0.9f).scaleY(0.9f) // 先稍微縮小
                .setDuration(100)
                .withEndAction {
                    view.animate()
                        .scaleX(1.0f).scaleY(1.0f) // 再彈回原狀
                        .setDuration(100)
                        .withEndAction {
                            // 2. 動畫結束後，跳轉到「動作列表畫面」
                            goToExerciseList(partName)
                        }.start()
                }.start()
        }
    }

    // 換頁功能：把「使用者選了哪個部位」打包帶到下一頁
    private fun goToExerciseList(selectedPart: String) {
        // 假設你的下一頁叫做 ExerciseListActivity
        // val intent = Intent(this, ExerciseListActivity::class.java)
        // intent.putExtra("SELECTED_PART", selectedPart)
        // startActivity(intent)
    }
}