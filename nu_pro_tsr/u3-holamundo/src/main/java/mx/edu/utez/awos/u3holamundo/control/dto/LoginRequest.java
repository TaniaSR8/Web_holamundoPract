package mx.edu.utez.awos.u3holamundo.control.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

// dto/LoginRequest.java
@Data
public class LoginRequest {
    @NotBlank
    private String username;
    @NotBlank private String password;
}