package com.justfitness.app

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CoachSetupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_coach_setup)

        val etName = findViewById<EditText>(R.id.etCoachName)
        val etSpecialty = findViewById<EditText>(R.id.etSpecialty)
        val etExperience = findViewById<EditText>(R.id.etExperience)
        val etBio = findViewById<EditText>(R.id.etBio)
        val btnSubmit = findViewById<Button>(R.id.btnCoachSubmit)

        btnSubmit.setOnClickListener {
            val name = etName.text.toString()
            val specialty = etSpecialty.text.toString()
            val experience = etExperience.text.toString()
            val bio = etBio.text.toString()

            if (name.isNotEmpty() && specialty.isNotEmpty()) {
                // 儲存教練專屬資料
                val sharedPref = getSharedPreferences("CoachPrefs", Context.MODE_PRIVATE)
                with(sharedPref.edit()) {
                    putString("COACH_NAME", name)
                    putString("COACH_SPECIALTY", specialty)
                    putString("COACH_EXP", experience)
                    putString("COACH_BIO", bio)
                    putBoolean("IS_COACH_SETUP_DONE", true) // 標記：教練已註冊
                    apply()
                }

                Toast.makeText(this, "教練帳號啟用成功！", Toast.LENGTH_SHORT).show()

                // 跳轉到教練首頁
                val intent = Intent(this, CoachHomeActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "請至少填寫姓名與專長", Toast.LENGTH_SHORT).show()
            }
        }
    }
}