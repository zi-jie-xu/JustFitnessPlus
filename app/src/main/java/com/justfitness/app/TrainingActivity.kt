package com.justfitness.app

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class TrainingActivity : AppCompatActivity() {

    // 定義 UI 元件變數
    private lateinit var tvCourseTitle: TextView
    private lateinit var tvTimer: TextView
    private lateinit var btnControl: Button
    private lateinit var tvFeedback: TextView

    // 計時器相關變數
    private var timer: CountDownTimer? = null
    private var isRunning = false
    private var timeLeftInMillis: Long = 0 // 剩餘時間 (毫秒)
    private var initialDurationInMillis: Long = 0 // 初始總時間 (用於計算進度)

    // 目前正在進行的課程
    private var currentCourse: Course? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_training)

        // 1. 綁定 UI 元件
        tvCourseTitle = findViewById(R.id.tvTrainingTitle)
        tvTimer = findViewById(R.id.tvTimer)
        btnControl = findViewById(R.id.btnControl)
        tvFeedback = findViewById(R.id.tvFeedback)

        // 2. 接收上一頁傳來的 CourseId
        val courseId = intent.getStringExtra("COURSE_ID")

        // 3. 根據 ID 去 MockDB 找課程資料
        // (這裡用了一個簡單的尋找方法，實際資料庫會用 SQL query)
        currentCourse = MockDB.allCourses.find { it.courseId == courseId }

        // 4. 初始化畫面
        if (currentCourse != null) {
            // 有找到課程：設定標題與時間
            tvCourseTitle.text = currentCourse!!.title
            // 將分鐘轉為毫秒 (例如 10分鐘 = 600000毫秒)
            initialDurationInMillis = currentCourse!!.durationMin * 60 * 1000L
            timeLeftInMillis = initialDurationInMillis
            updateCountDownText() // 更新畫面時間顯示

            // 自動開始計時
            startTimer()

        } else {
            // 沒找到課程 (防呆機制)
            Toast.makeText(this, "找不到課程資料", Toast.LENGTH_SHORT).show()
            finish() // 關閉頁面
        }

        // 5. 設定按鈕點擊事件 (暫停/繼續)
        btnControl.setOnClickListener {
            if (isRunning) {
                pauseTimer()
            } else {
                startTimer()
            }
        }
    }

    // --- 計時器邏輯 ---

    private fun startTimer() {
        // 建立一個新的倒數計時器 (總時間, 每隔多久跳一次)
        timer = object : CountDownTimer(timeLeftInMillis, 1000) {
            // 每一秒觸發一次
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished
                updateCountDownText()
                // 這裡未來可以加入語音回饋 (TTS)
                if (timeLeftInMillis < 5000 && timeLeftInMillis > 1000) {
                    tvFeedback.text = "加油！最後倒數！"
                }
            }

            // 倒數結束時觸發
            override fun onFinish() {
                isRunning = false
                btnControl.text = "完成訓練"
                tvTimer.text = "00:00"
                tvFeedback.text = "恭喜完成！🎉"

                // TODO: 這裡未來要寫入 TrainingLogs (訓練紀錄資料庫)
                Toast.makeText(this@TrainingActivity, "訓練紀錄已儲存！", Toast.LENGTH_LONG).show()
            }
        }.start()

        isRunning = true
        btnControl.text = "暫停"
        tvFeedback.text = "保持呼吸，專注核心感受..."
    }

    private fun pauseTimer() {
        timer?.cancel() // 取消計時器
        isRunning = false
        btnControl.text = "繼續"
        tvFeedback.text = "已暫停"
    }

    // 將毫秒轉為 "MM:SS" 格式的文字並顯示
    private fun updateCountDownText() {
        val minutes = (timeLeftInMillis / 1000) / 60
        val seconds = (timeLeftInMillis / 1000) % 60
        val timeFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)
        tvTimer.text = timeFormatted
    }

    // 頁面銷毀時，記得停止計時器，避免記憶體洩漏
    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}