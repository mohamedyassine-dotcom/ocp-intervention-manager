package com.ocp.app_ocp.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ocp.app_ocp.R
import com.ocp.app_ocp.ui.fragments.DashboardFragment
import com.ocp.app_ocp.utils.SessionManager

class MainActivity : AppCompatActivity() {

    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sessionManager = SessionManager(this)

        // Check if user is logged in
        if (!sessionManager.isLoggedIn()) {
            // Redirect to LoginActivity
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
            return
        }

        // User is logged in, show main content
        setContentView(R.layout.activity_main)

        // Check if fragment_container exists to avoid NullPointerException
        val container = findViewById<androidx.fragment.app.FragmentContainerView>(R.id.fragment_container)
        if (container != null && savedInstanceState == null) {
            // Initialize a default Fragment (e.g., DashboardFragment) if not already present
            val fragment = supportFragmentManager.findFragmentById(R.id.fragment_container)
            if (fragment == null) {
                val initialFragment = DashboardFragment()
                supportFragmentManager.beginTransaction()
                    .add(R.id.fragment_container, initialFragment)
                    .commit()
            }
        }
    }
}
