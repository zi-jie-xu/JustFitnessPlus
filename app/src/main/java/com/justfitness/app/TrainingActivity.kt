package com.justfitness.app

import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback // 🔥 記得引入這個
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class TrainingActivity : AppCompatActivity() {

    // 定義 UI 元件
    private lateinit var tvCourseTitle: TextView
    private lateinit var tvTimer: TextView
    private lateinit var btnControl: Button
    private lateinit var btnExit: Button // 🔥 新按鈕
    private lateinit var tvFeedback: TextView
    private lateinit var imgAction: ImageView

    // 計時器變數
    private var timer: CountDownTimer? = null
    private var isRunning = false
    private var timeLeftInMillis: Long = 0
    private var initialDurationInMillis: Long = 0
    private var currentCourse: Course? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_training)

        // 1. 綁定 UI
        tvCourseTitle = findViewById(R.id.tvTrainingTitle)
        tvTimer = findViewById(R.id.tvTimer)
        btnControl = findViewById(R.id.btnControl)
        btnExit = findViewById(R.id.btnExit) // 🔥 綁定新按鈕
        tvFeedback = findViewById(R.id.tvFeedback)
        imgAction = findViewById(R.id.imgAction)

        // 2. 處理返回鍵邏輯 (修復報錯的新寫法)
        // 這是 Android 官方推薦的新方法，完全取代舊的 onBackPressed
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (isRunning) {
                    showExitDialog() // 如果正在計時，跳出嘲諷視窗
                } else {
                    finish() // 如果已經暫停或結束，直接離開
                }
            }
        })

        // 3. 🔥 設定「結束訓練」按鈕功能 (跟按返回鍵一樣)
        btnExit.setOnClickListener {
            showExitDialog()
        }

        // 4. 接收 CourseId 與初始化資料
        val courseId = intent.getStringExtra("COURSE_ID")
        currentCourse = MockDB.allCourses.find { it.courseId == courseId }

        if (currentCourse != null) {
            tvCourseTitle.text = currentCourse!!.title

            initialDurationInMillis = currentCourse!!.durationMin * 60 * 1000L
            timeLeftInMillis = initialDurationInMillis
            updateCountDownText()

            // 這裡可以依據 ID 換圖，目前先用預設圖
            imgAction.setImageResource(android.R.drawable.ic_menu_gallery)

            // 影片功能
            imgAction.setOnClickListener {
                val videoId = currentCourse!!.videoUrl
                playYoutubeVideo(videoId)
            }

            Toast.makeText(this, "💡 點擊上方圖片可觀看教學影片", Toast.LENGTH_LONG).show()
            startTimer()
        } else {
            Toast.makeText(this, "找不到課程資料", Toast.LENGTH_SHORT).show()
            finish()
        }

        // 暫停/繼續按鈕
        btnControl.setOnClickListener {
            if (isRunning) pauseTimer() else startTimer()
        }
    }

    private fun playYoutubeVideo(videoId: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube:$videoId"))
            startActivity(intent)
        } catch (e: Exception) {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("http://www.youtube.com/watch?v=$videoId"))
            startActivity(intent)
        }
        pauseTimer()
    }

    // --- 嘲諷視窗邏輯 ---
    private fun showExitDialog() {
        // 暫停計時
        pauseTimer()

        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_exit_confirm, null)
        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .setCancelable(false)
            .create()

        val btnContinue = dialogView.findViewById<Button>(R.id.btnContinue)
        val btnGiveUp = dialogView.findViewById<Button>(R.id.btnGiveUp)

        // 閉嘴，繼續練
        btnContinue.setOnClickListener {
            dialog.dismiss()
            startTimer()
            Toast.makeText(this, "很好！別讓脂肪得逞！🔥", Toast.LENGTH_SHORT).show()
        }

        // 對，我就爛
        btnGiveUp.setOnClickListener {
            dialog.dismiss()
            finish()
            Toast.makeText(this, "太可惜了... 你的脂肪勝利了 🏳️", Toast.LENGTH_LONG).show()
        }

        dialog.show()
    }

    // --- 計時器邏輯 ---
    private fun startTimer() {
        if (isRunning) return

        timer = object : CountDownTimer(timeLeftInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished
                updateCountDownText()
                updateMotivationalText()
            }

            override fun onFinish() {
                isRunning = false
                btnControl.text = "完成訓練"
                btnExit.text = "返回首頁" // 訓練完成後，結束按鈕變成返回首頁
                tvTimer.text = "00:00"
                tvFeedback.text = "恭喜完成！🎉"
                Toast.makeText(this@TrainingActivity, "訓練紀錄已儲存！", Toast.LENGTH_LONG).show()

                // 訓練完成後，點結束按鈕直接離開，不跳嘲諷
                btnExit.setOnClickListener { finish() }
            }
        }.start()

        isRunning = true
        btnControl.text = "暫停"
    }

    private fun pauseTimer() {
        timer?.cancel()
        isRunning = false
        btnControl.text = "繼續"
    }

    private fun updateCountDownText() {
        val minutes = (timeLeftInMillis / 1000) / 60
        val seconds = (timeLeftInMillis / 1000) % 60
        val timeFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)
        tvTimer.text = timeFormatted
    }

    private fun updateMotivationalText() {
        val progress = timeLeftInMillis.toFloat() / initialDurationInMillis.toFloat()
        tvFeedback.text = when {
            timeLeftInMillis < 10000 -> "🔥 最後衝刺！撐住啊！"
            progress < 0.3 -> "💦 汗水是脂肪的眼淚！堅持！"
            progress < 0.5 -> "💪 已經過半了！你很棒！"
            else -> "保持呼吸，專注核心感受..."
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}