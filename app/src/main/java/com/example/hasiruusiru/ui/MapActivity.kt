package com.example.hasiruusiru.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.Gravity
import android.widget.FrameLayout
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.example.hasiruusiru.HasiruUsiruApp
import com.example.hasiruusiru.data.TagType
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import com.google.maps.android.clustering.ClusterManager
import kotlinx.coroutines.launch

class MapActivity : AppCompatActivity(), OnMapReadyCallback {
    private lateinit var map: GoogleMap
    private var clusterManager: ClusterManager<TreeClusterItem>? = null
    private var selectedLatLng: LatLng = LatLng(12.9716, 77.5946)

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted && ::map.isInitialized) enableMyLocation()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = FrameLayout(this)
        val mapId = android.view.View.generateViewId()
        val button = ExtendedFloatingActionButton(this).apply {
            text = "Add tag here"
            setOnClickListener { openAddTreeScreen(selectedLatLng) }
        }

        root.id = android.view.View.generateViewId()
        root.addView(FrameLayout(this).apply { id = mapId })
        root.addView(button, FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.WRAP_CONTENT,
            FrameLayout.LayoutParams.WRAP_CONTENT,
            Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL
        ).apply {
            setMargins(24, 24, 24, 48)
        })
        setContentView(root)

        val fragment = SupportMapFragment.newInstance()
        supportFragmentManager.beginTransaction()
            .replace(mapId, fragment)
            .commit()
        fragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        map = googleMap
        val bengaluru = LatLng(12.9716, 77.5946)
        selectedLatLng = bengaluru

        map.moveCamera(CameraUpdateFactory.newLatLngZoom(bengaluru, 14f))
        map.setOnMapClickListener { latLng ->
            selectedLatLng = latLng
            map.addMarker(
                MarkerOptions()
                    .position(latLng)
                    .title("Selected location")
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE))
            )
            openAddTreeScreen(latLng)
        }

        clusterManager = ClusterManager(this, map)
        map.setOnCameraIdleListener(clusterManager)
        map.setOnMarkerClickListener(clusterManager)
        enableMyLocation()
        observeTreeTags()
    }

    private fun observeTreeTags() {
        val repository = (application as HasiruUsiruApp).repository
        lifecycleScope.launch {
            repository.trees.collect { tags ->
                map.clear()
                clusterManager?.clearItems()

                tags.forEach { tag ->
                    val latLng = LatLng(tag.latitude, tag.longitude)
                    if (tag.type == TagType.TREE) {
                        clusterManager?.addItem(
                            TreeClusterItem(
                                latLng,
                                tag.species ?: "Tree",
                                "Health: ${tag.health.name}, O2: ${"%.1f".format(tag.oxygenScore)}"
                            )
                        )
                    } else {
                        map.addMarker(
                            MarkerOptions()
                                .position(latLng)
                                .title("Empty Pit")
                                .snippet("New planting needed")
                                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED))
                        )
                    }
                }
                clusterManager?.cluster()
            }
        }
    }

    private fun enableMyLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            == PackageManager.PERMISSION_GRANTED
        ) {
            map.isMyLocationEnabled = true
        } else {
            permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    private fun openAddTreeScreen(latLng: LatLng) {
        Toast.makeText(this, "Location selected within map view", Toast.LENGTH_SHORT).show()
        startActivity(
            Intent(this, AddTreeActivity::class.java)
                .putExtra(AddTreeActivity.EXTRA_LATITUDE, latLng.latitude)
                .putExtra(AddTreeActivity.EXTRA_LONGITUDE, latLng.longitude)
        )
    }
}
