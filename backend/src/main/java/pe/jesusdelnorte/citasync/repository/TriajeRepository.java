package pe.jesusdelnorte.citasync.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.Triaje;

/**
 * Spring Data JPA repository for the Triaje entity.
 */
@Repository
public interface TriajeRepository extends JpaRepository<Triaje, Long> {
    default Optional<Triaje> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Triaje> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Triaje> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(value = "select triaje from Triaje triaje left join fetch triaje.cita", countQuery = "select count(triaje) from Triaje triaje")
    Page<Triaje> findAllWithToOneRelationships(Pageable pageable);

    @Query("select triaje from Triaje triaje left join fetch triaje.cita")
    List<Triaje> findAllWithToOneRelationships();

    @Query("select triaje from Triaje triaje left join fetch triaje.cita where triaje.id =:id")
    Optional<Triaje> findOneWithToOneRelationships(@Param("id") Long id);

    boolean existsByCitaId(Long citaId);

    Optional<Triaje> findOneByCitaId(Long citaId);
}
