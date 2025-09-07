package com.example.mahasiswacrud.service;

import com.example.mahasiswacrud.entity.Mahasiswa;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface MahasiswaService {

    // Method untuk menyimpan mahasiswa baru
    Mahasiswa saveMahasiswa(Mahasiswa mahasiswa);

    // Method untuk mendapatkan semua mahasiswa
    List<Mahasiswa> getAllMahasiswa();

    // Method untuk mendapatkan mahasiswa berdasarkan NIM
    Optional<Mahasiswa> getMahasiswaByNim(String nim);

    // Method untuk update mahasiswa
    Mahasiswa updateMahasiswa(Mahasiswa mahasiswa);

    // Method untuk menghapus mahasiswa berdasarkan NIM
    void deleteMahasiswa(String nim);

    // Method untuk pencarian mahasiswa berdasarkan keyword
    List<Mahasiswa> searchMahasiswa(String keyword);

    // Method untuk pencarian berdasarkan nama
    List<Mahasiswa> findByNama(String nama);

    // Method untuk pencarian berdasarkan NIM
    List<Mahasiswa> findByNim(String nim);

    // Method untuk pencarian berdasarkan jurusan
    List<Mahasiswa> findByJurusan(String jurusan);

    // Method untuk cek apakah NIM sudah ada
    boolean isNimExists(String nim);

    // Method untuk mendapatkan total mahasiswa
    long getTotalMahasiswa();

    // Metode baru untuk mendapatkan jumlah mahasiswa per jurusan
    Map<String, Long> countMahasiswaByJurusan();
}