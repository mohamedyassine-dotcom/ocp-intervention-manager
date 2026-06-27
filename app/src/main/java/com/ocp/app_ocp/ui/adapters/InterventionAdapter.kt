package com.ocp.app_ocp.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.ocp.app_ocp.R
import com.ocp.app_ocp.model.Intervention

class InterventionAdapter(
    private var interventions: List<Intervention>,
    private val onEdit: (Intervention) -> Unit = {},
    private val onDelete: (Intervention) -> Unit = {}
) : RecyclerView.Adapter<InterventionAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val title: TextView = view.findViewById(R.id.tvTitle)
        val date: TextView = view.findViewById(R.id.tvDate)
        val status: TextView = view.findViewById(R.id.tvStatus)
        val btnEdit: MaterialButton = view.findViewById(R.id.btnEdit)
        val btnDelete: MaterialButton = view.findViewById(R.id.btnDelete)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_intervention, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val intervention = interventions[position]

        holder.title.text = intervention.title
        holder.date.text = intervention.date
        holder.status.text = intervention.status

        holder.btnEdit.setOnClickListener {
            onEdit(intervention)
        }

        holder.btnDelete.setOnClickListener {
            onDelete(intervention)
        }
    }

    override fun getItemCount(): Int {
        return interventions.size
    }

    fun updateList(newList: List<Intervention>) {
        interventions = newList
        notifyDataSetChanged()
    }
}