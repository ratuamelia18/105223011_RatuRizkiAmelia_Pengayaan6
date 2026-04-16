package com.ratu.miniplayer

import android.media.AudioAttributes
import android.media.SoundPool
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
class SoundFragment : Fragment() {

    private lateinit var soundPool: SoundPool

    private var shoot = 0
    private var explosion = 0
    private var coin = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_sound, container, false)

        val audioAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        soundPool = SoundPool.Builder()
            .setMaxStreams(5)
            .setAudioAttributes(audioAttributes)
            .build()

        shoot = soundPool.load(requireContext(), R.raw.shoot,1)
        explosion = soundPool.load(requireContext(), R.raw.explosion,1)
        coin = soundPool.load(requireContext(), R.raw.coin,1)

        view.findViewById<Button>(R.id.btnShoot).setOnClickListener{
            soundPool.play(shoot,MainActivity.globalVolume,MainActivity.globalVolume,1,0,1f)
        }

        view.findViewById<Button>(R.id.btnExplosion).setOnClickListener{
            soundPool.play(explosion,MainActivity.globalVolume,MainActivity.globalVolume,1,0,1f)
        }

        view.findViewById<Button>(R.id.btnCoin).setOnClickListener{
            soundPool.play(coin,MainActivity.globalVolume,MainActivity.globalVolume,1,0,1f)
        }

        return view
    }

    override fun onDestroyView() {
        super.onDestroyView()
        soundPool.release()
    }
}