
package com.example.presencemanager

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class GroupesActivity : AppCompatActivity() {

    private lateinit var lvGroupes: ListView
    private lateinit var btnArrayAdapter: Button
    private lateinit var btnBaseAdapter: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_groupes)

        lvGroupes = findViewById(R.id.lvGroupes)
        btnArrayAdapter = findViewById(R.id.btnArrayAdapter)
        btnBaseAdapter = findViewById(R.id.btnBaseAdapter)

        btnArrayAdapter.setOnClickListener {
            afficherAvecArrayAdapter()
        }

        btnBaseAdapter.setOnClickListener {
            afficherAvecBaseAdapter()
        }

        afficherAvecBaseAdapter()
    }

    private fun afficherAvecArrayAdapter() {

        val groupes = listOf(
            "DEVAM201",
            "DEVAM202",
            "DEVAM203",
            "DEVAM204",
            "DEVAM205",
            "DEVAM206",
            "DEVAM207",
            "DEVAM208",
            "DEVAM209",
            "DEVAM210"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            groupes
        )

        lvGroupes.adapter = adapter

        lvGroupes.setOnItemClickListener { _, _, position, _ ->

            val nomGroupe = adapter.getItem(position)

            Toast.makeText(
                this,
                nomGroupe,
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun afficherAvecBaseAdapter() {

        val groupes = listOf(
            Groupe("DEVAM201", 24),
            Groupe("DEVAM202", 25),
            Groupe("DEVAM203", 23),
            Groupe("DEVAM204", 24),
            Groupe("DEVAM205", 26),
            Groupe("DEVAM206", 22),
            Groupe("DEVAM207", 25),
            Groupe("DEVAM208", 24),
            Groupe("DEVAM209", 23),
            Groupe("DEVAM210", 23)
        )

        val adapter = GroupeAdapter(this, groupes)

        lvGroupes.adapter = adapter

        lvGroupes.setOnItemClickListener { _, _, position, _ ->

            val groupe = adapter.getItem(position)

            AlertDialog.Builder(this)
                .setTitle(groupe.nom)
                .setMessage("Effectif: ${groupe.effectif} stagiaires")
                .setPositiveButton("OK", null)
                .show()
        }
    }
}
