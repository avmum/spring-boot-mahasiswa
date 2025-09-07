package com.example.mahasiswacrud.controller;

import com.example.mahasiswacrud.service.MahasiswaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private MahasiswaService mahasiswaService;

    @GetMapping("/")
    public String home(Model model) {
        try {
            long totalMahasiswa = mahasiswaService.getTotalMahasiswa();
            model.addAttribute("totalMahasiswa", totalMahasiswa);
        } catch (Exception e) {
            model.addAttribute("totalMahasiswa", 0);
            model.addAttribute("errorMessage", "Tidak dapat memuat statistik");
        }
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }
}