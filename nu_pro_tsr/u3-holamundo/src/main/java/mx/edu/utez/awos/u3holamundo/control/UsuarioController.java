package mx.edu.utez.awos.u3holamundo.control;


import jakarta.validation.Valid;
//import mx.edu.utez.awos.u3holamundo.dto.CreateUserDto;
import mx.edu.utez.awos.u3holamundo.control.dto.CreateUserDto;
import mx.edu.utez.awos.u3holamundo.model.Usuario;
import mx.edu.utez.awos.u3holamundo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
// http://localhost:3000/api/usuarios path base

/*
Consultarr todos GET

 Registrar nuevo POST

 */

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    UsuarioService usuarioService;

    @GetMapping()
    public List<Usuario> consultarUsuarios(){
            List<Usuario> usuarios = usuarioService.consultarUsuarios();
            return usuarios;
    }

    @PostMapping()
    public ResponseEntity<Object> registrarUsuario(
            @Valid @RequestBody CreateUserDto unDto){
        Usuario usuarioNuevo = usuarioService.guardarUsuario(unDto);

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("Status","201");
        respuesta.put("Message", "Usuario resgistrado exitosamente");
        respuesta.put("data", usuarioNuevo);

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
        // response entity dice el body que responde y el status que va a llevar esa respuesta
    }



}
