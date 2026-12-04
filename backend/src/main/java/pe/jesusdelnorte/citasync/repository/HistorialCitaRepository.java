package pe.jesusdelnorte.citasync.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.HistorialCita;

/**
 * Spring Data JPA repository for the HistorialCita entity.
 */
@Repository
public interface HistorialCitaRepository extends JpaRepository<HistorialCita, Long> {
    default Optional<HistorialCita> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<HistorialCita> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<HistorialCita> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select historialCita from HistorialCita historialCita left join fetch historialCita.cita",
        countQuery = "select count(historialCita) from HistorialCita historialCita"
    )
    Page<HistorialCita> findAllWithToOneRelationships(Pageable pageable);

    @Query("select historialCita from HistorialCita historialCita left join fetch historialCita.cita")
    List<HistorialCita> findAllWithToOneRelationships();

    @Query("select historialCita from HistorialCita historialCita left join fetch historialCita.cita where historialCita.id =:id")
    Optional<HistorialCita> findOneWithToOneRelationships(@Param("id") Long id);

    List<HistorialCita> findAllByCitaIdOrderById(Long citaId);
}
