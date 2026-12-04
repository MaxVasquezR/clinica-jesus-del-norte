package pe.jesusdelnorte.citasync.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.Persona;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoDocumento;

/**
 * Spring Data JPA repository for the Persona entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {
    Optional<Persona> findOneByTipoDocumentoAndNumeroDocumento(TipoDocumento tipoDocumento, String numeroDocumento);
}
