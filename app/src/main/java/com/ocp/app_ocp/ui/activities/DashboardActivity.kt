package com.ocp.app_ocp.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ocp.app_ocp.R
import com.ocp.app_ocp.ui.fragments.InterventionListFragment

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Load InterventionListFragment into the container
        supportFragmentManager.beginTransaction()
            .replace(R.id.dashboardContainer, InterventionListFragment())
            .commit()
    }
}