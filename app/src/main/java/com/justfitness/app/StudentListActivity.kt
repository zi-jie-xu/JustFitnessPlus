package com.justfitness.app

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class StudentListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_list)

        val card1 = findViewById<LinearLayout>(R.id.cardStudent1)
        val card2 = findViewById<LinearLayout>(R.id.cardStudent2)
        val card3 = findViewById<LinearLayout>(R.id.cardStudent3)

        // 設定點擊事件：跳轉到詳情頁，並傳送學員姓名
        card1.setOnClickListener { openDetail("徐子捷", "優異") }
        card2.setOnClickListener { openDetail("王大明", "警告") }
        card3.setOnClickListener { openDetail("陳小美", "一般") }
    }

    private fun openDetail(name: String, status: String) {
        val intent = Intent(this, StudentDetailActivity::class.java)
        intent.putExtra("STUDENT_NAME", name)
        intent.putExtra("STATUS", status)
        startActivity(intent)
    }
}