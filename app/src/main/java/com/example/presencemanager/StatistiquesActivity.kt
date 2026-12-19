package com.example.presencemanager

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class StatistiquesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_statistiques)
        val vue = findViewById<ProgressionView>(R.id.progressionView)
        vue.setProgressionValeur(savedInstanceState?.getInt("progression") ?: 75)
        findViewById<Button>(R.id.btnPlus).setOnClickListener {
            vue.setProgressionValeur(vue.progression + 10)
        }
        findViewById<Button>(R.id.btnMoins).setOnClickListener {
            vue.setProgressionValeur(vue.progression - 10)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("progression", findViewById<ProgressionView>(R.id.progressionView).progression)
        super.onSaveInstanceState(outState)
    }
}