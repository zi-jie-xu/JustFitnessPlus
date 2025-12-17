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

        val etName = findViewById<EditText>(R.id.etName)
        val etHeight = findViewById<EditText>(R.id.etHeight)
        val etWeight = findViewById<EditText>(R.id.etWeight)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val name = etName.text.toString()
            val height = etHeight.text.toString()
            val weight = etWeight.text.toString()

            if (name.isNotEmpty() && height.isNotEmpty() && weight.isNotEmpty()) {
                // 1. 儲存資料到本機 (模擬資料庫)
                val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
                with(sharedPref.edit()) {
                    putString("USER_NAME", name)       // 存名字
                    putString("USER_HEIGHT", height)   // 存身高
                    putString("USER_WEIGHT", weight)   // 存體重
                    putBoolean("IS_SETUP_DONE", true)  // 標記：已經填過資料了
                    apply() // 存檔
                }

                // 2. 跳轉到學生首頁
                Toast.makeText(this, "資料建立完成！", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, StudentHomeActivity::class.java)
                startActivity(intent)
                finish() // 關閉此頁，不能按上一頁回來
            } else {
                Toast.makeText(this, "請填寫完整資訊", Toast.LENGTH_SHORT).show()
            }
        }
    }
}