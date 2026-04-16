package com.ratu.miniplayer

import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.SeekBar
import androidx.fragment.app.Fragment
class PlayerFragment : Fragment() {

    private var mediaPlayer: MediaPlayer? = null
    private lateinit var seekBar: SeekBar
    private lateinit var handler: Handler

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_player, container, false)

        val play = view.findViewById<Button>(R.id.btnPlay)
        val pause = view.findViewById<Button>(R.id.btnPause)
        val stop = view.findViewById<Button>(R.id.btnStop)

        seekBar = view.findViewById(R.id.seekBar)
        handler = Handler(Looper.getMainLooper())

        mediaPlayer = MediaPlayer.create(requireContext(), R.raw.lagu)

        seekBar.max = mediaPlayer!!.duration

        play.setOnClickListener {
            mediaPlayer?.start()
            updateSeekBar()
        }

        pause.setOnClickListener {
            mediaPlayer?.pause()
        }

        stop.setOnClickListener {
            mediaPlayer?.pause()
            mediaPlayer?.seekTo(0)
        }

        seekBar.setOnSeekBarChangeListener(object:SeekBar.OnSeekBarChangeListener{
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if(fromUser){
                    mediaPlayer?.seekTo(progress)
                }
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        return view
    }

    private fun updateSeekBar(){
        handler.postDelayed(object:Runnable{
            override fun run() {
                mediaPlayer?.let {
                    seekBar.progress = it.currentPosition
                }
                handler.postDelayed(this,500)
            }
        },0)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        mediaPlayer?.release()
        handler.removeCallbacksAndMessages(null)
    }
}