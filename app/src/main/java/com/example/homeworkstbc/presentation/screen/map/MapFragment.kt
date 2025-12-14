package com.example.homeworkstbc.presentation.screen.map

import android.Manifest
import android.content.pm.PackageManager
import com.example.homeworkstbc.R
import android.view.View
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresPermission
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.homeworkstbc.data.source.local.MapItem
import com.example.homeworkstbc.databinding.FragmentMapBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.bottomsheet.BottomSheetBehavior
import dagger.hilt.android.AndroidEntryPoint
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MapFragment @Inject constructor() : BaseFragment<FragmentMapBinding>(FragmentMapBinding::inflate),
    OnMapReadyCallback {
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
        bottomSheetTextView = binding.bottomSheetText
        progressBar = binding.progressBar
        zoomFab = binding.fabZoom

        val bottomSheet = binding.bottomSheet
        bottomSheetBehavior = BottomSheetBehavior.from(bottomSheet)
        bottomSheetBehavior.state = BottomSheetBehavior.STATE_HIDDEN

        val mapFragment = childFragmentManager.findFragmentById(R.id.map_view) as SupportMapFragment
        mapFragment.getMapAsync(this)

        setupZoomFab()
        observeViewModel()
    }

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        setupMap()
        viewModel.state.value.centerOnLocation?.let {
            updateMapMarkers(viewModel.state.value.mapItems, it)
        }
    }

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    private fun setupMap() {
        googleMap.isMyLocationEnabled = viewModel.state.value.isLocationPermissionGranted
    }

    private fun setupZoomFab() {
        zoomFab.setOnClickListener {
            viewModel.onEvent(MapEvent.RefreshData)
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect @androidx.annotation.RequiresPermission(allOf = [android.Manifest.permission.ACCESS_FINE_LOCATION, android.Manifest.permission.ACCESS_COARSE_LOCATION]) { state ->
                updateMapMarkers(state.mapItems, state.centerOnLocation)
                updateBottomSheet(state.jsonContent, state.mapItems.isNotEmpty())

                // Loading ინდიკატორის მართვა
                progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE

                // ლოკაციის ფენის მართვა რუკაზე
                if (::googleMap.isInitialized) {
                    if (ActivityCompat.checkSelfPermission(
                            this@MapFragment.requireContext(),
                            Manifest.permission.ACCESS_FINE_LOCATION
                        ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                            this@MapFragment.requireContext(),
                            Manifest.permission.ACCESS_COARSE_LOCATION
                        ) != PackageManager.PERMISSION_GRANTED
                    ) {
                        // TODO: Consider calling
                        //    ActivityCompat#requestPermissions
                        return@collect
                    }
                    googleMap.isMyLocationEnabled = state.isLocationPermissionGranted
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.sideEffect.collect { effect ->
                when (effect) {
                    MapSideEffect.RequestLocationPermission -> requestLocationPermissions()
                    is MapSideEffect.ShowSnackbar -> binding.root.showSnackBar(effect.message)
                }
            }
        }
    }

    private fun requestLocationPermissions() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            locationPermissionRequest.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
        } else {
            viewModel.onEvent(MapEvent.LocationPermissionChanged(true))
        }
    }

    private fun updateMapMarkers(items: List<MapItem>, centerOn: MapItem?) {
        if (!::googleMap.isInitialized) return

        googleMap.clear()

        items.forEach { item ->
            val position = LatLng(item.latitude, item.longitude)
            googleMap.addMarker(MarkerOptions().position(position).title(item.title).snippet(item.description))
        }

        centerOn?.let { item ->
            val pos = LatLng(item.latitude, item.longitude)
            googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(pos, 10f))
        }
    }

    private fun updateBottomSheet(jsonContent: String, isDataAvailable: Boolean) {
        bottomSheetTextView.text = jsonContent
        bottomSheetBehavior.state = if (isDataAvailable) {
            BottomSheetBehavior.STATE_COLLAPSED
        } else {
            BottomSheetBehavior.STATE_HIDDEN
        }
    }
}