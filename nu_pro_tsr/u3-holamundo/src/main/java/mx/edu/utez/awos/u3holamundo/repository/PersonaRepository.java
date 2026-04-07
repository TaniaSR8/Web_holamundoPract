package mx.edu.utez.awos.u3holamundo.repository;

import mx.edu.utez.awos.u3holamundo.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// repository/PersonaRepository.java
@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {

    Optional<Persona> findByUserId(Long userId);

    Optional<Persona> findByCurp(String curp);
}