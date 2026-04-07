package mx.edu.utez.awos.u3holamundo.control.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// dto/AuthResponse.java
@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
}