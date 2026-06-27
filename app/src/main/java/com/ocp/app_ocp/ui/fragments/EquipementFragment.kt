package com.ocp.app_ocp.ui.fragments

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ocp.app_ocp.R
import com.ocp.app_ocp.ui.adapters.EquipementAdapter
import com.ocp.app_ocp.viewmodel.EquipementViewModel

class EquipementFragment : Fragment() {

    private lateinit var viewModel: EquipementViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: EquipementAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_equipement, container, false)

        recyclerView = view.findViewById(R.id.recyclerEquipements)
        recyclerView.layoutManager = LinearLayoutManager(context)

        adapter = EquipementAdapter(emptyList())
        recyclerView.adapter = adapter

        viewModel = ViewModelProvider(this)[EquipementViewModel::class.java]

        viewModel.loadEquipements(requireContext())

        viewModel.equipements.observe(viewLifecycleOwner) {
            adapter = EquipementAdapter(it)
            recyclerView.adapter = adapter
        }

        return view
    }
}

