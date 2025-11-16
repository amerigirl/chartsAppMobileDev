package com.example.chartsapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.chartsapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var bind: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        bind = ActivityMainBinding.inflate(layoutInflater)
        setContentView(bind.root)

        replaceFragment(LineChartFragment())

        bind.bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_line -> replaceFragment(LineChartFragment())
                R.id.nav_bar  ->  replaceFragment(BarChartFragment())
                R.id.nav_pie  ->  replaceFragment(PieChartFragment())
                else -> {}
            }
            true
        }
    }

    private fun replaceFragment(fr: Fragment) {
     supportFragmentManager.beginTransaction()
         .replace(R.id.fragment_container, fr)
         .commit()


    }
}