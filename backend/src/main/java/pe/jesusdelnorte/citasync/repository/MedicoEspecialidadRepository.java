package pe.jesusdelnorte.citasync.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.MedicoEspecialidad;

/**
 * Spring Data JPA repository for the MedicoEspecialidad entity.
 */
@Repository
public interface MedicoEspecialidadRepository extends JpaRepository<MedicoEspecialidad, Long> {
    default Optional<MedicoEspecialidad> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MedicoEspecialidad> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MedicoEspecialidad> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select medicoEspecialidad from MedicoEspecialidad medicoEspecialidad left join fetch medicoEspecialidad.medico left join fetch medicoEspecialidad.especialidad",
        countQuery = "select count(medicoEspecialidad) from MedicoEspecialidad medicoEspecialidad"
    )
    Page<MedicoEspecialidad> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select medicoEspecialidad from MedicoEspecialidad medicoEspecialidad left join fetch medicoEspecialidad.medico left join fetch medicoEspecialidad.especialidad"
    )
    List<MedicoEspecialidad> findAllWithToOneRelationships();

    @Query(
        "select medicoEspecialidad from MedicoEspecialidad medicoEspecialidad left join fetch medicoEspecialidad.medico left join fetch medicoEspecialidad.especialidad where medicoEspecialidad.id =:id"
    )
    Optional<MedicoEspecialidad> findOneWithToOneRelationships(@Param("id") Long id);

    List<MedicoEspecialidad> findAllByMedicoIdOrderById(Long medicoId);

    boolean existsByMedicoIdAndEspecialidadIdAndActivoTrue(Long medicoId, Long especialidadId);
}
