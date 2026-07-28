package com.example.profilelvya.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.profilelvya.data.MahasiswaRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    nim: String,
    onBack: () -> Unit,
    isDarkMode: Boolean,
    onDarkModeToggle: (Boolean) -> Unit
) {
    val context = LocalContext.current
    val mahasiswa = remember { 
        mutableStateOf(MahasiswaRepository.getMahasiswaByNim(nim) ?: MahasiswaRepository.getAllMahasiswa().first()) 
    }
    var showEditDialog by remember { mutableStateOf(false) }
    
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val updated = mahasiswa.value.copy(fotoUrl = it.toString())
            mahasiswa.value = updated
            MahasiswaRepository.updateMahasiswa(updated)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile Mahasiswa") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val sendIntent: Intent = Intent().apply {
                            action = Intent.ACTION_SEND
                            putExtra(Intent.EXTRA_TEXT, "Profil Mahasiswa: ${mahasiswa.value.nama} (${mahasiswa.value.nim}) - IPK: ${mahasiswa.value.ipk}")
                            type = "text/plain"
                        }
                        val shareIntent = Intent.createChooser(sendIntent, null)
                        context.startActivity(shareIntent)
                    }) {
                        Icon(Icons.Default.Share, contentDescription = "Share")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(contentAlignment = Alignment.BottomEnd) {
                AsyncImage(
                    model = mahasiswa.value.fotoUrl,
                    contentDescription = "Foto Profil",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                SmallFloatingActionButton(
                    onClick = { galleryLauncher.launch("image/*") },
                    modifier = Modifier.size(36.dp),
                    shape = CircleShape
                ) {
                    Icon(Icons.Default.PhotoCamera, contentDescription = "Ganti Foto", modifier = Modifier.size(18.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(text = mahasiswa.value.nama, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(text = mahasiswa.value.nim, color = MaterialTheme.colorScheme.secondary)

            Spacer(modifier = Modifier.height(24.dp))

            ProfileSection(title = "Akademik", icon = Icons.Default.School) {
                ProfileItem(label = "Jurusan", value = mahasiswa.value.jurusan)
                ProfileItem(label = "IPK", value = mahasiswa.value.ipk.toString())
                ProfileItem(label = "SKS", value = mahasiswa.value.totalSks.toString())
            }

            ProfileSection(title = "Pribadi", icon = Icons.Default.Person) {
                ProfileItem(label = "Email", value = mahasiswa.value.email)
                ProfileItem(label = "Hobi", value = mahasiswa.value.hobi)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.DarkMode, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Dark Mode")
                }
                Switch(checked = isDarkMode, onCheckedChange = onDarkModeToggle)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { showEditDialog = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Edit, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Edit Profil")
            }
        }
    }

    if (showEditDialog) {
        var editedNama by remember { mutableStateOf(mahasiswa.value.nama) }
        var editedHobi by remember { mutableStateOf(mahasiswa.value.hobi) }

        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Edit Profil") },
            text = {
                Column {
                    OutlinedTextField(
                        value = editedNama,
                        onValueChange = { editedNama = it },
                        label = { Text("Nama") }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = editedHobi,
                        onValueChange = { editedHobi = it },
                        label = { Text("Hobi") }
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val updated = mahasiswa.value.copy(nama = editedNama, hobi = editedHobi)
                    mahasiswa.value = updated
                    MahasiswaRepository.updateMahasiswa(updated)
                    showEditDialog = false
                }) {
                    Text("Simpan")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
fun ProfileSection(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            content()
        }
    }
}

@Composable
fun ProfileItem(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(text = label, fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary)
        Text(text = value, fontSize = 14.sp)
    }
}
