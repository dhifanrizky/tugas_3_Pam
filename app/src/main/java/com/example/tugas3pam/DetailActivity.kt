package com.example.tugas3pam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.tugas3pam.ui.theme.LibraryAppTheme


class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val nama = intent.getStringExtra("nama") ?: ""
        val email = intent.getStringExtra("email") ?: ""
        val jabatan = intent.getStringExtra("jabatan") ?: ""
        val avatar = intent.getIntExtra("avatar", 0)
        val alamat = intent.getStringExtra("alamat") ?: ""
        val nomorTelepon = intent.getStringExtra("nomorTelepon") ?: ""
        val keanggotaan = intent.getStringExtra("keanggotaan") ?: ""

        setContent {
            LibraryAppTheme {
                DetailScreen(
                    nama, email, jabatan, avatar, alamat, nomorTelepon, keanggotaan
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    nama: String,
    email: String,
    jabatan: String,
    avatar: Int,
    alamat: String,
    nomorTelepon: String,
    keanggotaan: String
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Pengunjung") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f),
                            MaterialTheme.colorScheme.background
                        )
                    )
                )
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = avatar),
                contentDescription = nama,
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = nama, style = MaterialTheme.typography.titleLarge)
            Text(text = jabatan, color = MaterialTheme.colorScheme.primary)

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    DetailItem(label = "Email", value = email)
                    DetailItem(label = "Alamat", value = alamat)
                    DetailItem(label = "Nomor Telepon", value = nomorTelepon)
                    DetailItem(label = "Status Keanggotaan", value = keanggotaan)
                }
            }
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(text = label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
        Text(text = value, style = MaterialTheme.typography.bodyMedium)
    }
}
