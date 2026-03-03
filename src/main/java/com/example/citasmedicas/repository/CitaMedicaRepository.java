package com.example.citasmedicas.repository;

import com.example.citasmedicas.model.CitaMedica;
import com.example.citasmedicas.model.Paciente;
import com.example.citasmedicas.model.EstadoCita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Long> {

    List<CitaMedica> findByPaciente(Paciente paciente);

    List<CitaMedica> findByPacienteOrderByFechaDesc(Paciente paciente);

    List<CitaMedica> findByPacienteAndFecha(Paciente paciente, LocalDate fecha);

    List<CitaMedica> findByPacienteAndEstado(Paciente paciente, EstadoCita estado);

    List<CitaMedica> findByPacienteAndFechaAndEstado(Paciente paciente, LocalDate fecha, EstadoCita estado);

}