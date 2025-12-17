package com.justfitness.app

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class WeeklyReportActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_weekly_report)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        btnBack.setOnClickListener { finish() }

        val layoutList = findViewById<LinearLayout>(R.id.layoutReportList)

        // 生成假資料
        // 顏色使用稍微柔和一點的色調，配合整體風格
        addRecordItem(layoutList, "週五 (今天)", "腹肌核心撕裂者", "30 min", "250", "#FF9800") // 橘
        addRecordItem(layoutList, "週三 12/13", "15分鐘宿舍減脂", "15 min", "120", "#2196F3") // 藍
        addRecordItem(layoutList, "週一 12/11", "有氧耐力跑", "45 min", "350", "#4CAF50") // 綠
        addRecordItem(layoutList, "週日 12/10", "睡前伸展", "20 min", "80", "#9C27B0")   // 紫
    }

    private fun addRecordItem(container: LinearLayout, date: String, title: String, time: String, kcal: String, colorHex: String) {

        // 1. 卡片外框 (白底 + 輕微陰影)
        val card = CardView(this)
        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.bottomMargin = 24
        card.layoutParams = params
        card.radius = 24f
        card.cardElevation = 4f // 陰影不用太大，看起來比較清爽
        card.setCardBackgroundColor(Color.WHITE) // 強制白底

        // 2. 內部佈局
        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        row.gravity = Gravity.CENTER_VERTICAL
        row.setPadding(40, 40, 40, 40)

        // 3. 左邊圖示 (維持原本邏輯，但顏色會很跳)
        val iconBox = TextView(this)
        val iconParams = LinearLayout.LayoutParams(120, 120)
        iconBox.layoutParams = iconParams
        iconBox.text = title.take(1)
        iconBox.textSize = 20f
        iconBox.gravity = Gravity.CENTER
        iconBox.setTextColor(Color.WHITE)
        iconBox.typeface = android.graphics.Typeface.DEFAULT_BOLD

        val drawable = android.graphics.drawable.GradientDrawable()
        drawable.shape = android.graphics.drawable.GradientDrawable.OVAL
        drawable.setColor(Color.parseColor(colorHex))
        iconBox.background = drawable

        // 4. 中間文字區
        val textArea = LinearLayout(this)
        textArea.orientation = LinearLayout.VERTICAL
        val textParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        textParams.marginStart = 32
        textArea.layoutParams = textParams

        val tvTitle = TextView(this)
        tvTitle.text = title
        tvTitle.textSize = 16f
        tvTitle.setTextColor(Color.parseColor("#333333")) // 深灰
        tvTitle.typeface = android.graphics.Typeface.DEFAULT_BOLD

        val tvDate = TextView(this)
        tvDate.text = "$date · $time"
        tvDate.textSize = 13f
        tvDate.setTextColor(Color.parseColor("#888888")) // 淺灰
        tvDate.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply { topMargin = 8 }

        textArea.addView(tvTitle)
        textArea.addView(tvDate)

        // 5. 右邊卡路里 (改成橘色，呼應品牌色)
        val tvKcal = TextView(this)
        tvKcal.text = "-$kcal"
        tvKcal.textSize = 18f
        tvKcal.setTextColor(Color.parseColor("#FF9800")) // 改回品牌橘
        tvKcal.typeface = android.graphics.Typeface.DEFAULT_BOLD

        val tvUnit = TextView(this)
        tvUnit.text = "kcal"
        tvUnit.textSize = 12f
        tvUnit.setTextColor(Color.parseColor("#FF9800")) // 改回品牌橘

        val kcalArea = LinearLayout(this)
        kcalArea.orientation = LinearLayout.VERTICAL
        kcalArea.gravity = Gravity.END
        kcalArea.addView(tvKcal)
        kcalArea.addView(tvUnit)

        row.addView(iconBox)
        row.addView(textArea)
        row.addView(kcalArea)

        card.addView(row)
        container.addView(card)
    }
}