package mx.edu.utez.awos.u3holamundo.control.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class RegisterRequest {
    @NotBlank
    private String username;
    @NotBlank private String password;
    @NotBlank private String nombre;
    @NotBlank private String apellidoPaterno;
    private  String apellidoMaterno;
    private  String curp;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaNacimiento;
    private  String telefono;
}