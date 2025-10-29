package com.example.tugas3pam.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas3pam.model.Pengunjung

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PengunjungListScreen(
    listPengunjung: List<Pengunjung>,
    onItemClick: (Pengunjung) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("📚 Daftar Pengunjung Perpustakaan") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(listPengunjung) { pengunjung ->
                PengunjungListItem(
                    pengunjung = pengunjung,
                    onClick = { onItemClick(pengunjung) }
                )
            }
        }
    }
}
