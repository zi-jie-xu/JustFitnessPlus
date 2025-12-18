package com.justfitness.app

import android.content.Intent // 記得要匯入 Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class PartSelectionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_part_selection)

        // 綁定按鈕
        findViewById<Button>(R.id.btnAbs).setOnClickListener { showCourse("Abs") }
        findViewById<Button>(R.id.btnChest).setOnClickListener { showCourse("Chest") }
        findViewById<Button>(R.id.btnLegs).setOnClickListener { showCourse("Legs") }
        findViewById<Button>(R.id.btnFull).setOnClickListener { showCourse("Full") }
    }

    // 這是唯一的 showCourse 方法
    private fun showCourse(part: String) {
        // 建立 Intent，告訴系統我要從 "這裡" 跳到 "CourseListActivity"
        val intent = Intent(this, CourseListActivity::class.java)

        // 順便帶一個包裹過去，告訴它我要看哪個部位
        intent.putExtra("BODY_PART", part)

        // 出發！
        startActivity(intent)
    }
}