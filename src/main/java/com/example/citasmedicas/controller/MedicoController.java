package com.example.citasmedicas.controller;

import com.example.citasmedicas.model.CitaMedica;
import com.example.citasmedicas.model.EstadoCita;
import com.example.citasmedicas.repository.CitaMedicaRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/medico")
@PreAuthorize("hasRole('MEDICO')")
public class MedicoController {

    private final CitaMedicaRepository citaRepo;

    public MedicoController(CitaMedicaRepository citaRepo) {
        this.citaRepo = citaRepo;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("citasTotales", citaRepo.findAll());
        return "medico-dashboard";
    }

    @PostMapping("/citas/realizar/{id}")
    public String marcarRealizada(@PathVariable Long id) {
        CitaMedica cita = citaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));

        cita.setEstado(EstadoCita.REALIZADA);
        citaRepo.save(cita);

        return "redirect:/medico/dashboard";
    }
}