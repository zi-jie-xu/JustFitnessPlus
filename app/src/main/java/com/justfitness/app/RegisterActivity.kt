package com.justfitness.app

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.IOException

class RegisterActivity : AppCompatActivity() {

    private var isRegisteringStudent = true // 預設為學生

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // 🌟 接收從 MainActivity 傳過來的測試模式開關！
        val isMockMode = intent.getBooleanExtra("IS_MOCK_MODE", true)

        val btnRoleStudent = findViewById<TextView>(R.id.btnRegRoleStudent)
        val btnRoleCoach = findViewById<TextView>(R.id.btnRegRoleCoach)

        // 這裡的 Email 欄位，我們現在用來裝朋友規定的短 ID (例如 S020)
        val etEmail = findViewById<EditText>(R.id.etRegEmail)
        val etPassword = findViewById<EditText>(R.id.etRegPassword)
        val etNickname = findViewById<EditText>(R.id.etRegNickname)
        val etPhone = findViewById<EditText>(R.id.etRegPhone)

        val btnSubmitRegister = findViewById<Button>(R.id.btnSubmitRegister)
        val tvBackToLogin = findViewById<TextView>(R.id.tvBackToLogin)

        // --- 1. 身分切換事件 ---
        btnRoleStudent.setOnClickListener {
            isRegisteringStudent = true
            btnRoleStudent.setBackgroundResource(R.drawable.bg_button_rounded_orange_outline)
            btnRoleStudent.setTextColor(Color.parseColor("#FF5722"))
            btnRoleCoach.setBackgroundResource(0)
            btnRoleCoach.setTextColor(Color.parseColor("#757575"))
        }

        btnRoleCoach.setOnClickListener {
            isRegisteringStudent = false
            btnRoleCoach.setBackgroundResource(R.drawable.bg_button_rounded_orange_outline)
            btnRoleCoach.setTextColor(Color.parseColor("#FF5722"))
            btnRoleStudent.setBackgroundResource(0)
            btnRoleStudent.setTextColor(Color.parseColor("#757575"))
        }

        // --- 2. 註冊送出邏輯 ---
        btnSubmitRegister.setOnClickListener {
            val accountId = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val nickname = etNickname.text.toString().trim()
            val phone = etPhone.text.toString().trim()

            // 轉換成朋友後端要的數字格式：0=學員, 1=教練
            val roleInt = if (isRegisteringStudent) 0 else 1

            // 🛡️ 防呆機制 1：檢查是否留白
            if (accountId.isEmpty() || password.isEmpty() || nickname.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "所有欄位都必須填寫喔！", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 🛡️ 防呆機制 2：檢查帳號長度 (配合朋友後端的 varchar(10) 限制)
            if (accountId.length > 10) {
                Toast.makeText(this, "帳號長度不可超過 10 碼！", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ==========================================
            // 🟢 單機假資料模式
            // ==========================================
            if (isMockMode) {
                Toast.makeText(this, "🟢 單機模式：模擬註冊成功！歡迎 $nickname", Toast.LENGTH_SHORT).show()
                finish() // 關閉註冊頁，回到登入頁
                return@setOnClickListener
            }

            // ==========================================
            // 🔴 真實 API 連線模式
            // ==========================================
            Toast.makeText(this, "註冊資料傳送中...", Toast.LENGTH_SHORT).show()
            btnSubmitRegister.isEnabled = false // 防連點

            // 📦 完美對應朋友的 JSON 格式
            val registerRequest = RegisterRequest(
                userId = accountId,
                password = password,
                nickname = nickname,
                role = roleInt,
                phone = phone
            )

            RetrofitClient.apiService.register(registerRequest).enqueue(object : Callback<RegisterResponse> {
                override fun onResponse(call: Call<RegisterResponse>, response: Response<RegisterResponse>) {
                    btnSubmitRegister.isEnabled = true

                    if (response.isSuccessful && response.body() != null) {
                        val apiResult = response.body()!!

                        if (apiResult.success) {
                            Toast.makeText(this@RegisterActivity, "🎉 註冊成功！請重新登入", Toast.LENGTH_LONG).show()
                            finish()
                        } else {
                            Toast.makeText(this@RegisterActivity, "註冊失敗：${apiResult.message}", Toast.LENGTH_LONG).show()
                        }
                    } else {
                        Toast.makeText(this@RegisterActivity, "伺服器錯誤 (代碼: ${response.code()})", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<RegisterResponse>, t: Throwable) {
                    btnSubmitRegister.isEnabled = true
                    val errorMsg = if (t is IOException) "網路連線失敗，請檢查 ngrok" else "未知的錯誤發生"
                    Toast.makeText(this@RegisterActivity, errorMsg, Toast.LENGTH_LONG).show()
                    Log.e("API_ERROR", "註冊失敗", t)
                }
            })
        }

        // --- 3. 返回登入 ---
        tvBackToLogin.setOnClickListener {
            finish()
        }
    }
}