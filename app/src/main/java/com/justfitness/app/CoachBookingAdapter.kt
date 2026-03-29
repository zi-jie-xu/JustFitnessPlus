package com.justfitness.app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// 📋 [類別] 預約單列表適配器
// 負責將 Booking 資料轉換成 RecyclerView 可以顯示的介面
class CoachBookingAdapter(
    private var list: List<Booking>, // 接收資料來源 (一包預約單)
    private val onAction: (Booking, Boolean) -> Unit // 當按鈕按下時的回呼 (回傳：哪張單, 是否接受)
) : RecyclerView.Adapter<CoachBookingAdapter.Holder>() {

    // 🏗️ [Holder] 定義每一張卡片裡的元件 (對應 item_coach_booking.xml)
    class Holder(v: View) : RecyclerView.ViewHolder(v) {
        val tvInfo: TextView = v.findViewById(R.id.tvStudentInfo)
        val tvNote: TextView = v.findViewById(R.id.tvNote)
        val btnAccept: Button = v.findViewById(R.id.btnAccept)
        val btnReject: Button = v.findViewById(R.id.btnReject)
    }

    // 🎨 [Create] 建立畫面 (只會執行幾次，重複利用)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_coach_booking, parent, false)
        return Holder(v)
    }

    // ✏️ [Bind] 綁定資料 (每次滑動都會執行，更新內容)
    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = list[position]

        // 設定文字
        holder.tvInfo.text = "學生：${item.studentName}\n日期：${item.date} ${item.time}"
        holder.tvNote.text = "備註：${item.note}"

        // 設定按鈕點擊事件
        // true = 接受, false = 拒絕
        holder.btnAccept.setOnClickListener { onAction(item, true) }
        holder.btnReject.setOnClickListener { onAction(item, false) }
    }

    // 🔢 [Count] 告訴系統總共有幾筆資料
    override fun getItemCount(): Int = list.size

    // 🔄 [Update] 用來給 Activity 呼叫，更新清單內容
    fun updateList(newList: List<Booking>) {
        list = newList
        notifyDataSetChanged() // 通知畫面重畫
    }
}