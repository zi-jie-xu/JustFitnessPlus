package com.justfitness.app

import android.content.Context
import android.content.Intent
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

        // 預設值
        etHeight.setText("175")
        etWeight.setText("70")
        etWaist.setText("80")
        etHip.setText("95")

        btnSave.setOnClickListener {
            val h = etHeight.text.toString().toFloatOrNull() ?: 0f
            val w = etWeight.text.toString().toFloatOrNull() ?: 0f
            val waist = etWaist.text.toString().toFloatOrNull() ?: 0f
            val hip = etHip.text.toString().toFloatOrNull() ?: 0f

            if (h == 0f || w == 0f) {
                Toast.makeText(this, "請填寫完整資料", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 1. 建立 User (只存帳號與身分)
            val newUser = User(
                userId = "S112424",
                name = "徐子捷",
                role = 0,
                memberLevel = 0, // 改成 0 是一般會員，改成 1 是 VIP
                accountStatus = 1
            )

            // 2. 建立 Profile (存體態數據)
            val newProfile = StudentProfile(
                userId = newUser.userId,
                height = h,
                weight = w,
                waist = waist,
                hip = hip
            )

            // 3. 存入 MockDB
            MockDB.currentUser = newUser
            MockDB.currentProfile = newProfile

            // 4. 顯示成功並跳轉
            Toast.makeText(this, "設定完成！", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, StudentHomeActivity::class.java))
            finish()
        }
    }
}