# ProfilElvya - Aplikasi Profil Mahasiswa

**ProfilElvya** adalah aplikasi Android berbasis Jetpack Compose yang dirancang untuk membantu mahasiswa mengelola informasi akademik dan profil pribadi mereka dengan mudah.

## 🚀 Fitur Utama

- **Beranda (Home)**: Menampilkan ringkasan profil mahasiswa, IPK, total SKS, menu cepat (KRS, KHS, UKT, Perpustakaan), dan pengumuman terbaru.
- **Profil Lengkap**: Halaman detail yang mencakup informasi akademik (Jurusan, IPK, SKS) dan informasi pribadi (Email, Hobi).
- **Edit Profil**: Kemampuan untuk memperbarui nama dan hobi secara langsung di dalam aplikasi.
- **Ganti Foto Profil**: Fitur untuk memilih foto dari galeri perangkat dan memperbarui tampilan profil secara instan.
- **Daftar Nilai**: Halaman yang menampilkan detail mata kuliah yang diambil beserta nilai dan bobot SKS-nya.
- **Mode Gelap (Dark Mode)**: Dukungan tema gelap yang dapat disesuaikan melalui pengaturan di halaman profil.
- **Berbagi Profil**: Fitur berbagi ringkasan profil melalui intent Android.

## 🛠️ Teknologi yang Digunakan

- **Kotlin**: Bahasa pemrograman utama.
- **Jetpack Compose**: Toolkit modern untuk membangun UI deklaratif.
- **Material Design 3**: Implementasi desain UI terbaru dari Google.
- **Navigation Compose**: Mengelola navigasi antar layar.
- **Coil**: Library pemuatan gambar yang cepat dan ringan untuk Android.
- **State Management**: Menggunakan `remember`, `mutableStateOf`, dan `rememberSaveable` untuk reaktivitas UI yang efisien.

## 📂 Struktur Proyek

- `MainActivity.kt`: Entry point aplikasi dan konfigurasi navigasi.
- `screens/`: Berisi komponen UI untuk setiap layar (Beranda, Profil, Daftar Nilai).
- `data/`: Berisi model data (`BiodataMahasiswa`, `MataKuliah`) dan repositori data statis.
- `ui.theme/`: Konfigurasi tema warna, tipografi, dan bentuk aplikasi.

## 📸 Screenshots

|               Beranda               |              Profil               |             Dark Mode              |             Edit Profil             |            Daftar Nilai             |
|:-----------------------------------:|:---------------------------------:|:----------------------------------:|:-----------------------------------:|:-----------------------------------:|
| ![Beranda](screenshots/beranda.png) | ![Profil](screenshots/profil.png) | ![Nilai](screenshots/darkmode.png) | ![Edit](screenshots/editprofil.png) | ![Edit](screenshots/daftarnilai.png) |

---

*Dikembangkan untuk mempermudah akses informasi akademik mahasiswa dalam satu genggaman.*
