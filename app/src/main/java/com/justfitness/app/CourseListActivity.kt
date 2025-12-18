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

        // 1. 接收上一頁傳來的 "部位" (例如 Abs)
        val bodyPart = intent.getStringExtra("BODY_PART") ?: "Full"

        // 2. 設定頁面標題
        val tvPageTitle = findViewById<TextView>(R.id.tvPageTitle)
        tvPageTitle.text = when(bodyPart) {
            "Abs" -> "核心腹肌訓練"
            "Chest" -> "胸肌上肢訓練"
            "Legs" -> "臀腿下肢訓練"
            "Full" -> "全身燃脂訓練"
            else -> "訓練課程"
        }

        // 返回按鈕功能
        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }

        // 3. 從 MockDB 拿資料
        val courseList = MockDB.getCoursesByPart(bodyPart)

        // 4. 設定 RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewCourses)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 5. 建立 Adapter 並處理點擊邏輯
        val adapter = CourseAdapter(courseList) { selectedCourse ->
            // --- 點擊課程後的邏輯 ---

            val user = MockDB.currentUser

            // 檢查 VIP 權限
            if (selectedCourse.isPremium && user.memberLevel == 0) {
                Toast.makeText(this, "🔒 這是 VIP 專屬課程，請升級解鎖！", Toast.LENGTH_LONG).show()
            } else {
                // 通過驗證，準備進入訓練
                Toast.makeText(this, "準備開始：${selectedCourse.title}", Toast.LENGTH_SHORT).show()

                // 在 CourseListActivity.kt 裡面找到這段 adapter 的設定

                // 5. 建立 Adapter 並處理點擊邏輯
                val adapter = CourseAdapter(courseList) { selectedCourse ->
                    // --- 點擊課程後的邏輯 ---

                    val user = MockDB.currentUser

                    // 檢查 VIP 權限
                    if (selectedCourse.isPremium && user.memberLevel == 0) {
                        Toast.makeText(this, "🔒 這是 VIP 專屬課程，請升級解鎖！", Toast.LENGTH_LONG).show()
                    } else {
                        // --- 修改這裡 ---
                        // 原本是 Toast: Toast.makeText(this, "準備開始...", Toast.LENGTH_SHORT).show()

                        // 現在改成：跳轉到訓練頁面，並把 CourseId 傳過去
                        val intent = Intent(this, TrainingActivity::class.java)
                        // 放入關鍵資料：課程 ID
                        intent.putExtra("COURSE_ID", selectedCourse.courseId)
                        startActivity(intent)
                    }
                }
            }
        }

        recyclerView.adapter = adapter
    }
}