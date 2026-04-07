package mx.edu.utez.awos.u3holamundo.service;


//import mx.edu.utez.awos.u3holamundo.dto.CreateUserDto;
import mx.edu.utez.awos.u3holamundo.control.dto.CreateUserDto;
import mx.edu.utez.awos.u3holamundo.model.Usuario;
import mx.edu.utez.awos.u3holamundo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService {


    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario guardarUsuario(CreateUserDto unDto){

       Usuario usuarioExistente = usuarioRepository.findOneByEmail(unDto.getCorreo());


        if(usuarioExistente != null){
            throw new RuntimeException("El email ya esta registrado");

        }
        Usuario unUsuario = new Usuario();
        unUsuario.setNombre(unDto.getNombre());
        unUsuario.setApellido(unDto.getApellido());
        unUsuario.setEmail(unDto.getCorreo());

        Usuario usuarioGuardado = usuarioRepository.save(unUsuario);
        return usuarioGuardado;
    }

    @Transactional(readOnly = true)
    public List<Usuario> consultarUsuarios(){
        return usuarioRepository.findAll();
    }

}
