package com.example.hasiruusiru.ui

import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.clustering.ClusterItem

data class TreeClusterItem(
    private val position: LatLng,
    private val titleText: String,
    private val snippetText: String
) : ClusterItem {
    override fun getPosition(): LatLng = position
    override fun getTitle(): String = titleText
    override fun getSnippet(): String = snippetText
    override fun getZIndex(): Float = 0f
}
