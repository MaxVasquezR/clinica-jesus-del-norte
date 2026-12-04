package pe.jesusdelnorte.citasync.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.AtencionMedica;

/**
 * Spring Data JPA repository for the AtencionMedica entity.
 */
@Repository
public interface AtencionMedicaRepository extends JpaRepository<AtencionMedica, Long> {
    default Optional<AtencionMedica> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<AtencionMedica> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<AtencionMedica> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select atencionMedica from AtencionMedica atencionMedica left join fetch atencionMedica.cita",
        countQuery = "select count(atencionMedica) from AtencionMedica atencionMedica"
    )
    Page<AtencionMedica> findAllWithToOneRelationships(Pageable pageable);

    @Query("select atencionMedica from AtencionMedica atencionMedica left join fetch atencionMedica.cita")
    List<AtencionMedica> findAllWithToOneRelationships();

    @Query("select atencionMedica from AtencionMedica atencionMedica left join fetch atencionMedica.cita where atencionMedica.id =:id")
    Optional<AtencionMedica> findOneWithToOneRelationships(@Param("id") Long id);

    boolean existsByCitaId(Long citaId);

    Optional<AtencionMedica> findOneByCitaId(Long citaId);
}
