package com.justfitness.app

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    // 紀錄目前選中的身分 (true = 學生, false = 教練)
    private var isStudent = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- 1. 綁定介面元件 ---
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        // 輸入框 (記得 XML 裡要有這兩個 ID: etEmail, etPassword)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        // 膠囊開關元件
        val containerStudent = findViewById<LinearLayout>(R.id.containerStudent)
        val containerCoach = findViewById<LinearLayout>(R.id.containerCoach)
        val tvStudent = findViewById<TextView>(R.id.tvStudent)
        val tvCoach = findViewById<TextView>(R.id.tvCoach)

        // --- 2. 處理「身分切換」 ---
        containerStudent.setOnClickListener {
            if (!isStudent) {
                isStudent = true
                updateRoleUi(containerStudent, containerCoach, tvStudent, tvCoach, true)
            }
        }

        containerCoach.setOnClickListener {
            if (isStudent) {
                isStudent = false
                updateRoleUi(containerStudent, containerCoach, tvStudent, tvCoach, false)
            }
        }

        // --- 3. 處理「登入按鈕」 (特定帳號邏輯在這裡！) ---
        btnLogin.setOnClickListener {
            val inputAccount = etEmail.text.toString().trim()
            val inputPassword = etPassword.text.toString().trim()

            // 準備存檔工具
            val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
            val editor = sharedPref.edit()

            // ★★★ 特權帳號判斷邏輯 ★★★
            if (inputAccount == "student" && inputPassword == "1234") {
                // 情境 1: 一般學生 (標準體重，想減脂)
                editor.putString("USER_NAME", "子捷")
                editor.putString("USER_GOAL", "減脂")
                editor.putFloat("USER_WEIGHT", 65.0f) // 標準
                performLogin(editor)

            } else if (inputAccount == "big" && inputPassword == "1234") {
                // 情境 2: 大體重學生 (AI 會推薦護膝運動)
                editor.putString("USER_NAME", "大壯")
                editor.putString("USER_GOAL", "減脂")
                editor.putFloat("USER_WEIGHT", 95.0f) // 過重 -> 觸發 AI 保護機制
                performLogin(editor)

            } else if (inputAccount == "muscle" && inputPassword == "1234") {
                // 情境 3: 增肌狂人 (AI 會推薦重訓)
                editor.putString("USER_NAME", "浩克")
                editor.putString("USER_GOAL", "增肌") // 增肌 -> 觸發 AI 力量課表
                editor.putFloat("USER_WEIGHT", 80.0f)
                performLogin(editor)

            } else if (inputAccount == "" || inputPassword == "") {
                Toast.makeText(this, "請輸入帳號密碼", Toast.LENGTH_SHORT).show()
            } else {
                // 登入失敗
                Toast.makeText(this, "帳號或密碼錯誤 (試試 student / 1234)", Toast.LENGTH_SHORT).show()
            }
        }

        // --- 4. 註冊點擊 ---
        tvRegister.setOnClickListener {
            startActivity(Intent(this, SetupProfileActivity::class.java))
        }
    }

    // 執行登入動作 (存檔 -> 跳轉)
    private fun performLogin(editor: android.content.SharedPreferences.Editor) {
        editor.apply() // 寫入資料

        Toast.makeText(this, "登入成功！正在生成 AI 課表...", Toast.LENGTH_SHORT).show()

        if (isStudent) {
            val intent = Intent(this, StudentHomeActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            // 教練頁面之後再做
            Toast.makeText(this, "教練功能開發中", Toast.LENGTH_SHORT).show()
        }
    }

    // 切換 UI 顏色
    private fun updateRoleUi(
        studentLayout: LinearLayout, coachLayout: LinearLayout,
        studentText: TextView, coachText: TextView,
        isStudentSelected: Boolean
    ) {
        if (isStudentSelected) {
            studentLayout.setBackgroundResource(R.drawable.bg_toggle_selected)
            studentText.setTextColor(ContextCompat.getColor(this, R.color.brand_orange))
            coachLayout.setBackgroundResource(0)
            coachText.setTextColor(Color.parseColor("#888888"))
        } else {
            coachLayout.setBackgroundResource(R.drawable.bg_toggle_selected)
            coachText.setTextColor(ContextCompat.getColor(this, R.color.brand_orange))
            studentLayout.setBackgroundResource(0)
            studentText.setTextColor(Color.parseColor("#888888"))
        }
    }
}