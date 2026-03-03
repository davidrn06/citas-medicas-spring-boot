package com.example.citasmedicas.repository;
import com.example.citasmedicas.model.Paciente;
import com.example.citasmedicas.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    Optional<Paciente> findByUsuario(Usuario usuario);
}