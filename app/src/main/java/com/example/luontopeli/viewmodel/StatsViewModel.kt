package com.example.luontopeli.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.luontopeli.data.local.AppDatabase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class StatsViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)


    private val allSessions = db.walkSessionDao().getAllSessions()

    private val allSpots = db.natureSpotDao().getAllSpots()


    val totalSteps: StateFlow<Int> = allSessions
        .map { sessions -> sessions.sumOf { it.stepCount } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)


    val totalDistance: StateFlow<Float> = allSessions
        .map { sessions -> sessions.sumOf { it.distanceMeters.toDouble() }.toFloat() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0f)


    val totalSpotsCount: StateFlow<Int> = allSpots
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
}
