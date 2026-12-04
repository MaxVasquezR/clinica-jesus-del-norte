package pe.jesusdelnorte.citasync.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.AtencionDiagnostico;

/**
 * Spring Data JPA repository for the AtencionDiagnostico entity.
 */
@Repository
public interface AtencionDiagnosticoRepository extends JpaRepository<AtencionDiagnostico, Long> {
    default Optional<AtencionDiagnostico> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<AtencionDiagnostico> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<AtencionDiagnostico> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select atencionDiagnostico from AtencionDiagnostico atencionDiagnostico left join fetch atencionDiagnostico.cie10",
        countQuery = "select count(atencionDiagnostico) from AtencionDiagnostico atencionDiagnostico"
    )
    Page<AtencionDiagnostico> findAllWithToOneRelationships(Pageable pageable);

    @Query("select atencionDiagnostico from AtencionDiagnostico atencionDiagnostico left join fetch atencionDiagnostico.cie10")
    List<AtencionDiagnostico> findAllWithToOneRelationships();

    @Query(
        "select atencionDiagnostico from AtencionDiagnostico atencionDiagnostico left join fetch atencionDiagnostico.cie10 where atencionDiagnostico.id =:id"
    )
    Optional<AtencionDiagnostico> findOneWithToOneRelationships(@Param("id") Long id);

    List<AtencionDiagnostico> findAllByAtencionIdOrderById(Long atencionId);

    boolean existsByAtencionId(Long atencionId);

    boolean existsByAtencionIdAndCie10Id(Long atencionId, Long cie10Id);
}
