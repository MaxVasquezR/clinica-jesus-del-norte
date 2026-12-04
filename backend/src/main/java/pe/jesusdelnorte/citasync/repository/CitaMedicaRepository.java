package pe.jesusdelnorte.citasync.repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;

/**
 * Spring Data JPA repository for the CitaMedica entity.
 */
@Repository
public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Long>, JpaSpecificationExecutor<CitaMedica> {
    default Optional<CitaMedica> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<CitaMedica> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<CitaMedica> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select citaMedica from CitaMedica citaMedica left join fetch citaMedica.paciente left join fetch citaMedica.medico left join fetch citaMedica.especialidad",
        countQuery = "select count(citaMedica) from CitaMedica citaMedica"
    )
    Page<CitaMedica> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select citaMedica from CitaMedica citaMedica left join fetch citaMedica.paciente left join fetch citaMedica.medico left join fetch citaMedica.especialidad"
    )
    List<CitaMedica> findAllWithToOneRelationships();

    @Query(
        "select citaMedica from CitaMedica citaMedica left join fetch citaMedica.paciente left join fetch citaMedica.medico left join fetch citaMedica.especialidad where citaMedica.id =:id"
    )
    Optional<CitaMedica> findOneWithToOneRelationships(@Param("id") Long id);

    @Query(
        value = "select citaMedica from CitaMedica citaMedica where (:estado is null or citaMedica.estado = :estado) and (:medicoId is null or citaMedica.medico.id = :medicoId) and (:pacienteId is null or citaMedica.paciente.id = :pacienteId)",
        countQuery = "select count(citaMedica) from CitaMedica citaMedica where (:estado is null or citaMedica.estado = :estado) and (:medicoId is null or citaMedica.medico.id = :medicoId) and (:pacienteId is null or citaMedica.paciente.id = :pacienteId)"
    )
    Page<CitaMedica> buscar(
        @Param("estado") EstadoCita estado,
        @Param("medicoId") Long medicoId,
        @Param("pacienteId") Long pacienteId,
        Pageable pageable
    );

    /** Citas vigentes del médico que empiezan dentro de la ventana [desde, hasta). */
    @Query(
        "select citaMedica from CitaMedica citaMedica where citaMedica.medico.id = :medicoId and (:excluirId is null or citaMedica.id <> :excluirId) " +
            "and citaMedica.estado not in (pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita.CANCELADA, pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita.NO_ASISTIO) " +
            "and citaMedica.fechaHoraCita > :desde and citaMedica.fechaHoraCita < :hasta order by citaMedica.fechaHoraCita"
    )
    List<CitaMedica> findVigentesDelMedico(
        @Param("medicoId") Long medicoId,
        @Param("excluirId") Long excluirId,
        @Param("desde") Instant desde,
        @Param("hasta") Instant hasta
    );
}
