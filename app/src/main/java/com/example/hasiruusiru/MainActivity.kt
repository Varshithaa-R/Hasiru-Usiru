package com.example.hasiruusiru

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.hasiruusiru.ui.MapActivity
import com.example.hasiruusiru.ui.OxygenScoreActivity
import com.example.hasiruusiru.ui.SpeciesGuideActivity
import com.example.hasiruusiru.ui.common.PrimaryButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(36, 72, 36, 36)
            setBackgroundColor(0xFFE8F3EA.toInt())
        }

        val title = TextView(this).apply {
            text = "Hasiru-Usiru"
            textSize = 34f
            setTextColor(0xFF174A32.toInt())
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Community Green Auditor for trees, empty pits, and oxygen score"
            textSize = 16f
            setTextColor(0xFF2F4F3E.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 42)
        }

        root.addView(title)
        root.addView(subtitle)

        root.addView(PrimaryButton(this, "Open Green Map") {
            startActivity(Intent(this, MapActivity::class.java))
        })
        root.addView(PrimaryButton(this, "Oxygen Score") {
            startActivity(Intent(this, OxygenScoreActivity::class.java))
        })
        root.addView(PrimaryButton(this, "Native Species Guide") {
            startActivity(Intent(this, SpeciesGuideActivity::class.java))
        })

        setContentView(root)
    }
}
