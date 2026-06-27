package com.ocp.app_ocp.ui.activities

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.ocp.app_ocp.R
import com.ocp.app_ocp.data.repository.InterventionRepository
import com.ocp.app_ocp.model.Intervention
import com.ocp.app_ocp.utils.DateUtils
import kotlinx.coroutines.*

class AddInterventionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_intervention)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val spinnerStatus = findViewById<Spinner>(R.id.spinnerStatus)
        val spinnerPriority = findViewById<Spinner>(R.id.spinnerPriority)
        val btnSave = findViewById<Button>(R.id.btnSave)

        // Setup spinners
        val statusArray = arrayOf("Pending", "In Progress", "Completed")
        val priorityArray = arrayOf("Low", "Medium", "High")

        val statusAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusArray)
        val priorityAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, priorityArray)

        spinnerStatus.adapter = statusAdapter
        spinnerPriority.adapter = priorityAdapter

        // Set defaults
        spinnerStatus.setSelection(0) // Pending
        spinnerPriority.setSelection(2) // High

        btnSave.setOnClickListener {

            val intervention = Intervention(
                title = etTitle.text.toString(),
                description = etDescription.text.toString(),
                equipmentId = 1,
                technicianId = 1,
                date = DateUtils.getCurrentDate(),
                priority = spinnerPriority.selectedItem.toString(),
                status = spinnerStatus.selectedItem.toString()
            )

            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val repo = InterventionRepository(this@AddInterventionActivity)
                    repo.addIntervention(intervention)

                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@AddInterventionActivity, "Intervention added successfully", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@AddInterventionActivity, "Error adding intervention", Toast.LENGTH_SHORT).show()
                    }
                    e.printStackTrace()
                }
            }
        }
    }
}

