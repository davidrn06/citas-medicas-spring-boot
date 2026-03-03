package com.example.citasmedicas.controller;

import com.example.citasmedicas.model.*;
import com.example.citasmedicas.repository.*;
import com.example.citasmedicas.service.CitaMedicaService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/citas")
public class CitaController {

    private final CitaMedicaRepository citaRepo;
    private final CitaMedicaService citaService;
    private final PacienteRepository pacienteRepo;
    private final UsuarioRepository usuarioRepo;

    public CitaController(CitaMedicaRepository citaRepo, CitaMedicaService citaService,
                          PacienteRepository pacienteRepo, UsuarioRepository usuarioRepo) {
        this.citaRepo = citaRepo;
        this.citaService = citaService;
        this.pacienteRepo = pacienteRepo;
        this.usuarioRepo = usuarioRepo;
    }

    @GetMapping
    public String listarCitas(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) EstadoCita estado,
            Model model, Authentication auth) {

        Usuario usuario = usuarioRepo.findByEmail(auth.getName()).orElseThrow();
        Paciente paciente = pacienteRepo.findByUsuario(usuario)
                .orElseThrow(() -> new RuntimeException("Perfil de paciente no encontrado"));

        List<CitaMedica> citas;
        if (fecha != null && estado != null) {
            citas = citaRepo.findByPacienteAndFechaAndEstado(paciente, fecha, estado);
        } else if (fecha != null) {
            citas = citaRepo.findByPacienteAndFecha(paciente, fecha);
        } else if (estado != null) {
            citas = citaRepo.findByPacienteAndEstado(paciente, estado);
        } else {
            citas = citaRepo.findByPacienteOrderByFechaDesc(paciente);
        }

        model.addAttribute("citas", citas);
        model.addAttribute("nuevaCita", new CitaMedica());
        return "citas";
    }

    @GetMapping("/detalle/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        CitaMedica cita = citaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));
        model.addAttribute("cita", cita);
        return "detalle_cita";
    }

    @PostMapping("/solicitar")
    public String solicitarCita(@ModelAttribute CitaMedica nuevaCita, Authentication auth) {
        Usuario usuario = usuarioRepo.findByEmail(auth.getName()).orElseThrow();
        Paciente paciente = pacienteRepo.findByUsuario(usuario).orElseThrow();
        nuevaCita.setPaciente(paciente);
        nuevaCita.setEstado(EstadoCita.PROGRAMADA);
        citaRepo.save(nuevaCita);
        return "redirect:/citas";
    }

    @PostMapping("/cancelar/{id}")
    public String cancelarCita(@PathVariable Long id) {
        CitaMedica cita = citaRepo.findById(id).orElseThrow();
        cita.setEstado(EstadoCita.CANCELADA);
        citaRepo.save(cita);
        return "redirect:/citas";
    }
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        CitaMedica cita = citaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));

        if (!cita.getEstado().equals(EstadoCita.PROGRAMADA)) {
            return "redirect:/citas?error=No+se+puede+editar+una+cita+finalizada+o+cancelada";
        }

        model.addAttribute("cita", cita);
        return "editar_cita";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarCita(@PathVariable Long id, @ModelAttribute CitaMedica citaActualizada) {
        CitaMedica citaExistente = citaRepo.findById(id).orElseThrow();

        citaExistente.setFecha(citaActualizada.getFecha());
        citaExistente.setHora(citaActualizada.getHora());
        citaExistente.setEspecialidad(citaActualizada.getEspecialidad());
        citaExistente.setDescripcion(citaActualizada.getDescripcion());

        citaRepo.save(citaExistente);
        return "redirect:/citas";
    }
}