package com.example.hasiruusiru.ui.common

import android.content.Context
import android.widget.LinearLayout
import com.google.android.material.button.MaterialButton

class PrimaryButton(
    context: Context,
    label: String,
    onClick: () -> Unit
) : MaterialButton(context) {
    init {
        text = label
        textSize = 16f
        cornerRadius = 14
        setPadding(20, 18, 20, 18)
        setOnClickListener { onClick() }
        layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            setMargins(0, 12, 0, 12)
        }
    }
}
