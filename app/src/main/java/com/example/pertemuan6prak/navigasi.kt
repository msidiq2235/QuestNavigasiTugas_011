package com.example.pertemuan6prak

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController

sealed class Screen(val route: String) {
    object Beranda : Screen("beranda")
    object ListDaftar : Screen("list_daftar")
    object FormPendaftaran : Screen("form_pendaftaran")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
}