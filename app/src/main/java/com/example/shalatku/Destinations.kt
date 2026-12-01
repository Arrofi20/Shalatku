package com.example.shalatku

import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object Tracker

@Serializable
object Tasbih

// Catatan: nama route `Log` bisa bentrok dengan android.util.Log jika kelas itu di-import.
// Project ini tidak meng-import android.util.Log, jadi nama route tetap `Log`.
@Serializable
object Log

@Serializable
data class PrayerDetail(val name: String)