package com.ratu.miniplayer

import android.os.Bundle
import android.widget.SeekBar
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
class MainActivity : AppCompatActivity() {

    companion object{
        var globalVolume = 1f
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        val volume = findViewById<SeekBar>(R.id.globalVolume)

        loadFragment(PlayerFragment())

        bottomNav.setOnItemSelectedListener {
            when(it.itemId){
                R.id.menu_player -> loadFragment(PlayerFragment())
                R.id.menu_sound -> loadFragment(SoundFragment())
                R.id.menu_recorder -> loadFragment(RecorderFragment())
            }
            true
        }

        volume.progress = 100

        volume.setOnSeekBarChangeListener(object:SeekBar.OnSeekBarChangeListener{
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                globalVolume = progress/100f
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    private fun loadFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container,fragment)
            .commit()
    }
}