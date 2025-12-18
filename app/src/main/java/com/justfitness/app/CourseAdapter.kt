package com.justfitness.app

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// 定義 Adapter，接收資料並處理點擊
class CourseAdapter(
    private val courseList: List<Course>,
    private val onItemClick: (Course) -> Unit
) : RecyclerView.Adapter<CourseAdapter.CourseViewHolder>() {

    // 抓住 XML 裡的元件
    class CourseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvCourseTitle)
        val tvInfo: TextView = itemView.findViewById(R.id.tvCourseInfo)
        val tvDifficulty: TextView = itemView.findViewById(R.id.tvDifficulty)
        val tvVipTag: TextView = itemView.findViewById(R.id.tvVipTag)
        // 圖片目前先用預設的，之後可以根據課程類型換圖
        val imgThumbnail: ImageView = itemView.findViewById(R.id.imgCourseThumbnail)
    }

    // 建立畫面樣板
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_course, parent, false)
        return CourseViewHolder(view)
    }

    // 綁定資料 (把資料填入格子)
    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        val course = courseList[position]

        // 設定標題與資訊
        holder.tvTitle.text = course.title
        holder.tvInfo.text = "${course.durationMin} 分鐘 • ${course.calories} kcal"
        holder.tvDifficulty.text = course.difficulty

        // 處理 VIP 標籤顯示
        if (course.isPremium) {
            holder.tvVipTag.visibility = View.VISIBLE
        } else {
            holder.tvVipTag.visibility = View.GONE
        }

        // 設定難度顏色
        when (course.difficulty) {
            "Easy" -> holder.tvDifficulty.setTextColor(Color.parseColor("#4CAF50")) // 綠
            "Medium" -> holder.tvDifficulty.setTextColor(Color.parseColor("#FF9800")) // 橘
            "Hard" -> holder.tvDifficulty.setTextColor(Color.parseColor("#F44336")) // 紅
        }

        // 設定點擊事件
        holder.itemView.setOnClickListener {
            onItemClick(course)
        }
    }

    // 告訴列表有幾筆資料
    override fun getItemCount(): Int {
        return courseList.size
    }
}