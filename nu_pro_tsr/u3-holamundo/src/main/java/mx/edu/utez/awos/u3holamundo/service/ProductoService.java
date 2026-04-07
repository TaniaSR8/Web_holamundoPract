package mx.edu.utez.awos.u3holamundo.service;

import mx.edu.utez.awos.u3holamundo.control.dto.EntradaDto;
import mx.edu.utez.awos.u3holamundo.model.Producto;
import mx.edu.utez.awos.u3holamundo.repository.RepositoryProducto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private RepositoryProducto repositoryProducto;

    public Producto guardarProducto(EntradaDto unDto){
        Producto unProducto = new Producto();
        unProducto.setNombre(unDto.getNombre());
        unProducto.setPrecio(unDto.getPrecio());
        unProducto.setCategoria(unDto.getCategoria());
        return repositoryProducto.save(unProducto);
    }

    public Producto buscarProducto(Long id){
        Optional<Producto> optProducto = repositoryProducto.findById(id);
        return optProducto.orElse(null);
    }

    @Transactional(readOnly = true)
    public List<Producto> listar() {
        return repositoryProducto.findAll();
    }

    @Transactional(readOnly = true)
    public Page<Producto> listarTodos(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repositoryProducto.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Page<Producto> listarPorCategoria(String categoria, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repositoryProducto.findByCategoria(categoria, pageable);
    }
}
