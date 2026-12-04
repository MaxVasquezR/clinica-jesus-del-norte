package pe.jesusdelnorte.citasync.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.HorarioMedico;
import pe.jesusdelnorte.citasync.domain.enumeration.DiaSemana;

/**
 * Spring Data JPA repository for the HorarioMedico entity.
 */
@Repository
public interface HorarioMedicoRepository extends JpaRepository<HorarioMedico, Long> {
    default Optional<HorarioMedico> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<HorarioMedico> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<HorarioMedico> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select horarioMedico from HorarioMedico horarioMedico left join fetch horarioMedico.medico",
        countQuery = "select count(horarioMedico) from HorarioMedico horarioMedico"
    )
    Page<HorarioMedico> findAllWithToOneRelationships(Pageable pageable);

    @Query("select horarioMedico from HorarioMedico horarioMedico left join fetch horarioMedico.medico")
    List<HorarioMedico> findAllWithToOneRelationships();

    @Query("select horarioMedico from HorarioMedico horarioMedico left join fetch horarioMedico.medico where horarioMedico.id =:id")
    Optional<HorarioMedico> findOneWithToOneRelationships(@Param("id") Long id);

    List<HorarioMedico> findAllByMedicoId(Long medicoId);

    List<HorarioMedico> findAllByMedicoIdAndDiaSemanaAndActivoTrueOrderById(Long medicoId, DiaSemana diaSemana);
}
