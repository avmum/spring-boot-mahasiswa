package com.example.mahasiswacrud.controller;

import com.example.mahasiswacrud.entity.Mahasiswa;
import com.example.mahasiswacrud.service.MahasiswaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/mahasiswa")
public class MahasiswaController {

    @Autowired
    private MahasiswaService mahasiswaService;

    // Menampilkan daftar mahasiswa
    @GetMapping
    public String listMahasiswa(@RequestParam(name = "keyword", required = false) String keyword,
                                @RequestParam(name = "searchType", required = false) String searchType,
                                Model model) {
        try {
            List<Mahasiswa> mahasiswaList;

            if (keyword != null && !keyword.trim().isEmpty()) {
                switch (searchType != null ? searchType : "all") {
                    case "nim":
                        mahasiswaList = mahasiswaService.findByNim(keyword);
                        break;
                    case "nama":
                        mahasiswaList = mahasiswaService.findByNama(keyword);
                        break;
                    case "jurusan":
                        mahasiswaList = mahasiswaService.findByJurusan(keyword);
                        break;
                    default:
                        mahasiswaList = mahasiswaService.searchMahasiswa(keyword);
                }
                model.addAttribute("searchKeyword", keyword);
                model.addAttribute("searchType", searchType);
            } else {
                mahasiswaList = mahasiswaService.getAllMahasiswa();
            }

            model.addAttribute("mahasiswaList", mahasiswaList);
            model.addAttribute("totalMahasiswa", mahasiswaList.size());

        } catch (Exception e) {
            model.addAttribute("errorMessage", "Terjadi kesalahan saat mengambil data: " + e.getMessage());
            model.addAttribute("mahasiswaList", List.of());
        }

        return "mahasiswa/list";
    }

    // Menampilkan form tambah mahasiswa
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("mahasiswa", new Mahasiswa());
        model.addAttribute("pageTitle", "Tambah Mahasiswa Baru");
        return "mahasiswa/create";
    }

    // Menyimpan mahasiswa baru
    @PostMapping("/create")
    public String createMahasiswa(@Valid @ModelAttribute("mahasiswa") Mahasiswa mahasiswa,
                                  BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes,
                                  Model model) {
        // Validasi tambahan untuk NIM
        if (!bindingResult.hasErrors() && mahasiswaService.isNimExists(mahasiswa.getNim())) {
            bindingResult.rejectValue("nim", "error.mahasiswa", "NIM sudah terdaftar dalam sistem");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Tambah Mahasiswa Baru");
            return "mahasiswa/create";
        }

        try {
            mahasiswaService.saveMahasiswa(mahasiswa);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Mahasiswa " + mahasiswa.getNama() + " berhasil ditambahkan");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Gagal menambahkan mahasiswa: " + e.getMessage());
        }

        return "redirect:/mahasiswa";
    }

    // Menampilkan detail mahasiswa
    @GetMapping("/detail/{nim}")
    public String detailMahasiswa(@PathVariable("nim") String nim, Model model) {
        try {
            Optional<Mahasiswa> mahasiswa = mahasiswaService.getMahasiswaByNim(nim);
            if (mahasiswa.isPresent()) {
                model.addAttribute("mahasiswa", mahasiswa.get());
                return "mahasiswa/detail";
            } else {
                model.addAttribute("errorMessage", "Mahasiswa dengan NIM " + nim + " tidak ditemukan");
                return "redirect:/mahasiswa";
            }
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Terjadi kesalahan: " + e.getMessage());
            return "redirect:/mahasiswa";
        }
    }

    // Menampilkan form edit mahasiswa
    @GetMapping("/edit/{nim}")
    public String showEditForm(@PathVariable("nim") String nim, Model model) {
        try {
            Optional<Mahasiswa> mahasiswa = mahasiswaService.getMahasiswaByNim(nim);
            if (mahasiswa.isPresent()) {
                model.addAttribute("mahasiswa", mahasiswa.get());
                model.addAttribute("pageTitle", "Edit Data Mahasiswa");
                model.addAttribute("originalNim", nim);
                return "mahasiswa/edit";
            } else {
                model.addAttribute("errorMessage", "Mahasiswa dengan NIM " + nim + " tidak ditemukan");
                return "redirect:/mahasiswa";
            }
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Terjadi kesalahan: " + e.getMessage());
            return "redirect:/mahasiswa";
        }
    }

    // Mengupdate mahasiswa
    @PostMapping("/edit/{nim}")
    public String updateMahasiswa(@PathVariable("nim") String originalNim,
                                  @Valid @ModelAttribute("mahasiswa") Mahasiswa mahasiswa,
                                  BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes,
                                  Model model) {

        // Validasi NIM jika diubah
        if (!originalNim.equals(mahasiswa.getNim()) &&
                mahasiswaService.isNimExists(mahasiswa.getNim())) {
            bindingResult.rejectValue("nim", "error.mahasiswa", "NIM sudah terdaftar dalam sistem");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Data Mahasiswa");
            model.addAttribute("originalNim", originalNim);
            return "mahasiswa/edit";
        }

        try {
            // Jika NIM berubah, hapus data lama dan simpan data baru
            if (!originalNim.equals(mahasiswa.getNim())) {
                mahasiswaService.deleteMahasiswa(originalNim);
            }

            mahasiswaService.saveMahasiswa(mahasiswa);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Data mahasiswa " + mahasiswa.getNama() + " berhasil diperbarui");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Gagal memperbarui data: " + e.getMessage());
        }

        return "redirect:/mahasiswa";
    }

    // Menghapus mahasiswa
    @PostMapping("/delete/{nim}")
    public String deleteMahasiswa(@PathVariable("nim") String nim,
                                  RedirectAttributes redirectAttributes) {
        try {
            Optional<Mahasiswa> mahasiswa = mahasiswaService.getMahasiswaByNim(nim);
            if (mahasiswa.isPresent()) {
                mahasiswaService.deleteMahasiswa(nim);
                redirectAttributes.addFlashAttribute("successMessage",
                        "Mahasiswa " + mahasiswa.get().getNama() + " berhasil dihapus");
            } else {
                redirectAttributes.addFlashAttribute("errorMessage",
                        "Mahasiswa dengan NIM " + nim + " tidak ditemukan");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Gagal menghapus mahasiswa: " + e.getMessage());
        }

        return "redirect:/mahasiswa";
    }

    // API endpoint untuk validasi NIM (AJAX)
    @GetMapping("/check-nim/{nim}")
    @ResponseBody
    public boolean checkNimAvailability(@PathVariable("nim") String nim) {
        return !mahasiswaService.isNimExists(nim);
    }
}