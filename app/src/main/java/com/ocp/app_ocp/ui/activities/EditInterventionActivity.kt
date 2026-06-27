package com.ocp.app_ocp.ui.activities

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.ocp.app_ocp.R
import com.ocp.app_ocp.data.repository.InterventionRepository
import com.ocp.app_ocp.model.Intervention
import com.ocp.app_ocp.utils.DateUtils
import kotlinx.coroutines.*

class EditInterventionActivity : AppCompatActivity() {

    private var interventionId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_intervention)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val spinnerStatus = findViewById<Spinner>(R.id.spinnerStatus)
        val spinnerPriority = findViewById<Spinner>(R.id.spinnerPriority)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        // Get data from intent
        interventionId = intent.getIntExtra("intervention_id", 0)
        val title = intent.getStringExtra("title") ?: ""
        val description = intent.getStringExtra("description") ?: ""
        val status = intent.getStringExtra("status") ?: "Pending"
        val priority = intent.getStringExtra("priority") ?: "High"

        // Populate fields
        etTitle.setText(title)
        etDescription.setText(description)

        // Setup spinners
        val statusArray = arrayOf("Pending", "In Progress", "Completed")
        val priorityArray = arrayOf("Low", "Medium", "High")

        val statusAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusArray)
        val priorityAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, priorityArray)

        spinnerStatus.adapter = statusAdapter
        spinnerPriority.adapter = priorityAdapter

        // Set current values
        spinnerStatus.setSelection(statusArray.indexOf(status))
        spinnerPriority.setSelection(priorityArray.indexOf(priority))

        btnUpdate.setOnClickListener {
            val updatedIntervention = Intervention(
                id = interventionId,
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
                    val repo = InterventionRepository(this@EditInterventionActivity)
                    repo.updateIntervention(updatedIntervention)

                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@EditInterventionActivity, "Intervention updated successfully", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@EditInterventionActivity, "Error updating intervention", Toast.LENGTH_SHORT).show()
                    }
                    e.printStackTrace()
                }
            }
        }

        btnCancel.setOnClickListener {
            finish()
        }
    }
}

