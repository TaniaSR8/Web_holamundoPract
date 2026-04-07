package mx.edu.utez.awos.u3holamundo.service;

import lombok.RequiredArgsConstructor;
import mx.edu.utez.awos.u3holamundo.control.dto.AuthResponse;
import mx.edu.utez.awos.u3holamundo.control.dto.LoginRequest;
import mx.edu.utez.awos.u3holamundo.control.dto.RegisterRequest;
import mx.edu.utez.awos.u3holamundo.entity.Persona;
import mx.edu.utez.awos.u3holamundo.entity.Role;
import mx.edu.utez.awos.u3holamundo.repository.PersonaRepository;
import mx.edu.utez.awos.u3holamundo.repository.UserRepository;
import mx.edu.utez.awos.u3holamundo.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

// service/AuthService.java
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PersonaRepository personaRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;

    public AuthResponse login(LoginRequest request) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword())
        );
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow();
        return new AuthResponse(jwtUtil.generateToken(user));
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("El usuario ya existe");
        }

        // 1. Crear User
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.ROLE_USER)
                .build();
        userRepository.save(user);

        // 2. Crear Persona vinculada
        Persona persona = Persona.builder()
                .nombre(request.getNombre())
                .apellidoPaterno(request.getApellidoPaterno())
                .apellidoMaterno(request.getApellidoMaterno())
                .curp(request.getCurp())
                .fechaNacimiento(request.getFechaNacimiento())
                .telefono(request.getTelefono())
                .user(user)
                .build();
        personaRepository.save(persona);

        return new AuthResponse(jwtUtil.generateToken(user));
    }
}