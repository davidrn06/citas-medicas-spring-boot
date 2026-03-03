package com.example.citasmedicas.service;

import com.example.citasmedicas.dto.PacienteDTO;
import com.example.citasmedicas.model.Paciente;
import com.example.citasmedicas.model.Usuario;
import com.example.citasmedicas.repository.PacienteRepository;
import org.springframework.stereotype.Service;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public Paciente obtenerPorUsuario(Usuario usuario) {
        return pacienteRepository.findByUsuario(usuario)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
    }

    public void actualizarPerfil(Usuario usuario, PacienteDTO dto) {
        Paciente paciente = obtenerPorUsuario(usuario);
        paciente.setNombre(dto.getNombre());
        paciente.setApellidos(dto.getApellidos());
        paciente.setFechaNacimiento(dto.getFechaNacimiento());
        paciente.setTelefono(dto.getTelefono());
        pacienteRepository.save(paciente);
    }
}