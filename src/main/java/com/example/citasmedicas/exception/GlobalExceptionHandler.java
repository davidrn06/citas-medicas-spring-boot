package com.example.citasmedicas.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import javax.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public String manejarErrorGeneral(Exception ex, Model model, HttpServletRequest request) {
        model.addAttribute("titulo", "Error Inesperado");
        model.addAttribute("mensaje", "Vaya, algo no ha salido como esperábamos.");
        model.addAttribute("detalle", ex.getMessage());
        return "error";
    }

    @ExceptionHandler(org.springframework.security.access.AccessDeniedException.class)
    public String manejarAccesoDenegado(Model model) {
        model.addAttribute("titulo", "Acceso Denegado");
        model.addAttribute("mensaje", "No tienes permisos para ver esta sección.");
        model.addAttribute("detalle", "Se requiere un rol específico para acceder aquí.");
        return "error";
    }
}