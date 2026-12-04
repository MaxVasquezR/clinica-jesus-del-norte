package pe.jesusdelnorte.citasync.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.PagoTransaccion;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoPago;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoComprobante;

/**
 * Spring Data JPA repository for the PagoTransaccion entity.
 */
@Repository
public interface PagoTransaccionRepository extends JpaRepository<PagoTransaccion, Long> {
    default Optional<PagoTransaccion> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<PagoTransaccion> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<PagoTransaccion> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select pagoTransaccion from PagoTransaccion pagoTransaccion left join fetch pagoTransaccion.cita",
        countQuery = "select count(pagoTransaccion) from PagoTransaccion pagoTransaccion"
    )
    Page<PagoTransaccion> findAllWithToOneRelationships(Pageable pageable);

    @Query("select pagoTransaccion from PagoTransaccion pagoTransaccion left join fetch pagoTransaccion.cita")
    List<PagoTransaccion> findAllWithToOneRelationships();

    @Query("select pagoTransaccion from PagoTransaccion pagoTransaccion left join fetch pagoTransaccion.cita where pagoTransaccion.id =:id")
    Optional<PagoTransaccion> findOneWithToOneRelationships(@Param("id") Long id);

    List<PagoTransaccion> findAllByCitaIdOrderById(Long citaId);

    Optional<PagoTransaccion> findFirstByCitaIdAndEstadoPago(Long citaId, EstadoPago estadoPago);

    long countByTipoComprobante(TipoComprobante tipoComprobante);
}
