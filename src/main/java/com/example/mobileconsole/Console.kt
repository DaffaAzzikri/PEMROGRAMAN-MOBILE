package com.example.mobileconsole

import java.util.Scanner

data class InfoTambahan(val tahunMasuk: Int, val nomorTelepon: String)

class Mahasiswa(nimInput: String, namaInput: String, jurusanInput: String?) {
    val nim: String = nimInput
    var nama: String = namaInput
    var jurusan: String? = jurusanInput

    var info: InfoTambahan? = null

    var ipk: Double = 0.0
        set(value) {
            field = if (value in 0.0..4.0) value else 0.0
        }

    fun printData() {
        val namaJurusan = jurusan ?: "Belum Memilih Jurusan"
        val teksInfo = if (info != null) " | Tahun Masuk: ${info?.tahunMasuk} | No HP: ${info?.nomorTelepon}" else ""
        println("NIM: $nim | Nama: $nama | Jurusan: $namaJurusan | IPK: $ipk$teksInfo")
    }
}

fun main() {
    val scanner = Scanner(System.`in`)
    val dataMahasiswa = ArrayList<Mahasiswa>()

    var isRunning = true

    while (isRunning) {
        println("\nMOBILE CRUD")
        println("1. Tambah Data")
        println("2. List Data")
        println("3. Edit Data")
        println("4. Hapus Data")
        println("5. Show Data (Key, Value)")
        println("6. Keluar")
        print("Pilih menu (1-6): ")

        when (scanner.nextLine()) {
            "1" -> {
                print("Masukkan NIM: ")
                val nim = scanner.nextLine()
                print("Masukkan Nama: ")
                val nama = scanner.nextLine()
                print("Masukkan Jurusan (kosongkan jika belum ada): ")
                val jurusanInput = scanner.nextLine()
                val jurusan = jurusanInput.ifEmpty { null }

                val mhsBaru = Mahasiswa(nim, nama, jurusan)
                print("Masukkan IPK awal: ")
                mhsBaru.ipk = scanner.nextLine().toDoubleOrNull() ?: 0.0

                print("Masukkan Tahun Masuk: ")
                val tahun = scanner.nextLine().toIntOrNull() ?: 2026
                print("Masukkan Nomor HP: ")
                val noHp = scanner.nextLine()

                mhsBaru.info = InfoTambahan(tahun, noHp)

                dataMahasiswa.add(mhsBaru)
                println("Data berhasil ditambahkan!")
            }
            "2" -> {
                if (dataMahasiswa.isEmpty()) {
                    println("Data masih kosong.")
                } else {
                    println("\n Daftar Mahasiswa ")
                    for (mhs in dataMahasiswa) {
                        mhs.printData()
                    }
                }
            }
            "3" -> {
                print("Masukkan NIM mahasiswa yang ingin diedit: ")
                val nimEdit = scanner.nextLine()
                val mhs = dataMahasiswa.find { it.nim == nimEdit }

                if (mhs != null) {
                    print("Masukkan Nama baru (sebelumnya ${mhs.nama}): ")
                    mhs.nama = scanner.nextLine()
                    print("Masukkan IPK baru: ")
                    mhs.ipk = scanner.nextLine().toDoubleOrNull() ?: mhs.ipk
                    println("Data berhasil diupdate!")
                } else {
                    println("Mahasiswa dengan NIM $nimEdit tidak ditemukan.")
                }
            }
            "4" -> {
                print("Masukkan NIM mahasiswa yang ingin dihapus: ")
                val nimHapus = scanner.nextLine()
                val mhs = dataMahasiswa.find { it.nim == nimHapus }

                if (mhs != null) {
                    dataMahasiswa.remove(mhs)
                    println("Data berhasil dihapus!")
                } else {
                    println("Mahasiswa dengan NIM $nimHapus tidak ditemukan.")
                }
            }
            "5" -> {
                val mapMahasiswa: Map<String, Mahasiswa> = dataMahasiswa.associateBy { it.nim }

                if (mapMahasiswa.isEmpty()) {
                    println("Data masih kosong.")
                } else {
                    println("\n Data Format [Key -> Value]")
                    mapMahasiswa.forEach { (key, value) ->
                        val teksJurusan = value.jurusan ?: "Belum Memilih"
                        val teksTahun = value.info?.tahunMasuk ?: "-"
                        val teksHp = value.info?.nomorTelepon ?: "-"

                        println("Key (NIM): $key -> Value: [Nama: ${value.nama}, Jurusan: $teksJurusan, IPK: ${value.ipk}, Tahun Masuk: $teksTahun, No HP: $teksHp]")
                    }
                }
            }
            "6" -> {
                isRunning = false
                println("Keluar dari program...")
            }
            else -> {
                println("Pilihan tidak valid, silakan coba lagi.")
            }
        }
    }
}