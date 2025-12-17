package com.justfitness.app

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.CalendarView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView // 記得要引用這個
import java.util.Calendar

class PlanActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_plan)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val calendarView = findViewById<CalendarView>(R.id.calendarView)
        val tvDateTitle = findViewById<TextView>(R.id.tvDateTitle)
        val layoutTasks = findViewById<LinearLayout>(R.id.layoutTasks)

        btnBack.setOnClickListener { finish() }

        // 初始化顯示今天
        val today = Calendar.getInstance()
        updateTaskState(today.get(Calendar.YEAR), today.get(Calendar.MONTH), today.get(Calendar.DAY_OF_MONTH), layoutTasks, tvDateTitle)

        // 監聽日期改變
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            updateTaskState(year, month, dayOfMonth, layoutTasks, tvDateTitle)
        }
    }

    private fun updateTaskState(year: Int, month: Int, day: Int, container: LinearLayout, titleView: TextView) {
        titleView.text = "${month + 1}月${day}日 的訓練"
        container.removeAllViews()

        val todayCal = Calendar.getInstance()
        val isToday = (year == todayCal.get(Calendar.YEAR) &&
                month == todayCal.get(Calendar.MONTH) &&
                day == todayCal.get(Calendar.DAY_OF_MONTH))

        // 假資料邏輯
        if (isToday) {
            addTaskCard(container, "核心撕裂者", "30 分鐘 • 中強度", false)
            addTaskCard(container, "跑前熱身", "10 分鐘 • 低強度", true)
        } else if (day % 2 != 0) {
            addTaskCard(container, "有氧耐力跑", "45 分鐘 • 戶外", false)
            addTaskCard(container, "伸展放鬆", "15 分鐘 • 恢復", false)
        } else {
            // 休息日樣式
            val restView = TextView(this)
            restView.text = "💤 休息是為了走更長遠的路"
            restView.textSize = 16f
            restView.gravity = Gravity.CENTER
            restView.setPadding(0, 100, 0, 0)
            restView.setTextColor(Color.parseColor("#999999"))
            container.addView(restView)
        }
    }

    // --- 重點改動：用程式碼畫出漂亮的卡片 ---
    private fun addTaskCard(container: LinearLayout, title: String, subTitle: String, isDone: Boolean) {

        // 1. 外層用 CardView 做圓角陰影
        val card = CardView(this)
        val cardParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        cardParams.setMargins(0, 0, 0, 30) // 卡片間距
        card.layoutParams = cardParams
        card.radius = 24f // 圓角
        card.cardElevation = 6f // 陰影深度
        card.setContentPadding(0, 0, 0, 0) // 清除內距，為了做側邊條

        if (isDone) {
            card.alpha = 0.5f // 完成的變半透明
        }

        // 2. 內部容器 (水平排列：左邊色條 + 右邊內容)
        val innerLayout = LinearLayout(this)
        innerLayout.orientation = LinearLayout.HORIZONTAL
        innerLayout.weightSum = 10f

        // 3. 左側裝飾條 (橘色)
        val stripe = TextView(this)
        stripe.layoutParams = LinearLayout.LayoutParams(15, LinearLayout.LayoutParams.MATCH_PARENT)
        stripe.setBackgroundColor(Color.parseColor("#FF9800")) // 品牌橘

        // 4. 右側文字區
        val textLayout = LinearLayout(this)
        textLayout.orientation = LinearLayout.VERTICAL
        textLayout.setPadding(40, 40, 40, 40)
        textLayout.layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 10f)

        val tvTitle = TextView(this)
        tvTitle.text = title
        tvTitle.textSize = 18f
        tvTitle.typeface = Typeface.DEFAULT_BOLD
        tvTitle.setTextColor(Color.parseColor("#333333"))

        val tvSub = TextView(this)
        tvSub.text = subTitle
        tvSub.textSize = 14f
        tvSub.setTextColor(Color.parseColor("#888888"))
        tvSub.setPadding(0, 8, 0, 0)

        // 5. 如果完成了，加個勾勾圖示
        if (isDone) {
            tvTitle.text = "$title  (已完成 ✅)"
            stripe.setBackgroundColor(Color.parseColor("#4CAF50")) // 完成變成綠條
        }

        // 組裝
        textLayout.addView(tvTitle)
        textLayout.addView(tvSub)

        innerLayout.addView(stripe)
        innerLayout.addView(textLayout)

        card.addView(innerLayout)
        container.addView(card)
    }
}