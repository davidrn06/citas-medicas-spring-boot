package com.example.citasmedicas.controller;

import com.example.citasmedicas.dto.PacienteDTO;
import com.example.citasmedicas.model.Paciente;
import com.example.citasmedicas.model.Usuario;
import com.example.citasmedicas.repository.UsuarioRepository;
import com.example.citasmedicas.service.PacienteService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/paciente")
public class PacienteController {

    private final PacienteService pacienteService;
    private final UsuarioRepository userRepo;

    public PacienteController(PacienteService pacienteService, UsuarioRepository userRepo) {
        this.pacienteService = pacienteService;
        this.userRepo = userRepo;
    }

    @GetMapping("/perfil")
    public String verPerfil(Model model, Authentication auth) {
        Usuario user = userRepo.findByEmail(auth.getName()).orElseThrow();
        Paciente paciente = pacienteService.obtenerPorUsuario(user);
        model.addAttribute("paciente", paciente);
        model.addAttribute("pacienteDTO", new PacienteDTO());
        return "perfil";
    }

    @PostMapping("/perfil")
    public String actualizarPerfil(@ModelAttribute PacienteDTO dto, Authentication auth) {
        Usuario user = userRepo.findByEmail(auth.getName()).orElseThrow();
        pacienteService.actualizarPerfil(user, dto);
        return "redirect:/paciente/perfil";
    }
}