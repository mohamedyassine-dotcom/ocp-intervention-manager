package com.ocp.app_ocp.ui.activities

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.ocp.app_ocp.R

class InterventionDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_intervention_detail)

        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)

        tvTitle.text = intent.getStringExtra("title")
        tvDescription.text = intent.getStringExtra("description")
        tvStatus.text = intent.getStringExtra("status")
    }
}

