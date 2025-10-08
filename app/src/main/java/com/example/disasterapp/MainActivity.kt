package com.example.disasterapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.disasterapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapterDisaster = DisasterAdapter(generateDummy()) { disaster ->
            Toast.makeText(
                this@MainActivity,
                "You clicked on ${disaster.nameDisaster}",
                Toast.LENGTH_SHORT
            ).show()
        }

        with(binding) {
            rvDisaster.apply {
                adapter = adapterDisaster
                layoutManager = GridLayoutManager(this@MainActivity, 2)
            }
        }
    }

    private fun generateDummy(): List<Disaster> {
        return listOf(
            Disaster(
                disasterIcon = R.drawable.ic_tsunami,
                nameDisaster = "Tsunami",
                disasterType = "Natural"
            ),
            Disaster(
                disasterIcon = R.drawable.ic_volcano,
                nameDisaster = "Volcanic Eruption",
                disasterType = "Natural"
            ),
            Disaster(
                disasterIcon = R.drawable.ic_earthquake,
                nameDisaster = "Earthquake",
                disasterType = "Natural"
            ),
            Disaster(
                disasterIcon = R.drawable.ic_flood,
                nameDisaster = "Flood",
                disasterType = "Natural"
            ),
            Disaster(
                disasterIcon = R.drawable.ic_fire,
                nameDisaster = "Fire",
                disasterType = "Natural"
            ),
            Disaster(
                disasterIcon = R.drawable.ic_nuclear,
                nameDisaster = "Nuclear Accident",
                disasterType = "Man-made"
            ),
            Disaster(
                disasterIcon = R.drawable.ic_terrorist,
                nameDisaster = "Terrorist Attack",
                disasterType = "Man-made"
            ),
            Disaster(
                disasterIcon = R.drawable.ic_war,
                nameDisaster = "War",
                disasterType = "Man-made"
            )
        )
    }
}