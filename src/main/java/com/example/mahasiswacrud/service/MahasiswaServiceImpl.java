package com.example.mahasiswacrud.service;

import com.example.mahasiswacrud.entity.Mahasiswa;
import com.example.mahasiswacrud.repository.MahasiswaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MahasiswaServiceImpl implements MahasiswaService {

    @Autowired
    private MahasiswaRepository mahasiswaRepository;

    @Override
    public Mahasiswa saveMahasiswa(Mahasiswa mahasiswa) {
        return mahasiswaRepository.save(mahasiswa);
    }

    @Override
    public List<Mahasiswa> getAllMahasiswa() {
        return mahasiswaRepository.findAll();
    }

    @Override
    public Optional<Mahasiswa> getMahasiswaByNim(String nim) {
        return mahasiswaRepository.findById(nim);
    }

    @Override
    public Mahasiswa updateMahasiswa(Mahasiswa mahasiswa) {
        return mahasiswaRepository.save(mahasiswa);
    }

    @Override
    public void deleteMahasiswa(String nim) {
        mahasiswaRepository.deleteById(nim);
    }

    @Override
    public List<Mahasiswa> searchMahasiswa(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllMahasiswa();
        }
        return mahasiswaRepository.findByNimOrNamaContaining(keyword);
    }

    @Override
    public List<Mahasiswa> findByNama(String nama) {
        return mahasiswaRepository.findByNamaContainingIgnoreCase(nama);
    }

    @Override
    public List<Mahasiswa> findByNim(String nim) {
        return mahasiswaRepository.findByNimContaining(nim);
    }

    @Override
    public List<Mahasiswa> findByJurusan(String jurusan) {
        return mahasiswaRepository.findByJurusanContainingIgnoreCase(jurusan);
    }

    @Override
    public boolean isNimExists(String nim) {
        return mahasiswaRepository.existsByNim(nim);
    }

    @Override
    public long getTotalMahasiswa() {
        return mahasiswaRepository.count();
    }

    @Override
    public Map<String, Long> countMahasiswaByJurusan() {
        List<Object[]> result = mahasiswaRepository.countMahasiswaByJurusan();
        return result.stream()
                .collect(Collectors.toMap(
                        item -> (String) item[0],
                        item -> (Long) item[1]
                ));
    }
}