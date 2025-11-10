package com.example.pertemuan6prak.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.pertemuan6prak.Screen
import com.example.pertemuan6prak.data.FormData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun List(navController: NavController, pesertaList: List<FormData>) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("List Daftar Peserta") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(pesertaList) { peserta ->
                    ParticipantCard(peserta = peserta)
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { navController.popBackStack() }) {
                    Text(text = "Beranda")
                }
                Button(onClick = { navController.navigate(Screen.FormPendaftaran.route) }) {
                    Text(text = "Formulir")
                }
            }
        }
    }
}

@Composable
fun ParticipantCard(peserta: FormData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            InfoRow(label = "NAMA LENGKAP", value = peserta.nama)
            InfoRow(label = "JENIS KELAMIN", value = peserta.gender)
            InfoRow(label = "STATUS PERKAWINAN", value = peserta.status)
            InfoRow(label = "ALAMAT", value = peserta.alamat)
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
