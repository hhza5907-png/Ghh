package com.example.clearonlaunch

import android.app.Application
import android.content.Context
import android.util.Log

class ClearApplication : Application() {

    companion object {
        private const val PREFS_NAME = "clear_state_prefs"
        private const val KEY_IS_FIRST_LAUNCH = "is_first_launch"
    }

    override fun onCreate() {
        super.onCreate()

        // التحقق مما إذا كان هذا هو التشغيل الأول
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val isFirstLaunch = prefs.getBoolean(KEY_IS_FIRST_LAUNCH, true)

        if (isFirstLaunch) {
            Log.d("ClearApp", "أول تشغيل! بدء عملية المسح...")
            performFullWipe()

            // تحديث الحالة لتكون المرة القادمة ليست الأولى
            prefs.edit().putBoolean(KEY_IS_FIRST_LAUNCH, false).apply()
            Log.d("ClearApp", "تمت عملية المسح بنجاح.")
        } else {
            Log.d("ClearApp", "التطبيق يعمل بشكل طبيعي (ليست المرة الأولى).")
        }
    }

    private fun performFullWipe() {
        // 1. مسح ملفات الكاش الداخلية
        getCacheDir()?.deleteRecursively()

        // 2. مسح الملفات الخاصة بالتطبيق (Files)
        getFilesDir()?.deleteRecursively()

        // 3. مسح قواعد البيانات الموجودة في الدليل الافتراضي
        databaseList().forEach { dbName ->
            deleteDatabase(dbName)
        }

        // 4. مسح ملفات الـ Shared Preferences
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().clear().apply()

        // إعادة كتابة حالة الإعداد لضمان عدم الدخول في حلقة لا نهائية
        getSharedPreferences("setup_state", Context.MODE_PRIVATE)
            .edit().putBoolean("setup_complete", true).apply()
    }
}
