package com.justfitness.app

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CourseListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_course_list)

        val bodyPart = intent.getStringExtra("BODY_PART") ?: "Full"
        val tvPageTitle = findViewById<TextView>(R.id.tvPageTitle)

        // 決定顯示內容
        val courseList = if (bodyPart == "AI_RECOMMEND") {
            tvPageTitle.text = "AI 專屬客製課表"
            // 🔥 修正：這裡現在可以讀取 profileNormal 了 (不再是 private)
            val profile = MockDB.currentProfile ?: MockDB.profileNormal
            MockDB.getAiRecommendations(profile)
        } else {
            tvPageTitle.text = when(bodyPart) {
                "Abs" -> "核心腹肌訓練"
                "Chest" -> "胸肌上肢訓練"
                "Legs" -> "臀腿下肢訓練"
                "Full" -> "全身燃脂訓練"
                else -> "訓練課程"
            }
            MockDB.getCoursesByPart(bodyPart)
        }

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewCourses)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 設定 Adapter
        val adapter = CourseAdapter(courseList) { selectedCourse ->
            // 🔥 修正：這裡加上 ?. 來處理空值，如果 user 是空的就當作等級 0
            val user = MockDB.currentUser
            val userLevel = user?.memberLevel ?: 0

            if (selectedCourse.isPremium && userLevel == 0) {
                Toast.makeText(this, "🔒 這是 VIP 專屬課程", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, TrainingActivity::class.java)
                intent.putExtra("COURSE_ID", selectedCourse.courseId)
                startActivity(intent)
            }
        }
        recyclerView.adapter = adapter
    }
}