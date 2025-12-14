package com.example.homeworkstbc.presentation.screen.map

import android.Manifest
import android.content.pm.PackageManager
import android.view.View
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresPermission
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.FragmentMapBinding
import com.example.homeworkstbc.domain.model.MapItem
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.bottomsheet.BottomSheetBehavior
import dagger.hilt.android.AndroidEntryPoint
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MapFragment @Inject constructor() :
    BaseFragment<FragmentMapBinding>(FragmentMapBinding::inflate),
    OnMapReadyCallback, GoogleMap.OnMarkerClickListener {

    private val viewModel: MapViewModel by viewModels()
    private val locationPermissionRequest = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions.getOrDefault(Manifest.permission.ACCESS_FINE_LOCATION, false) ||
                permissions.getOrDefault(Manifest.permission.ACCESS_COARSE_LOCATION, false)
        viewModel.onEvent(MapEvent.LocationPermissionChanged(granted))
    }

    private lateinit var googleMap: GoogleMap
    private lateinit var bottomSheetBehavior: BottomSheetBehavior<*>
    private lateinit var bottomSheetTextView: TextView
    private lateinit var progressBar: View
    private lateinit var zoomFab: View

    override fun bind() {
        bottomSheetTextView = binding.bottomSheet.bottomSheetText
        progressBar = binding.progressBar
        zoomFab = binding.fabZoom

        val bottomSheetContainer = binding.bottomSheet.root
        bottomSheetBehavior = BottomSheetBehavior.from(bottomSheetContainer)
        bottomSheetBehavior.state = BottomSheetBehavior.STATE_HIDDEN

        val mapFragment = childFragmentManager.findFragmentById(R.id.map_view) as SupportMapFragment
        mapFragment.getMapAsync(this)

        setupListeners()
        observeViewModel()
    }

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        googleMap.setOnMarkerClickListener(this)
        updateMapUiSettings()
    }

    private fun setupListeners() {
        zoomFab.setOnClickListener {
            viewModel.onEvent(MapEvent.RefreshData)
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                updateMapMarkers(state.mapItems)
                updateBottomSheet(state.jsonContent, state.selectedItem != null)
                progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
                updateMapUiSettings(state.isLocationPermissionGranted)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.sideEffect.collect { effect ->
                when (effect) {
                    MapSideEffect.RequestLocationPermission -> requestLocationPermissions()
                    is MapSideEffect.CenterMapOnLocation -> centerMapOnLocation(effect.item)
                    is MapSideEffect.ShowSnackbar -> binding.root.showSnackBar(effect.message)
                }
            }
        }
    }

    private fun requestLocationPermissions() {
        if (ContextCompat.checkSelfPermission(
                requireContext(), Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            locationPermissionRequest.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        } else {
            viewModel.onEvent(MapEvent.LocationPermissionChanged(true))
        }
    }

    private fun updateMapMarkers(items: List<MapItem>) {
        if (!::googleMap.isInitialized) return
        googleMap.clear()
        items.forEach { item ->
            val position = LatLng(item.latitude, item.longitude)
            val marker = googleMap.addMarker(
                MarkerOptions().position(position).title(item.title)
            )
            marker?.tag = item
        }
    }

    private fun updateBottomSheet(jsonContent: String?, isItemSelected: Boolean) {
        bottomSheetTextView.text = jsonContent ?: getString(R.string.info)
        bottomSheetBehavior.state = if (isItemSelected) {
            BottomSheetBehavior.STATE_COLLAPSED
        } else {
            BottomSheetBehavior.STATE_HIDDEN
        }
    }

    private fun updateMapUiSettings(isLocationGranted: Boolean = false) {
        if (!::googleMap.isInitialized) return
        try {
            googleMap.isMyLocationEnabled = isLocationGranted
        } catch (e: SecurityException) {
        }
    }

    private fun centerMapOnLocation(item: MapItem) {
        if (!::googleMap.isInitialized) return
        val pos = LatLng(item.latitude, item.longitude)
        googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(pos, 10f))
    }

    override fun onMarkerClick(marker: Marker): Boolean {
        val mapItem = marker.tag as? MapItem
        mapItem?.let {
            viewModel.onEvent(MapEvent.OnMarkerClicked(it))
            googleMap.animateCamera(CameraUpdateFactory.newLatLng(marker.position))
        }
        return true
    }
}