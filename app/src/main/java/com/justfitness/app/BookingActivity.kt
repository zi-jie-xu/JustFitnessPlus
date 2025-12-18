package com.justfitness.app

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CalendarView
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BookingActivity : AppCompatActivity() {

    private var selectedDate = "" // 用來存選到的日期

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        // 綁定 UI
        val calendarView = findViewById<CalendarView>(R.id.calendarView)
        val spinnerTime = findViewById<Spinner>(R.id.spinnerTime)
        val etNote = findViewById<EditText>(R.id.etNote)
        val btnConfirm = findViewById<Button>(R.id.btnConfirmBooking)

        // 1. 設定下拉選單 (預設幾個時段)
        val times = arrayOf("09:00 - 10:00", "10:30 - 11:30", "14:00 - 15:00", "19:00 - 20:00")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, times)
        spinnerTime.adapter = adapter

        // 2. 監聽日曆選擇
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            // 注意：month 是從 0 開始的，所以要 +1
            selectedDate = "$year/${month + 1}/$dayOfMonth"
        }

        // 3. 按下確認預約
        btnConfirm.setOnClickListener {
            val time = spinnerTime.selectedItem.toString()
            val note = etNote.text.toString()

            // 防呆：如果沒選日期，預設為今天
            if (selectedDate.isEmpty()) {
                selectedDate = "今日"
            }

            // 模擬送出資料到資料庫
            // TODO: 這裡未來會寫入 Bookings 資料表

            Toast.makeText(this, "預約成功！\n時間：$selectedDate $time", Toast.LENGTH_LONG).show()

            // 預約完成，關閉頁面回首頁
            finish()
        }
    }
}