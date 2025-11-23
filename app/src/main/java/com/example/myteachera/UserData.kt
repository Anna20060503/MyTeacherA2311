package com.example.myteachera

import android.content.Context
import android.content.SharedPreferences

class UserData(context: Context) {
    private val sharedPreferences: SharedPreferences = context.getSharedPreferences("user_data", Context.MODE_PRIVATE)

    fun saveUser(email: String, password: String, fio: String, group: String) {
        val editor = sharedPreferences.edit()
        editor.putString("user_email", email)
        editor.putString("user_password", password)
        editor.putString("user_fio", fio)
        editor.putString("user_group", group)
        editor.putBoolean("is_logged_in", true)
        editor.apply()
    }

    fun checkLogin(email: String, password: String): Boolean {
        val savedEmail = sharedPreferences.getString("user_email", "")
        val savedPassword = sharedPreferences.getString("user_password", "")
        return email == savedEmail && password == savedPassword
    }

    fun getUserEmail(): String = sharedPreferences.getString("user_email", "") ?: ""
    fun getUserFio(): String = sharedPreferences.getString("user_fio", "") ?: ""
    fun getUserGroup(): String = sharedPreferences.getString("user_group", "") ?: ""
    fun isUserLoggedIn(): Boolean = sharedPreferences.getBoolean("is_logged_in", false)

    fun logout() {
        val editor = sharedPreferences.edit()
        editor.putBoolean("is_logged_in", false)
        editor.apply()
    }
}