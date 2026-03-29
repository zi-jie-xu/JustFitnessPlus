package com.justfitness.app

import android.graphics.Color
import android.graphics.PorterDuff
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CourseAdapter(
    private val courseList: List<Course>,
    private val onItemClick: (Course) -> Unit
) : RecyclerView.Adapter<CourseAdapter.CourseViewHolder>() {

    class CourseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvInfo: TextView = itemView.findViewById(R.id.tvDesc)
        val tvDifficulty: TextView = itemView.findViewById(R.id.tvDifficulty)
        val tvVipTag: TextView = itemView.findViewById(R.id.tvVipTag)
        val imgThumbnail: ImageView = itemView.findViewById(R.id.imgCourseThumbnail)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_course, parent, false)
        return CourseViewHolder(view)
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        val course = courseList[position]

        // 1. 設定文字
        holder.tvTitle.text = course.title
        holder.tvInfo.text = "${course.bodyPart} • ${course.durationMin} min • ${course.calories} kcal"
        holder.tvDifficulty.text = course.difficulty

        // 2. VIP 標籤顯示
        holder.tvVipTag.visibility = if (course.isPremium) View.VISIBLE else View.GONE

        // 3. 🔥【美化重點】根據部位自動換圖示與顏色
        // 這樣不用真的下載圖片，畫面也很有層次感
        val (iconRes, colorHex) = when (course.bodyPart) {
            "Abs" -> Pair(android.R.drawable.ic_menu_myplaces, "#4CAF50")   // 腹肌：綠色
            "Chest" -> Pair(android.R.drawable.ic_menu_edit, "#2196F3")     // 胸肌：藍色
            "Legs" -> Pair(android.R.drawable.ic_menu_compass, "#9C27B0")   // 腿部：紫色
            "Full" -> Pair(android.R.drawable.ic_menu_camera, "#FF9800")    // 燃脂：橘色
            else -> Pair(android.R.drawable.ic_menu_gallery, "#999999")
        }

        holder.imgThumbnail.setImageResource(iconRes)
        holder.imgThumbnail.setColorFilter(Color.parseColor(colorHex), PorterDuff.Mode.SRC_IN)
        // 設定圖片背景為淺色系的同色調 (透明度 20%)
        holder.imgThumbnail.background.setColorFilter(Color.parseColor(colorHex), PorterDuff.Mode.SRC_ATOP)
        holder.imgThumbnail.background.alpha = 50 // 讓背景淡淡的

        // 4. 設定難度文字顏色
        when (course.difficulty) {
            "Easy" -> holder.tvDifficulty.setTextColor(Color.parseColor("#4CAF50"))
            "Medium" -> holder.tvDifficulty.setTextColor(Color.parseColor("#FF9800"))
            "Hard" -> holder.tvDifficulty.setTextColor(Color.parseColor("#F44336"))
        }

        holder.itemView.setOnClickListener { onItemClick(course) }
    }

    override fun getItemCount(): Int {
        return courseList.size
    }
}