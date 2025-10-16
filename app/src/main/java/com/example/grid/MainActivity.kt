package com.example.grid

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ImageView

class MainActivity : AppCompatActivity() {

    private var mediaPlayer: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mainView = findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val imagenes = listOf(
            R.id.img1, R.id.img2, R.id.img1, R.id.img2,
            R.id.img1, R.id.img2, R.id.img1, R.id.img2,
            R.id.img1, R.id.img2, R.id.img1, R.id.img2
        )

        val sonidos = listOf(
            R.raw.scoobydoorunning, R.raw.audio2, R.raw.scoobydoorunning, R.raw.audio2,
            R.raw.scoobydoorunning, R.raw.audio2, R.raw.scoobydoorunning, R.raw.audio2,
            R.raw.scoobydoorunning, R.raw.audio2, R.raw.scoobydoorunning, R.raw.audio2
        )

        imagenes.forEachIndexed { index, id ->
            findViewById<ImageView>(id).setOnClickListener {

                mediaPlayer?.let {
                    if (it.isPlaying) {
                        it.stop()
                    }
                    it.release()
                }


                mediaPlayer = MediaPlayer.create(this, sonidos[index])
                mediaPlayer?.apply {
                    start()
                    setOnCompletionListener {
                        it.release()
                        mediaPlayer = null
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
