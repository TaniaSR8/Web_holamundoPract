package mx.edu.utez.awos.u3holamundo.repository;

import mx.edu.utez.awos.u3holamundo.model.Producto;
import mx.edu.utez.awos.u3holamundo.model.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Pageable;


@Repository
public interface RepositoryProducto extends JpaRepository<Producto, Long> {
    Page<Producto> findByCategoria(String categoria, Pageable pageable);
}




