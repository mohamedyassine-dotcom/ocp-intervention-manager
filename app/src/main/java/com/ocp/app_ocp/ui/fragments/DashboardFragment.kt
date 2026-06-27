package com.ocp.app_ocp.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.*
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.button.MaterialButton
import com.ocp.app_ocp.R
import com.ocp.app_ocp.ui.activities.AddInterventionActivity
import com.ocp.app_ocp.ui.activities.DashboardActivity
import com.ocp.app_ocp.ui.activities.EquipementActivity
import com.ocp.app_ocp.viewmodel.DashboardViewModel

class DashboardFragment : Fragment() {

    private lateinit var viewModel: DashboardViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_dashboard, container, false)

        val tvTotal = view.findViewById<TextView>(R.id.tvTotal)
        val tvCompleted = view.findViewById<TextView>(R.id.tvCompleted)
        val tvPending = view.findViewById<TextView>(R.id.tvPending)

        // ...existing code...

        // Button references
        val btnAddIntervention = view.findViewById<MaterialButton>(R.id.btnAddIntervention)
        val btnViewInterventions = view.findViewById<MaterialButton>(R.id.btnViewInterventions)
        val btnViewEquipements = view.findViewById<MaterialButton>(R.id.btnViewEquipements)

        viewModel = ViewModelProvider(this)[DashboardViewModel::class.java]

        viewModel.loadStatistics(requireContext())

        viewModel.totalInterventions.observe(viewLifecycleOwner) {
            tvTotal.text = it.toString()
        }

        viewModel.completedInterventions.observe(viewLifecycleOwner) {
            tvCompleted.text = it.toString()
        }

        viewModel.pendingInterventions.observe(viewLifecycleOwner) {
            tvPending.text = it.toString()
        }

        // Button click listeners
        btnAddIntervention.setOnClickListener {
            val intent = Intent(requireContext(), AddInterventionActivity::class.java)
            startActivity(intent)
        }

        btnViewInterventions.setOnClickListener {
            val intent = Intent(requireContext(), DashboardActivity::class.java)
            startActivity(intent)
        }

        btnViewEquipements.setOnClickListener {
            val intent = Intent(requireContext(), EquipementActivity::class.java)
            startActivity(intent)
        }

        return view
    }
}

