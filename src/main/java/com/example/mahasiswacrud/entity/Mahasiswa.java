package com.example.mahasiswacrud.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Past;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "mahasiswa")
public class Mahasiswa {

    @Id
    @NotBlank(message = "NIM tidak boleh kosong")
    @Pattern(regexp = "^[0-9]{9}$", message = "NIM harus terdiri dari 10 digit angka")
    @Column(name = "nim", length = 9, unique = true)
    private String nim;

    @NotBlank(message = "Nama tidak boleh kosong")
    @Column(name = "nama", nullable = false, length = 100)
    private String nama;

    @NotBlank(message = "Jurusan tidak boleh kosong")
    @Column(name = "jurusan", nullable = false, length = 50)
    private String jurusan;

    @NotNull(message = "Tanggal lahir tidak boleh kosong")
    @Past(message = "Tanggal lahir harus di masa lalu")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "tanggal_lahir", nullable = false)
    private LocalDate tanggalLahir;

    // Default constructor
    public Mahasiswa() {}

    // Constructor with parameters
    public Mahasiswa(String nim, String nama, String jurusan, LocalDate tanggalLahir) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.tanggalLahir = tanggalLahir;
    }

    // Getters and Setters
    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    public LocalDate getTanggalLahir() {
        return tanggalLahir;
    }

    public void setTanggalLahir(LocalDate tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
    }

    @Override
    public String toString() {
        return "Mahasiswa{" +
                "nim='" + nim + '\'' +
                ", nama='" + nama + '\'' +
                ", jurusan='" + jurusan + '\'' +
                ", tanggalLahir=" + tanggalLahir +
                '}';
    }
}