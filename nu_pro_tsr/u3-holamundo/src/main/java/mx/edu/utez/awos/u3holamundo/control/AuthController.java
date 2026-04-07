package mx.edu.utez.awos.u3holamundo.control;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mx.edu.utez.awos.u3holamundo.control.dto.AuthResponse;
import mx.edu.utez.awos.u3holamundo.control.dto.LoginRequest;
import mx.edu.utez.awos.u3holamundo.control.dto.RegisterRequest;
import mx.edu.utez.awos.u3holamundo.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// controller/AuthController.java
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(201).body(authService.register(request));
    }
}