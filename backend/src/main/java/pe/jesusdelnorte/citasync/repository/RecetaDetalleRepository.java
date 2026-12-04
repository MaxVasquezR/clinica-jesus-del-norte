package pe.jesusdelnorte.citasync.repository;

import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.RecetaDetalle;

/**
 * Spring Data JPA repository for the RecetaDetalle entity.
 */
@SuppressWarnings("unused")
@Repository
public interface RecetaDetalleRepository extends JpaRepository<RecetaDetalle, Long> {
    List<RecetaDetalle> findAllByAtencionIdOrderById(Long atencionId);
}
