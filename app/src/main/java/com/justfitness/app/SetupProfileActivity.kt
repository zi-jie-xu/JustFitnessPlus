package com.justfitness.app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SetupProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_setup_profile)

        val etHeight = findViewById<EditText>(R.id.etHeight)
        val etWeight = findViewById<EditText>(R.id.etWeight)
        val etWaist = findViewById<EditText>(R.id.etWaist)
        val etHip = findViewById<EditText>(R.id.etHip)
        val btnSave = findViewById<Button>(R.id.btnSave)

        // 🔥 1. 讀取 MockDB 目前的資料 (自動填入欄位)
        val currentProfile = MockDB.currentProfile
        if (currentProfile != null) {
            etHeight.setText(currentProfile.height.toString())
            etWeight.setText(currentProfile.weight.toString())
            etWaist.setText(currentProfile.waist.toString())
            etHip.setText(currentProfile.hip.toString())
        }

        // 2. 儲存按鈕
        btnSave.setOnClickListener {
            val h = etHeight.text.toString().toFloatOrNull() ?: 0f
            val w = etWeight.text.toString().toFloatOrNull() ?: 0f
            val waist = etWaist.text.toString().toFloatOrNull() ?: 0f
            val hip = etHip.text.toString().toFloatOrNull() ?: 0f

            if (h == 0f || w == 0f) {
                Toast.makeText(this, "請填寫完整資料", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 🔥 3. 更新 MockDB 資料 (不建立新 User，只更新數值)
            val user = MockDB.currentUser
            if (user != null) {
                // 建立新的 Profile 物件 (因為 Kotlin data class 是不可變的，所以要用 copy 或 new)
                val updatedProfile = StudentProfile(
                    userId = user.userId,
                    height = h,
                    weight = w,
                    waist = waist,
                    hip = hip,
                    goal = "健康"
                )

                // 存回去
                MockDB.currentProfile = updatedProfile

                Toast.makeText(this, "資料更新成功！AI 將重新計算課表", Toast.LENGTH_LONG).show()

                // 關閉頁面，回到首頁 (首頁的 onResume 會自動刷新建議)
                finish()
            } else {
                Toast.makeText(this, "錯誤：找不到使用者", Toast.LENGTH_SHORT).show()
            }
        }
    }
}