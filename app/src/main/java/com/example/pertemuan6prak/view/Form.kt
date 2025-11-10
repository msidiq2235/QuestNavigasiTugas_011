package com.example.pertemuan6prak.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Form(navController: NavController) {
    var nama by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    val radioOptions = listOf("Laki-laki", "Perempuan")
    var jenisKelamin by remember { mutableStateOf("") }
    val statusOptions = listOf("Lajang", "Kawin", "Cerai")
    var isStatusDropdownExpanded by remember { mutableStateOf(false) }
    var statusPerkawinan by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    var showWarningDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Formulir Pendaftaran") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("NAMA LENGKAP") },
                    placeholder = { Text("Isikan nama lengkap") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    singleLine = true
                )

                Column {
                    Text("JENIS KELAMIN", style = MaterialTheme.typography.bodySmall)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        radioOptions.forEach { text ->
                            Row(
                                Modifier
                                    .selectable(
                                        selected = (text == jenisKelamin),
                                        onClick = { jenisKelamin = text }
                                    )
                                    .padding(end = 16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = (text == jenisKelamin),
                                    onClick = { jenisKelamin = text }
                                )
                                Text(text = text, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }

                ExposedDropdownMenuBox(
                    expanded = isStatusDropdownExpanded,
                    onExpandedChange = { isStatusDropdownExpanded = !isStatusDropdownExpanded }
                ) {
                    OutlinedTextField(
                        value = statusPerkawinan,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("STATUS PERKAWINAN") },
                        placeholder = { Text("Pilih status kawin") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = isStatusDropdownExpanded)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = isStatusDropdownExpanded,
                        onDismissRequest = { isStatusDropdownExpanded = false }
                    ) {
                        statusOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    statusPerkawinan = option
                                    isStatusDropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = alamat,
                    onValueChange = { alamat = it },
                    label = { Text("ALAMAT") },
                    placeholder = { Text("Isikan alamat") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    singleLine = true
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedButton(onClick = { navController.popBackStack() }) {
                    Text(text = "Kembali")
                }
                Button(onClick = {
                    if (nama.isBlank() || alamat.isBlank() || jenisKelamin.isBlank() || statusPerkawinan.isBlank()) {
                        showWarningDialog = true
                    } else {
                        showDialog = true
                    }
                }) {
                    Text(text = "Submit")
                }
            }
        }
    }

    if (showWarningDialog) {
        AlertDialog(
            onDismissRequest = { showWarningDialog = false },
            title = { Text("Peringatan") },
            text = { Text("Data tidak boleh kosong. Harap isi semua kolom.") },
            confirmButton = {
                TextButton(
                    onClick = { showWarningDialog = false }
                ) {
                    Text("OK")
                }
            }
        )
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Data Berhasil Disimpan") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "Nama          : $nama")
                    Text(text = "Jenis Kelamin : $jenisKelamin")
                    Text(text = "Status        : $statusPerkawinan")
                    Text(text = "Alamat        : $alamat")
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                        nama = ""
                        alamat = ""
                        jenisKelamin = ""
                        statusPerkawinan = ""
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}