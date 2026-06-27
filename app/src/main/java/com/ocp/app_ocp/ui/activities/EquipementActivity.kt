package com.ocp.app_ocp.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ocp.app_ocp.R
import com.ocp.app_ocp.ui.fragments.EquipementFragment

class EquipementActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_equipement)

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, EquipementFragment())
            .commit()
    }
}
