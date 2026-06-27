package com.ocp.app_ocp.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ocp.app_ocp.R
import com.ocp.app_ocp.model.Equipement

class EquipementAdapter(
    private var equipements: List<Equipement>
) : RecyclerView.Adapter<EquipementAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val name: TextView = view.findViewById(R.id.tvName)
        val type: TextView = view.findViewById(R.id.tvType)
        val location: TextView = view.findViewById(R.id.tvLocation)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_equipement, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val equipement = equipements[position]

        holder.name.text = equipement.name
        holder.type.text = equipement.type
        holder.location.text = equipement.location
    }

    override fun getItemCount(): Int {
        return equipements.size
    }
}