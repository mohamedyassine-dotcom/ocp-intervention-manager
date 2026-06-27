
package com.ocp.app_ocp.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ocp.app_ocp.R
import com.ocp.app_ocp.data.repository.InterventionRepository
import com.ocp.app_ocp.model.Intervention
import com.ocp.app_ocp.ui.adapters.InterventionAdapter
import com.ocp.app_ocp.ui.activities.EditInterventionActivity
import com.ocp.app_ocp.viewmodel.InterventionViewModel
import kotlinx.coroutines.*

class InterventionListFragment : Fragment() {

    private lateinit var viewModel: InterventionViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: InterventionAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_intervention_list, container, false)

        recyclerView = view.findViewById(R.id.recyclerInterventions)
        recyclerView.layoutManager = LinearLayoutManager(context)

        adapter = InterventionAdapter(
            emptyList(),
            onEdit = { intervention -> handleEditIntervention(intervention) },
            onDelete = { intervention -> handleDeleteIntervention(intervention) }
        )
        recyclerView.adapter = adapter

        viewModel = ViewModelProvider(this)[InterventionViewModel::class.java]

        viewModel.loadInterventions(requireContext())

        viewModel.interventions.observe(viewLifecycleOwner) {
            adapter.updateList(it)
        }

        return view
    }

    private fun handleEditIntervention(intervention: Intervention) {
        // Launch EditInterventionActivity with the intervention data
        val intent = Intent(requireContext(), EditInterventionActivity::class.java)
        intent.putExtra("intervention_id", intervention.id)
        intent.putExtra("title", intervention.title)
        intent.putExtra("description", intervention.description)
        intent.putExtra("status", intervention.status)
        intent.putExtra("priority", intervention.priority)
        intent.putExtra("date", intervention.date)
        startActivity(intent)
    }

    private fun handleDeleteIntervention(intervention: Intervention) {
        // Show confirmation dialog before deleting
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Intervention")
            .setMessage("Are you sure you want to delete this intervention?")
            .setPositiveButton("Delete") { _, _ ->
                deleteInterventionFromDatabase(intervention.id)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun deleteInterventionFromDatabase(interventionId: Int) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val repo = InterventionRepository(requireContext())
                repo.deleteIntervention(interventionId)

                withContext(Dispatchers.Main) {
                    Toast.makeText(requireContext(), "Intervention deleted successfully", Toast.LENGTH_SHORT).show()
                    // Reload the list
                    viewModel.loadInterventions(requireContext())
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(requireContext(), "Error deleting intervention", Toast.LENGTH_SHORT).show()
                }
                e.printStackTrace()
            }
        }
    }
}
