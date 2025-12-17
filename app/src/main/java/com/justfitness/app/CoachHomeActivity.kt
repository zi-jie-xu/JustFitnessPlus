package com.justfitness.app

import android.content.Intent // 記得加入這行
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CoachHomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_coach_home)

        // 1. 綁定按鈕 (記得去 XML 確認 ID 是 btnStudentList)
        val btnStudentList = findViewById<Button>(R.id.btnStudentList)

        // 2. 設定點擊事件：跳轉到名單頁
        btnStudentList.setOnClickListener {
            val intent = Intent(this, StudentListActivity::class.java)
            startActivity(intent)
        }

        // (排課按鈕先不做，可以先放著不管)
    }
}