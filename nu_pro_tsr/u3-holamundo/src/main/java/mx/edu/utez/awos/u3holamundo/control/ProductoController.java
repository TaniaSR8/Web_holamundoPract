package mx.edu.utez.awos.u3holamundo.control;


import jakarta.validation.Valid;
import mx.edu.utez.awos.u3holamundo.control.dto.CreateUserDto;
import mx.edu.utez.awos.u3holamundo.control.dto.EntradaDto;
import mx.edu.utez.awos.u3holamundo.control.dto.ProductoResponseDTO;
import mx.edu.utez.awos.u3holamundo.model.Producto;
import mx.edu.utez.awos.u3holamundo.model.Usuario;
import mx.edu.utez.awos.u3holamundo.service.ProductoService;
import mx.edu.utez.awos.u3holamundo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @GetMapping
    public ResponseEntity<Page<ProductoResponseDTO>> listar(
            @RequestParam(defaultValue = "") String categoria,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<Producto> productos;
        if (categoria.isEmpty()) {
            productos = productoService.listarTodos(page, size);
        } else {
            productos = productoService.listarPorCategoria(categoria, page, size);
        }

        Page<ProductoResponseDTO> dtoPage = productos.map(p -> {
            ProductoResponseDTO dto = new ProductoResponseDTO();
            dto.setId(p.getId());
            dto.setNombre(p.getNombre());
            dto.setPrecio(p.getPrecio());
            dto.setCategoria(p.getCategoria());
            return dto;
        });

        return ResponseEntity.ok(dtoPage);
    }



    @Autowired
    ProductoService productoService;

    @Transactional(readOnly = true)
    public List<Producto> consultarProducto(){
        return productoService.listar();
    }
/*
    @GetMapping("/{id}")
    public ResponseEntity<Producto> buscarProducto(@PathVariable Long id){
        Producto producto = productoService.buscarProducto(id);
        if(producto != null){
            return ResponseEntity.ok(producto);
        }else{
            return ResponseEntity.notFound().build();
        }
    }
*/


    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> buscarProducto(@PathVariable Long id){
        Producto producto = productoService.buscarProducto(id);
        if(producto != null){
            ProductoResponseDTO dto = new ProductoResponseDTO();
            dto.setId(producto.getId());
            dto.setNombre(producto.getNombre());
            dto.setPrecio(producto.getPrecio());
            dto.setCategoria(producto.getCategoria());
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    //@PostMapping()
   /* public ResponseEntity<Object> registrarProducto(
            @Valid @RequestBody EntradaDto unDto){
        Producto productoNuevo = productoService.guardarProducto(unDto);

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("Status","201");
        respuesta.put("Message", "Producto resgistrado exitosamente");
        respuesta.put("data", productoNuevo);

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
        // response entity dice el body que responde y el status que va a llevar esa respuesta
    }
    */
    @PostMapping
    public ResponseEntity<ProductoResponseDTO> registrarProducto(
            @Valid @RequestBody EntradaDto unDto) {
        Producto productoNuevo = productoService.guardarProducto(unDto);

        ProductoResponseDTO dto = new ProductoResponseDTO();
        dto.setId(productoNuevo.getId());
        dto.setNombre(productoNuevo.getNombre());
        dto.setPrecio(productoNuevo.getPrecio());
        dto.setCategoria(productoNuevo.getCategoria());

        return new ResponseEntity<>(dto, HttpStatus.CREATED);


    }
}
