package com.example.mahasiswacrud.repository;

import com.example.mahasiswacrud.entity.Mahasiswa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MahasiswaRepository extends JpaRepository<Mahasiswa, String> {

    // Method untuk pencarian berdasarkan nama (case insensitive)
    List<Mahasiswa> findByNamaContainingIgnoreCase(String nama);

    // Method untuk pencarian berdasarkan NIM
    List<Mahasiswa> findByNimContaining(String nim);

    // Method untuk pencarian berdasarkan jurusan
    List<Mahasiswa> findByJurusanContainingIgnoreCase(String jurusan);

    // Custom query untuk pencarian berdasarkan NIM atau Nama
    @Query("SELECT m FROM Mahasiswa m WHERE " +
            "LOWER(m.nim) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(m.nama) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Mahasiswa> findByNimOrNamaContaining(@Param("keyword") String keyword);

    // Method untuk cek apakah NIM sudah ada
    boolean existsByNim(String nim);

    // Method untuk mencari berdasarkan jurusan
    List<Mahasiswa> findByJurusan(String jurusan);

    // Metode kustom baru untuk statistik
    @Query("SELECT m.jurusan, COUNT(m) FROM Mahasiswa m GROUP BY m.jurusan")
    List<Object[]> countMahasiswaByJurusan();
}