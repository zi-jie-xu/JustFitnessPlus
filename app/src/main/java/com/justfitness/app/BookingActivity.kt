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
        // ... (前面的程式碼)

        btnConfirm.setOnClickListener {
            val time = spinnerTime.selectedItem.toString()
            val note = etNote.text.toString()

            // 1. 防呆檢查：如果 MockDB 裡沒有登入者，就不能預約 (避免程式崩潰)
            val currentUser = MockDB.currentUser
            if (currentUser == null) {
                Toast.makeText(this, "請先登入！", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 2. 產生 ID：這裡用 UUID 隨機產生一個不重複的編號，取前 8 碼即可
            // 例如：B-a1b2c3d4
            val bookingId = "B-" + java.util.UUID.randomUUID().toString().substring(0, 8)

            // 3. 建立預約單物件 (把資料包裝起來)
            val newBooking = Booking(
                id = bookingId,
                studentId = currentUser.userId,     // 抓目前登入者的 ID
                studentName = currentUser.name,     // 抓目前登入者的名字
                date = selectedDate.ifEmpty { "2025/01/01" }, // 如果沒選日期，給個預設值防止錯誤
                time = time,
                note = note,
                status = "Pending" // 剛建立時，狀態一定是「待審核」
            )

            // 4. 🔥 關鍵動作：把這張單子丟進 MockDB 的倉庫裡
            MockDB.bookings.add(newBooking)

            // 5. 顯示成功訊息並關閉頁面
            Toast.makeText(this, "預約已送出！等待教練審核", Toast.LENGTH_LONG).show()
            finish()
        }
    }
}