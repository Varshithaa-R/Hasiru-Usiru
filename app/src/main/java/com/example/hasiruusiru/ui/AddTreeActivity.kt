package com.example.hasiruusiru.ui

import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.hasiruusiru.HasiruUsiruApp
import com.example.hasiruusiru.data.TagType
import com.example.hasiruusiru.data.TreeHealth
import com.example.hasiruusiru.data.TreeTag
import com.example.hasiruusiru.ui.common.PrimaryButton
import com.example.hasiruusiru.utils.MockSpeciesIdentifier
import com.example.hasiruusiru.utils.OxygenCalculator
import kotlinx.coroutines.launch

class AddTreeActivity : AppCompatActivity() {
    private var photoUri: Uri? = null
    private lateinit var photoPreview: ImageView

    private val photoPicker = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        photoUri = uri
        photoPreview.setImageURI(uri)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val latitude = intent.getDoubleExtra(EXTRA_LATITUDE, 12.9716)
        val longitude = intent.getDoubleExtra(EXTRA_LONGITUDE, 77.5946)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
            setBackgroundColor(0xFFFFFFFF.toInt())
        }

        val title = TextView(this).apply {
            text = "Add Green Tag"
            textSize = 26f
            setTextColor(0xFF174A32.toInt())
        }

        val location = TextView(this).apply {
            text = "Lat: %.5f, Long: %.5f".format(latitude, longitude)
            textSize = 14f
            setPadding(0, 8, 0, 24)
        }

        val typeSpinner = spinner(listOf("TREE", "EMPTY_PIT"))
        val speciesSpinner = spinner(listOf("Neem", "Honge", "Peepal"))
        val healthSpinner = spinner(listOf("HEALTHY", "WEAK", "DEAD"))
        val girthInput = EditText(this).apply {
            hint = "Example: 40"
            setText("40")
            textSize = 18f
            setTextColor(0xFF1D382A.toInt())
            setHintTextColor(0xFF6B7C70.toInt())
            setSingleLine(true)
            setPadding(18, 12, 18, 12)
            setBackgroundColor(0xFFE8F3EA.toInt())
            inputType = android.text.InputType.TYPE_CLASS_NUMBER or
                android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        }

        photoPreview = ImageView(this).apply {
            setBackgroundColor(0xFFE8F3EA.toInt())
            scaleType = ImageView.ScaleType.CENTER_CROP
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                320
            ).apply { setMargins(0, 16, 0, 12) }
        }

        root.addView(title)
        root.addView(location)
        root.addView(label("Tag type"))
        root.addView(typeSpinner)
        root.addView(label("Species"))
        root.addView(speciesSpinner)
        root.addView(PrimaryButton(this, "Mock Identify Species") {
            val species = MockSpeciesIdentifier.identify()
            speciesSpinner.setSelection(listOf("Neem", "Honge", "Peepal").indexOf(species))
            Toast.makeText(this, "Identified: $species", Toast.LENGTH_SHORT).show()
        })
        root.addView(label("Health"))
        root.addView(healthSpinner)
        root.addView(label("Tree girth in cm"))
        root.addView(girthInput)
        root.addView(photoPreview)
        root.addView(PrimaryButton(this, "Choose Tree Photo") {
            photoPicker.launch("image/*")
        })
        root.addView(PrimaryButton(this, "Save Tag") {
            saveTag(latitude, longitude, typeSpinner, speciesSpinner, healthSpinner, girthInput)
        })

        setContentView(root)
    }

    private fun saveTag(
        latitude: Double,
        longitude: Double,
        typeSpinner: Spinner,
        speciesSpinner: Spinner,
        healthSpinner: Spinner,
        girthInput: EditText
    ) {
        val tagType = TagType.valueOf(typeSpinner.selectedItem.toString())
        val species = if (tagType == TagType.TREE) speciesSpinner.selectedItem.toString() else null
        val girth = girthInput.text.toString().toDoubleOrNull() ?: 0.0
        if (tagType == TagType.TREE && girth <= 0.0) {
            Toast.makeText(this, "Enter tree girth greater than 0", Toast.LENGTH_SHORT).show()
            return
        }
        val health = if (tagType == TagType.TREE) {
            TreeHealth.valueOf(healthSpinner.selectedItem.toString())
        } else {
            TreeHealth.MISSING
        }
        val score = if (tagType == TagType.TREE) OxygenCalculator.calculate(girth, species) else 0.0

        val treeTag = TreeTag(
            latitude = latitude,
            longitude = longitude,
            type = tagType,
            species = species,
            girth = girth,
            health = health,
            oxygenScore = score,
            photoUri = photoUri?.toString()
        )

        lifecycleScope.launch {
            (application as HasiruUsiruApp).repository.save(treeTag)
            Toast.makeText(this@AddTreeActivity, "Saved. Oxygen score: %.1f".format(score), Toast.LENGTH_LONG).show()
            finish()
        }
    }

    private fun spinner(items: List<String>): Spinner {
        return Spinner(this).apply {
            val spinnerAdapter = ArrayAdapter(
                this@AddTreeActivity,
                android.R.layout.simple_spinner_item,
                items
            ).also {
                it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            }
            adapter = spinnerAdapter
            setBackgroundColor(0xFFE8F3EA.toInt())
            setPadding(12, 8, 12, 8)
            minimumHeight = 72
        }
    }

    private fun label(textValue: String): TextView {
        return TextView(this).apply {
            text = textValue
            textSize = 14f
            setTextColor(0xFF174A32.toInt())
            gravity = Gravity.START
            setPadding(0, 14, 0, 6)
        }
    }

    companion object {
        const val EXTRA_LATITUDE = "extra_latitude"
        const val EXTRA_LONGITUDE = "extra_longitude"
    }
}
