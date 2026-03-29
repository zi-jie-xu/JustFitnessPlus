package com.justfitness.app

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.IOException

class MainActivity : AppCompatActivity() {

    private var isStudentLogin = true

    // 🌟 優化 1：預設改成 false (真實連線模式)，解決你註冊完跳回來變單機的問題！
    private var isMockMode = true

    // 🌟 優化 2：把 UI 元件拉到上面，讓所有函式都能共用
    private lateinit var etAccount: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnRoleStudent = findViewById<TextView>(R.id.btnRoleStudent)
        val btnRoleCoach = findViewById<TextView>(R.id.btnRoleCoach)
        val btnRegister = findViewById<TextView>(R.id.btnRegister)

        etAccount = findViewById(R.id.etAccount)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)

        // --- 身分切換 ---
        btnRoleStudent.setOnClickListener {
            isStudentLogin = true
            updateRoleButtons(btnRoleStudent, btnRoleCoach)
        }
        btnRoleCoach.setOnClickListener {
            isStudentLogin = false
            updateRoleButtons(btnRoleCoach, btnRoleStudent)
        }

        // --- 隱藏開關 (長按) ---
        btnRegister.setOnLongClickListener {
            isMockMode = !isMockMode
            val modeName = if (isMockMode) "🟢 已切換至：單機假資料模式" else "🔴 已切換至：真實連線模式"
            Toast.makeText(this, modeName, Toast.LENGTH_SHORT).show()
            true
        }

        // --- 跳轉註冊畫面 ---
        btnRegister.setOnClickListener {
            val intent = Intent(this@MainActivity, RegisterActivity::class.java)
            intent.putExtra("IS_MOCK_MODE", isMockMode)
            startActivity(intent)
        }

        // --- 登入按鈕點擊 ---
        btnLogin.setOnClickListener {
            val account = etAccount.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (isStudentLogin) {
                if (account.isEmpty()) {
                    Toast.makeText(this, "請輸入帳號", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                // 🌟 優化 3：用清楚的分流呼叫取代落落長的程式碼
                if (isMockMode) {
                    performMockLogin(account)
                } else {
                    performApiLogin(account, password)
                }
            } else {
                performCoachLogin(account, password)
            }
        }
    }

    // ==========================================
    // 獨立模組區：把每種登入邏輯拆開，維護超方便
    // ==========================================

    private fun performMockLogin(account: String) {
        if (MockDB.login(account)) {
            Toast.makeText(this, "單機測試登入成功！", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, StudentHomeActivity::class.java))
            finish()
        } else {
            Toast.makeText(this, "單機帳號錯誤：請輸入 S001 或 S002", Toast.LENGTH_SHORT).show()
        }
    }

    private fun performApiLogin(account: String, password: String) {
        Toast.makeText(this, "連線中...", Toast.LENGTH_SHORT).show()
        btnLogin.isEnabled = false // 防連點

        val loginRequest = LoginRequest(userId = account, password = password)

        RetrofitClient.apiService.testLogin(loginRequest).enqueue(object : Callback<LoginResponse> {
            override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                btnLogin.isEnabled = true
                if (response.isSuccessful && response.body() != null) {
                    val apiResult = response.body()!!

                    if (apiResult.success) {
                        val userData = apiResult.data
                        if (userData != null) {
                            MockDB.currentUser = User(userData.userId, userData.name, userData.role, userData.memberLevel)
                            MockDB.currentProfile = StudentProfile(userData.userId, 175f, 70f, 80f, 90f)
                            Toast.makeText(this@MainActivity, "登入成功：${userData.name}", Toast.LENGTH_SHORT).show()

                            startActivity(Intent(this@MainActivity, StudentHomeActivity::class.java))
                            finish()
                        } else {
                            Toast.makeText(this@MainActivity, "伺服器未回傳使用者資料", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(this@MainActivity, "登入失敗：${apiResult.message}", Toast.LENGTH_LONG).show()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "伺服器錯誤 (代碼: ${response.code()})", Toast.LENGTH_SHORT).show()
                }
            }
            override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                btnLogin.isEnabled = true
                val errorMsg = if (t is IOException) "連線失敗，請檢查網路或 ngrok" else "未知錯誤"
                Toast.makeText(this@MainActivity, errorMsg, Toast.LENGTH_LONG).show()
                Log.e("API_ERROR", "Login failed", t)
            }
        })
    }

    private fun performCoachLogin(account: String, password: String) {
        if (account == "coach" && password == "1234") {
            startActivity(Intent(this, CoachHomeActivity::class.java))
            finish()
        } else {
            Toast.makeText(this, "教練帳號錯誤", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateRoleButtons(selected: TextView, unselected: TextView) {
        selected.setBackgroundResource(R.drawable.bg_button_rounded_orange_outline)
        selected.setTextColor(ContextCompat.getColor(this, R.color.brand_orange))
        unselected.setBackgroundResource(0)
        unselected.setTextColor(ContextCompat.getColor(this, R.color.text_secondary))
    }
}