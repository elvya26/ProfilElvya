package com.example.profilelvya.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.profilelvya.data.MahasiswaRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BerandaScreen(
    nim: String,
    onNavigateToProfile: () -> Unit,
    onNavigateToNilai: () -> Unit
) {
    val mahasiswa = MahasiswaRepository.getMahasiswaByNim(nim) ?: MahasiswaRepository.getAllMahasiswa().first()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(text = mahasiswa.nama, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Text(text = mahasiswa.nim, fontSize = 12.sp)
                    }
                },
                actions = {
                    BadgedBox(
                        badge = { Badge { Text("3") } },
                        modifier = Modifier.padding(end = 16.dp)
                    ) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifikasi")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = { /* Already here */ },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Beranda") },
                    label = { Text("Beranda") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { /* TODO */ },
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "Jadwal") },
                    label = { Text("Jadwal") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToNilai,
                    icon = { Icon(Icons.Default.List, contentDescription = "Nilai") },
                    label = { Text("Nilai") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToProfile,
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") }
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AsyncImage(
                            model = mahasiswa.fotoUrl,
                            contentDescription = "Foto Profil",
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(text = mahasiswa.nama, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(text = "IPK: ${mahasiswa.ipk}", color = MaterialTheme.colorScheme.primary)
                            Text(text = "SKS: ${mahasiswa.totalSks}")
                        }
                    }
                }
            }

            item {
                Text(text = "Quick Menu", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    val menus = listOf(
                        "KRS" to Icons.Default.EditNote,
                        "KHS" to Icons.Default.Assessment,
                        "UKT" to Icons.Default.Payments,
                        "Perpus" to Icons.Default.MenuBook
                    )
                    items(menus) { menu ->
                        QuickMenuItem(title = menu.first, icon = menu.second)
                    }
                }
            }

            item {
                Text(text = "Pengumuman Terbaru", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }

            items(listOf(
                "Pembayaran UKT Semester Ganjil diperpanjang hingga 31 Agustus.",
                "Pendaftaran Yudisium Gelombang 2 telah dibuka.",
                "Jadwal UTS dapat dilihat pada portal masing-masing."
            )) { pengumuman ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Text(
                        text = pengumuman,
                        modifier = Modifier.padding(16.dp),
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
fun QuickMenuItem(title: String, icon: ImageVector) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.secondaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = title, tint = MaterialTheme.colorScheme.onSecondaryContainer)
        }
        Text(text = title, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp))
    }
}
