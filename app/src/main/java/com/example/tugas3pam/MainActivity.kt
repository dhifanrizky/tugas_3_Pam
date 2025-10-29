package com.example.tugas3pam

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.tugas3pam.data.DummyPengunjung
import com.example.tugas3pam.model.Pengunjung
import com.example.tugas3pam.ui.PengunjungListScreen
import com.example.tugas3pam.ui.theme.LibraryAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LibraryAppTheme {
                PengunjungListScreen(
                    listPengunjung = DummyPengunjung.listPengunjung,
                    onItemClick = { pengunjung ->
                        val intent = Intent(this, DetailActivity::class.java).apply {
                            putExtra("nama", pengunjung.nama)
                            putExtra("email", pengunjung.email)
                            putExtra("jabatan", pengunjung.jabatan)
                            putExtra("avatar", pengunjung.avatar)
                            putExtra("alamat", pengunjung.alamat)
                            putExtra("nomorTelepon", pengunjung.nomorTelepon)
                            putExtra("keanggotaan", pengunjung.keanggotaan)
                        }
                        startActivity(intent)
                    }
                )
            }
        }
    }
}
