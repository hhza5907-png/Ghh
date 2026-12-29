package com.example.clearonlaunch

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // إنشاء واجهة بسيطة جداً تدل على نظافة الجهاز
        val textView = TextView(this).apply {
            text = "تم مسح جميع البيانات بنجاح.\n\nجهازك الآن نظيف تماماً."
            textSize = 20f
            setPadding(30, 30, 30, 30)
            gravity = android.view.Gravity.CENTER
        }

        setContentView(textView)
    }
}
