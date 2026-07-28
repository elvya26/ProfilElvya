package com.example.profilelvya.data

data class BiodataMahasiswa(
    val nim: String,
    val nama: String,
    val ipk: Double,
    val totalSks: Int,
    val email: String,
    val jurusan: String,
    val hobi: String,
    val fotoUrl: String = "https://via.placeholder.com/150"
)

data class MataKuliah(
    val nama: String,
    val sks: Int,
    val nilai: String
)

object MahasiswaRepository {
    private val listMahasiswa = mutableListOf(
        BiodataMahasiswa(
            nim = "23083000086",
            nama = "Elvya Lestari Pakpahan",
            ipk = 3.85,
            totalSks = 84,
            email = "23083000086@student.unmer.ac.id",
            jurusan = "Informatika",
            hobi = "Coding, Membaca, Traveling"
        ),
        BiodataMahasiswa(
            nim = "220101002",
            nama = "Budi Santoso",
            ipk = 3.65,
            totalSks = 80,
            email = "budi.s@student.unmer.ac.id",
            jurusan = "Sistem Informasi",
            hobi = "Musik, Olahraga"
        )
    )

    val listNilai = listOf(
        MataKuliah("Pemrograman Mobile", 3, "A"),
        MataKuliah("Pemrograman Web", 3, "A"),
        MataKuliah("Basis Data", 3, "B"),
        MataKuliah("Jaringan Komputer", 3, "B"),
        MataKuliah("Kecerdasan Buatan", 3, "A"),
        MataKuliah("Algoritma & Struktur Data", 4, "A"),
        MataKuliah("Matematika Diskrit", 3, "C"),
        MataKuliah("Bahasa Inggris", 2, "A")
    )

    fun getMahasiswaByNim(nim: String): BiodataMahasiswa? {
        return listMahasiswa.find { it.nim == nim }
    }
    
    fun getAllMahasiswa(): List<BiodataMahasiswa> = listMahasiswa

    fun updateMahasiswa(updated: BiodataMahasiswa) {
        val index = listMahasiswa.indexOfFirst { it.nim == updated.nim }
        if (index != -1) {
            listMahasiswa[index] = updated
        }
    }
}
