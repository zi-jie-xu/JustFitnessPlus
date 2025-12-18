package com.justfitness.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private var isStudentLogin = true // 判斷目前是選 "我是學生" 還是 "我是教練"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 綁定 UI 元件
        val btnRoleStudent = findViewById<TextView>(R.id.btnRoleStudent)
        val btnRoleCoach = findViewById<TextView>(R.id.btnRoleCoach)
        val etAccount = findViewById<EditText>(R.id.etAccount)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<TextView>(R.id.btnRegister)

        // --- 1. 切換身分按鈕邏輯 ---
        btnRoleStudent.setOnClickListener {
            isStudentLogin = true
            updateRoleButtons(btnRoleStudent, btnRoleCoach)
        }

        btnRoleCoach.setOnClickListener {
            isStudentLogin = false
            updateRoleButtons(btnRoleCoach, btnRoleStudent)
        }

        // --- 2. 登入按鈕邏輯 (這裡是最重要的修改！) ---
        btnLogin.setOnClickListener {
            val account = etAccount.text.toString()
            val password = etPassword.text.toString()

            if (isStudentLogin) {
                // === 學生登入邏輯 ===

                if (account == "S002") {
                    // 情境 A：登入 VIP 帳號
                    MockDB.currentUser = MockDB.userVip
                    MockDB.currentProfile = MockDB.profileVip
                    Toast.makeText(this, "歡迎 VIP 會員：李大壯", Toast.LENGTH_SHORT).show()

                    // 跳轉到學生首頁
                    startActivity(Intent(this, StudentHomeActivity::class.java))
                    finish()

                } else if (account == "S001") {
                    // 情境 B：登入 一般 帳號
                    MockDB.currentUser = MockDB.userNormal
                    MockDB.currentProfile = MockDB.profileNormal
                    Toast.makeText(this, "歡迎回來：王小明", Toast.LENGTH_SHORT).show()

                    // 跳轉到學生首頁
                    startActivity(Intent(this, StudentHomeActivity::class.java))
                    finish()

                } else if (account == "student" && password == "1234") {
                    // 情境 C：舊的測試帳號 (保留著以防萬一，預設給一般身分)
                    MockDB.currentUser = MockDB.userNormal
                    MockDB.currentProfile = MockDB.profileNormal
                    startActivity(Intent(this, StudentHomeActivity::class.java))
                    finish()

                } else {
                    // 登入失敗
                    Toast.makeText(this, "帳號錯誤！請試試 S002 (VIP) 或 S001", Toast.LENGTH_LONG).show()
                }

            } else {
                // === 教練登入邏輯 (暫時先不動) ===
                if (account == "coach" && password == "1234") {
                    Toast.makeText(this, "教練登入成功", Toast.LENGTH_SHORT).show()
                    // startActivity(Intent(this, CoachHomeActivity::class.java))
                } else {
                    Toast.makeText(this, "教練帳號錯誤 (試試 coach / 1234)", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // 註冊按鈕 (暫時只有提示)
        btnRegister.setOnClickListener {
            Toast.makeText(this, "請直接登入 S002 體驗 VIP 功能", Toast.LENGTH_SHORT).show()
        }
    }

    // 輔助方法：改變按鈕外觀 (選中變橘色，沒選變灰色)
    private fun updateRoleButtons(selected: TextView, unselected: TextView) {
        // 選中的樣式
        selected.setBackgroundResource(R.drawable.bg_button_rounded_orange_outline)
        selected.setTextColor(ContextCompat.getColor(this, android.R.color.holo_orange_dark))

        // 沒選中的樣式 (這裡簡化處理，實際可能要設回透明或灰色)
        unselected.background = null
        unselected.setTextColor(ContextCompat.getColor(this, android.R.color.darker_gray))
    }
}