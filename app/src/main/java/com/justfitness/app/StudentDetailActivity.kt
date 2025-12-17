package com.justfitness.app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class StudentDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_detail)

        // 接收上一頁傳來的名字
        val studentName = intent.getStringExtra("STUDENT_NAME") ?: "學員"

        // 更新畫面上的名字
        val tvStudentName = findViewById<TextView>(R.id.tvStudentName)
        tvStudentName.text = studentName
    }
}