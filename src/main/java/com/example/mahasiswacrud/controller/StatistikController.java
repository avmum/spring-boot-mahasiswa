package com.example.mahasiswacrud.controller;

import com.example.mahasiswacrud.service.MahasiswaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.Map;

@Controller
@RequestMapping("/statistik")
public class StatistikController {

    @Autowired
    private MahasiswaService mahasiswaService;

    @GetMapping
    public String showStatistik(Model model) {
        long totalMahasiswa = mahasiswaService.getTotalMahasiswa();
        Map<String, Long> jumlahPerJurusan = mahasiswaService.countMahasiswaByJurusan();

        model.addAttribute("totalMahasiswa", totalMahasiswa);
        model.addAttribute("jumlahPerJurusan", jumlahPerJurusan);

        return "mahasiswa/statistik";
    }
}