package com.example.pertemuan6prak

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pertemuan6prak.data.DataPeserta
import com.example.pertemuan6prak.view.Beranda
import com.example.pertemuan6prak.view.Form
import com.example.pertemuan6prak.view.List

sealed class Screen(val route: String) {
    object Beranda : Screen("beranda")
    object ListDaftar : Screen("list_daftar")
    object FormPendaftaran : Screen("form_pendaftaran")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Beranda.route
    ) {
        composable(Screen.Beranda.route) {
            Beranda(navController = navController)
        }
        composable(Screen.ListDaftar.route) {
            List(
                navController = navController,
                pesertaList = DataPeserta.list
            )
        }
        composable(Screen.FormPendaftaran.route) {
            Form(navController = navController)
        }
    }
}
