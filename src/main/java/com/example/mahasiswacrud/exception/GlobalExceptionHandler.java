package com.example.mahasiswacrud.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;
import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ModelAndView handleNotFound(NoSuchElementException ex, HttpServletRequest request) {
        ModelAndView mav = new ModelAndView("error/NotFound404");
        mav.addObject("error", "Data mahasiswa tidak ditemukan");
        mav.addObject("message", ex.getMessage());
        mav.addObject("url", request.getRequestURL());
        mav.addObject("timestamp", System.currentTimeMillis());
        return mav;
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public String handleDataIntegrityViolation(DataIntegrityViolationException ex,
                                               RedirectAttributes redirectAttributes) {
        String errorMessage = "Terjadi kesalahan data: ";

        if (ex.getMessage().contains("nim")) {
            errorMessage += "NIM sudah terdaftar dalam sistem";
        } else {
            errorMessage += "Data yang dimasukkan tidak valid atau sudah ada";
        }

        redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
        return "redirect:/mahasiswa";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleIllegalArgument(IllegalArgumentException ex,
                                        RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("errorMessage",
                "Data tidak valid: " + ex.getMessage());
        return "redirect:/mahasiswa";
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ModelAndView handleGeneral(Exception ex, HttpServletRequest request) {
        ModelAndView mav = new ModelAndView("error/InternalServerError500");
        mav.addObject("error", "Terjadi kesalahan sistem");
        mav.addObject("message", ex.getMessage());
        mav.addObject("url", request.getRequestURL());
        mav.addObject("timestamp", System.currentTimeMillis());
        return mav;
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleRuntimeException(RuntimeException ex,
                                         RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("errorMessage",
                "Terjadi kesalahan sistem: " + ex.getMessage());
        return "redirect:/";
    }
}