package pe.jesusdelnorte.citasync.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.Aseguradora;

/**
 * Spring Data JPA repository for the Aseguradora entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AseguradoraRepository extends JpaRepository<Aseguradora, Long> {
    boolean existsByNombre(String nombre);

    boolean existsByNombreAndIdNot(String nombre, Long id);
}
