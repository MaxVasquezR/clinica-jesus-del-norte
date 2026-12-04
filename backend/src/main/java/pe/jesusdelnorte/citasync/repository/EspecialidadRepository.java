package pe.jesusdelnorte.citasync.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.Especialidad;

/**
 * Spring Data JPA repository for the Especialidad entity.
 */
@SuppressWarnings("unused")
@Repository
public interface EspecialidadRepository extends JpaRepository<Especialidad, Long> {
    boolean existsByNombre(String nombre);

    boolean existsByNombreAndIdNot(String nombre, Long id);
}
