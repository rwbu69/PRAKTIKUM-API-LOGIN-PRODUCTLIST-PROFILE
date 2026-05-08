package com.example.k2_latihanapi.session

import android.content.Context
import android.content.SharedPreferences


class SessionManager(context: Context) {
    private var prefs: SharedPreferences =
        context.getSharedPreferences(
            "AppPrefs",
            Context.MODE_PRIVATE
        )

    fun saveAuthToken(accessToken: String){
        val editor = prefs.edit()
        editor.putString("USER_TOKEN", accessToken)
        editor.apply()
    }

    fun saveUser(name: String, email: String){
        val editor = prefs.edit()
        editor.putString("USER_NAME", name)
        editor.putString("USER_MAIL", email)
        editor.apply()
    }

    fun getAuthToken(): String?{
        return prefs.getString("USER_TOKEN", null)
    }

    fun getUserName(): String? = prefs.getString("USER_NAME", null)
    fun getUserMail(): String? = prefs.getString("USER_MAIL", null)

    fun clearSession(){
        prefs.edit().clear().apply()
    }
}