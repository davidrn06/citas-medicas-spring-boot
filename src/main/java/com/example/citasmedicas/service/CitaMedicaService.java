package com.example.citasmedicas.service;

import com.example.citasmedicas.model.CitaMedica;
import com.example.citasmedicas.model.Paciente;
import com.example.citasmedicas.repository.CitaMedicaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CitaMedicaService {

    private final CitaMedicaRepository citaRepo;

    public CitaMedicaService(CitaMedicaRepository citaRepo) {
        this.citaRepo = citaRepo;
    }

    public List<CitaMedica> obtenerCitas(Paciente paciente) {
        return citaRepo.findByPacienteOrderByFechaDesc(paciente);
    }

    public CitaMedica obtenerCita(Long id) {
        return citaRepo.findById(id).orElseThrow(() -> new RuntimeException("Cita no encontrada"));
    }
}