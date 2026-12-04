package pe.jesusdelnorte.citasync.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.Paciente;

/**
 * Spring Data JPA repository for the Paciente entity.
 */
@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    default Optional<Paciente> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Paciente> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Paciente> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select paciente from Paciente paciente left join fetch paciente.persona left join fetch paciente.aseguradora",
        countQuery = "select count(paciente) from Paciente paciente"
    )
    Page<Paciente> findAllWithToOneRelationships(Pageable pageable);

    @Query("select paciente from Paciente paciente left join fetch paciente.persona left join fetch paciente.aseguradora")
    List<Paciente> findAllWithToOneRelationships();

    @Query(
        "select paciente from Paciente paciente left join fetch paciente.persona left join fetch paciente.aseguradora where paciente.id =:id"
    )
    Optional<Paciente> findOneWithToOneRelationships(@Param("id") Long id);

    boolean existsByPersonaId(Long personaId);
}
