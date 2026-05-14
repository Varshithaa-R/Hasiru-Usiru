package com.example.hasiruusiru.ui

import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.hasiruusiru.HasiruUsiruApp
import kotlinx.coroutines.launch

class OxygenScoreActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 48, 32, 32)
            setBackgroundColor(0xFFE8F3EA.toInt())
        }

        val title = TextView(this).apply {
            text = "Street Oxygen Score"
            textSize = 26f
            setTextColor(0xFF174A32.toInt())
            gravity = Gravity.CENTER
        }

        val scoreText = TextView(this).apply {
            text = "0.0"
            textSize = 54f
            setTextColor(0xFF226B45.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 12)
        }

        val helper = TextView(this).apply {
            text = "Formula: Tree girth x species factor"
            textSize = 15f
            setTextColor(0xFF2F4F3E.toInt())
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(scoreText)
        root.addView(helper)
        setContentView(root)

        lifecycleScope.launch {
            (application as HasiruUsiruApp).repository.totalOxygenScore.collect { score ->
                scoreText.text = "%.1f".format(score)
            }
        }
    }
}
