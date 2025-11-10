package com.example.pertemuan6prak.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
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

    Scaffold(
        topBar = { TopAppBar(title = { Text("Formulir Pendaftaran") }) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                label = { Text("NAMA LENGKAP") },
                modifier = Modifier.fillMaxWidth()
            )

            Column {
                Text("JENIS KELAMIN", style = MaterialTheme.typography.bodySmall)
                Row {
                    radioOptions.forEach { text ->
                        Row(
                            Modifier
                                .selectable(selected = (text == jenisKelamin), onClick = { jenisKelamin = text })
                                .padding(end = 16.dp)
                        ) {
                            RadioButton(selected = (text == jenisKelamin), onClick = { jenisKelamin = text })
                            Text(text = text)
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
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
