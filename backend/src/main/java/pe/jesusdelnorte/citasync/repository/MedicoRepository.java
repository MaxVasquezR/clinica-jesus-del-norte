package pe.jesusdelnorte.citasync.repository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.Medico;

/**
 * Spring Data JPA repository for the Medico entity.
 */
@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long>, JpaSpecificationExecutor<Medico> {
    default Optional<Medico> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Medico> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Medico> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select medico from Medico medico left join fetch medico.persona",
        countQuery = "select count(medico) from Medico medico"
    )
    Page<Medico> findAllWithToOneRelationships(Pageable pageable);

    @Query("select medico from Medico medico left join fetch medico.persona")
    List<Medico> findAllWithToOneRelationships();

    @Query("select medico from Medico medico left join fetch medico.persona where medico.id =:id")
    Optional<Medico> findOneWithToOneRelationships(@Param("id") Long id);

    boolean existsByCodigoColegiatura(String codigoColegiatura);

    boolean existsByPersonaId(Long personaId);

    Optional<Medico> findOneByPersonaId(Long personaId);

    /** Médicos con la especialidad activa; la base lo resuelve con un EXISTS sobre medico_especialidad. */
    @Query(
        value = "select medico from Medico medico where exists (select 1 from MedicoEspecialidad me where me.medico = medico and me.especialidad.id = :especialidadId and me.activo = true)",
        countQuery = "select count(medico) from Medico medico where exists (select 1 from MedicoEspecialidad me where me.medico = medico and me.especialidad.id = :especialidadId and me.activo = true)"
    )
    Page<Medico> findAllConEspecialidadActiva(@Param("especialidadId") Long especialidadId, Pageable pageable);

    /** Citas e ingresos por médico activo en [desde, hasta). Reemplaza al procedimiento almacenado de SQL Server. */
    @Query(
        "select medico.id as medicoId, concat(persona.nombres, ' ', persona.apellidos) as medico, medico.codigoColegiatura as codigoColegiatura, " +
            "count(cita.id) as totalCitas, " +
            "sum(case when cita.estado = pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita.FINALIZADA then 1 else 0 end) as finalizadas, " +
            "sum(case when cita.estado = pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita.CANCELADA then 1 else 0 end) as canceladas, " +
            "sum(case when cita.estado = pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita.NO_ASISTIO then 1 else 0 end) as noAsistio, " +
            "coalesce(sum(pago.montoTotal), 0) as recaudado " +
            "from Medico medico join medico.persona persona " +
            "left join CitaMedica cita on cita.medico = medico and cita.fechaHoraCita >= :desde and cita.fechaHoraCita < :hasta " +
            "left join PagoTransaccion pago on pago.cita = cita and pago.estadoPago = pe.jesusdelnorte.citasync.domain.enumeration.EstadoPago.PAGADO " +
            "where medico.activo = true " +
            "group by medico.id, persona.nombres, persona.apellidos, medico.codigoColegiatura " +
            "order by count(cita.id) desc, concat(persona.nombres, ' ', persona.apellidos)"
    )
    List<ResumenCitasMedico> resumenCitasPorMedico(@Param("desde") Instant desde, @Param("hasta") Instant hasta);

    /** Fila del reporte de citas por médico. */
    interface ResumenCitasMedico {
        Long getMedicoId();

        String getMedico();

        String getCodigoColegiatura();

        Long getTotalCitas();

        Long getFinalizadas();

        Long getCanceladas();

        Long getNoAsistio();

        BigDecimal getRecaudado();
    }
}
