package com.justfitness.app

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

// 🏫 [類別] 教練審核預約頁面
class CoachBookingActivity : AppCompatActivity() {

    private lateinit var adapter: CoachBookingAdapter
    private lateinit var rvList: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_coach_booking) // 綁定剛剛建立的 layout

        // 1. 綁定清單元件
        rvList = findViewById(R.id.rvCoachBookings)
        rvList.layoutManager = LinearLayoutManager(this) // 設定為垂直清單

        // 2. 初始化 Adapter
        // 定義當按鈕被按下去時要做什麼 (handleAction)
        adapter = CoachBookingAdapter(listOf()) { booking, isAccepted ->
            handleAction(booking, isAccepted)
        }
        rvList.adapter = adapter

        // 3. 載入資料
        loadData()
    }

    // 📥 [函式] 從資料庫撈取待審核的單子
    private fun loadData() {
        // filter: 只抓出狀態是 "Pending" 的單子
        val pendingList = MockDB.bookings.filter { it.status == "Pending" }

        // 更新畫面
        adapter.updateList(pendingList)

        // 如果完全沒資料，顯示提示
        if (pendingList.isEmpty()) {
            Toast.makeText(this, "目前沒有待審核的預約", Toast.LENGTH_SHORT).show()
        }
    }

    // ⚙️ [函式] 處理接受/拒絕邏輯
    private fun handleAction(booking: Booking, isAccepted: Boolean) {
        // 1. 去 MockDB 找這筆單子
        val target = MockDB.bookings.find { it.id == booking.id }

        if (target != null) {
            // 2. 修改狀態 (Confirmed 或 Rejected)
            target.status = if (isAccepted) "Confirmed" else "Rejected"

            // 3. 顯示結果
            val msg = if (isAccepted) "已接受 ${booking.studentName} 的預約" else "已拒絕預約"
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()

            // 4. 重新整理清單 (處理完的單子會消失)
            loadData()
        }
    }
}