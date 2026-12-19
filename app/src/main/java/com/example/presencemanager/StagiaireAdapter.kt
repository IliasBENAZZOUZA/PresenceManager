
package com.example.presencemanager

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StagiaireAdapter(
    private val stagiaires: MutableList<Stagiaire>
) : RecyclerView.Adapter<StagiaireAdapter.StagiaireViewHolder>() {

    class StagiaireViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val txtNom: TextView = itemView.findViewById(R.id.txtNomStagiaire)
        val btnPresent: Button = itemView.findViewById(R.id.btnPresent)
        val btnAbsent: Button = itemView.findViewById(R.id.btnAbsent)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StagiaireViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_stagiaire, parent, false)

        return StagiaireViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: StagiaireViewHolder,
        position: Int
    ) {
        val stagiaire = stagiaires[position]

        holder.txtNom.text = stagiaire.nom

        holder.btnPresent.setOnClickListener {
            stagiaire.estPresent = true
            notifyItemChanged(position)
        }

        holder.btnAbsent.setOnClickListener {
            stagiaire.estPresent = false
            notifyItemChanged(position)
        }

        holder.btnPresent.isEnabled = !stagiaire.estPresent
        holder.btnAbsent.isEnabled = stagiaire.estPresent
    }

    override fun getItemCount(): Int {
        return stagiaires.size
    }
}
