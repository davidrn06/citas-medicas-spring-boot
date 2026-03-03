package com.example.citasmedicas.service;

import com.example.citasmedicas.model.Paciente;
import com.example.citasmedicas.model.Usuario;
import com.example.citasmedicas.repository.PacienteRepository;
import com.example.citasmedicas.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PacienteRepository pacienteRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          PacienteRepository pacienteRepository,
                          PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.pacienteRepository = pacienteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Usuario crearUsuario(String nombre, String email, String password, String rol) {
        if (usuarioRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("El email ya está registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setEmail(email);
        usuario.setPassword(passwordEncoder.encode(password));

        String rolFinal = rol.startsWith("ROLE_") ? rol : "ROLE_" + rol;
        Set<String> roles = new HashSet<>();
        roles.add(rolFinal);
        usuario.setRoles(roles);

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        if (rolFinal.equals("ROLE_PACIENTE")) {
            Paciente paciente = new Paciente();
            paciente.setNombre(nombre);
            paciente.setUsuario(usuarioGuardado);
            pacienteRepository.save(paciente);
        }

        return usuarioGuardado;
    }
}