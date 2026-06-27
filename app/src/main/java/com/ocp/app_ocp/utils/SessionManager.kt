package com.ocp.app_ocp.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_REMEMBER_ME = "remember_me"
        private const val KEY_USER_NAME = "user_name"
    }

    /**
     * Save login session
     */
    fun saveLoginSession(email: String, name: String? = null, rememberMe: Boolean = false) {
        sharedPreferences.edit().apply {
            putBoolean(KEY_IS_LOGGED_IN, true)
            putString(KEY_USER_EMAIL, email)
            if (name != null) {
                putString(KEY_USER_NAME, name)
            }
            putBoolean(KEY_REMEMBER_ME, rememberMe)
            apply()
        }
    }

    /**
     * Check if user is logged in
     */
    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    /**
     * Get user email
     */
    fun getUserEmail(): String? {
        return sharedPreferences.getString(KEY_USER_EMAIL, null)
    }

    /**
     * Get user name
     */
    fun getUserName(): String? {
        return sharedPreferences.getString(KEY_USER_NAME, null)
    }

    /**
     * Check if "Remember me" is enabled
     */
    fun isRememberMeEnabled(): Boolean {
        return sharedPreferences.getBoolean(KEY_REMEMBER_ME, false)
    }

    /**
     * Logout user
     */
    fun logout() {
        sharedPreferences.edit().apply {
            putBoolean(KEY_IS_LOGGED_IN, false)
            putString(KEY_USER_EMAIL, null)
            putString(KEY_USER_NAME, null)
            if (!isRememberMeEnabled()) {
                putBoolean(KEY_REMEMBER_ME, false)
            }
            apply()
        }
    }

    /**
     * Clear all session data
     */
    fun clearSession() {
        sharedPreferences.edit().clear().apply()
    }
}

