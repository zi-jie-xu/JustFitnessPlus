package com.justfitness.app

import android.net.Uri
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.TextView
import android.widget.VideoView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class TrainingActivity : AppCompatActivity() {

    private var timer: CountDownTimer? = null

    private val startTimeInMillis: Long = 5000
    private var timeLeftInMillis: Long = startTimeInMillis

    private lateinit var tvTimer: TextView
    private lateinit var videoView: VideoView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_training)

        videoView = findViewById(R.id.videoView)
        tvTimer = findViewById(R.id.tvTimer)
        val btnFinish = findViewById<Button>(R.id.btnFinish)

        val videoPath = "android.resource://" + packageName + "/" + R.raw.workout_video
        videoView.setVideoURI(Uri.parse(videoPath))

        videoView.setOnCompletionListener { videoView.start() }

        videoView.start()
        startTimer()

        btnFinish.setOnClickListener {
            showExitConfirmDialog()
        }
    }

    private fun startTimer() {
        timer = object : CountDownTimer(timeLeftInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished
                updateCountDownText()
            }

            override fun onFinish() {
                timeLeftInMillis = 0
                updateCountDownText()
                showCompletionDialog()
            }
        }.start()
    }

    private fun pauseTimer() {
        timer?.cancel()
    }

    private fun updateCountDownText() {
        val secondsRemaining = (timeLeftInMillis / 1000).toInt()
        tvTimer.text = String.format(Locale.US, "00:%02d", secondsRemaining)
    }

    private fun showCompletionDialog() {
        if (videoView.isPlaying) {
            videoView.pause()
        }

        AlertDialog.Builder(this)
            .setTitle("恭喜完成！🎉")
            .setMessage("您已完成訓練！\n本次消耗約 120 卡路里。")
            .setPositiveButton("太棒了") { _, _ ->
                finish()
            }
            .setCancelable(false)
            .show()
    }

    // --- 漂亮的自訂彈窗版本 ---
    private fun showExitConfirmDialog() {
        // 1. 暫停時間與影片
        pauseTimer()
        if (videoView.isPlaying) {
            videoView.pause()
        }

        // 2. 載入我們剛剛畫的 layout (dialog_exit_confirm)
        val dialogView = layoutInflater.inflate(R.layout.dialog_exit_confirm, null)

        // 3. 建立 Dialog
        val builder = AlertDialog.Builder(this)
        builder.setView(dialogView)
        builder.setCancelable(false) // 鎖定不讓點旁邊關閉

        val customDialog = builder.create()

        // 讓背景透明，這樣圓角才看得到 (不然會有白色方塊底)
        customDialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        // 4. 綁定按鈕事件 (從 dialogView 裡面找按鈕)
        val btnContinue = dialogView.findViewById<Button>(R.id.btnContinue)
        val btnGiveUp = dialogView.findViewById<Button>(R.id.btnGiveUp)

        // 按下「繼續訓練」
        btnContinue.setOnClickListener {
            startTimer()
            videoView.start()
            customDialog.dismiss() // 關閉視窗
        }

        // 按下「我要放棄」
        btnGiveUp.setOnClickListener {
            customDialog.dismiss()
            finish() // 離開頁面
        }

        customDialog.show()
    } // 這裡只有一個括號，正確！

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
} // 這是整個 Class 的結尾