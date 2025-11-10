package com.example.pertemuan6prak

sealed class Screen(val route: String) {
    object Beranda : Screen("beranda")
    object ListDaftar : Screen("list_daftar")
    object FormPendaftaran : Screen("form_pendaftaran")
}
