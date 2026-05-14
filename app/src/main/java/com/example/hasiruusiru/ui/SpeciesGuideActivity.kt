package com.example.hasiruusiru.ui

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.hasiruusiru.R

class SpeciesGuideActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
        }

        val title = TextView(this).apply {
            text = "Native Species Guide"
            textSize = 26f
            setTextColor(0xFF174A32.toInt())
            setPadding(0, 0, 0, 24)
        }

        root.addView(title)
        species.forEach { item ->
            root.addView(speciesCard(item))
        }

        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun speciesCard(item: SpeciesInfo): View {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(0xFFE8F3EA.toInt())
            setPadding(24, 24, 24, 24)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 0, 0, 18)
            }
        }

        val image = ImageView(this).apply {
            setImageResource(item.imageRes)
            scaleType = ImageView.ScaleType.CENTER_CROP
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                220
            )
        }

        val text = TextView(this).apply {
            text = "${item.englishName} / ${item.kannadaName}\n\n${item.kannadaDescription}\n\nOxygen factor: ${item.factor}"
            textSize = 17f
            setTextColor(0xFF1D382A.toInt())
            setPadding(0, 18, 0, 0)
        }

        card.addView(image)
        card.addView(text)
        return card
    }

    private val species = listOf(
        SpeciesInfo(
            "Neem",
            "ಬೆವು",
            "ಬೆವು ಒಂದು ಔಷಧೀಯ ಮರ. ಇದು ನೆರಳು ನೀಡುತ್ತದೆ, ಗಾಳಿಯ ಗುಣಮಟ್ಟ ಸುಧಾರಿಸುತ್ತದೆ ಮತ್ತು ನಗರ ಬಿಸಿಯನ್ನು ಕಡಿಮೆ ಮಾಡಲು ಸಹಾಯ ಮಾಡುತ್ತದೆ.",
            1.5,
            R.drawable.species_neem
        ),
        SpeciesInfo(
            "Honge",
            "ಹೊಂಗೆ",
            "ಹೊಂಗೆ ಕರ್ನಾಟಕದಲ್ಲಿ ಸಾಮಾನ್ಯವಾಗಿ ಕಂಡುಬರುವ ಸ್ಥಳೀಯ ಮರ. ಇದು ರಸ್ತೆ ಬದಿಯ ನೆಡುವಿಕೆಗೆ ಸೂಕ್ತವಾಗಿದ್ದು ಪಕ್ಷಿಗಳು ಮತ್ತು ಕೀಟಗಳಿಗೆ ಆಶ್ರಯ ನೀಡುತ್ತದೆ.",
            1.7,
            R.drawable.species_honge
        ),
        SpeciesInfo(
            "Peepal",
            "ಅರಳಿ",
            "ಅರಳಿ ದೊಡ್ಡ ನೆರಳು ನೀಡುವ ಮರ. ಇದು ಜೈವವೈವಿಧ್ಯ ಹೆಚ್ಚಿಸಲು ಸಹಾಯ ಮಾಡುತ್ತದೆ ಮತ್ತು ಸಮುದಾಯ ಸ್ಥಳಗಳಿಗೆ ಉತ್ತಮ ಆಯ್ಕೆ.",
            2.0,
            R.drawable.species_peepal
        )
    )
}

data class SpeciesInfo(
    val englishName: String,
    val kannadaName: String,
    val kannadaDescription: String,
    val factor: Double,
    val imageRes: Int
)
