package pe.jesusdelnorte.citasync.service;

import java.util.List;
import java.util.Optional;
import pe.jesusdelnorte.citasync.service.dto.AtencionDiagnosticoDTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.AtencionDiagnostico}.
 */
public interface AtencionDiagnosticoService {
    /**
     * Save a atencionDiagnostico.
     *
     * @param atencionDiagnosticoDTO the entity to save.
     * @return the persisted entity.
     */
    AtencionDiagnosticoDTO save(AtencionDiagnosticoDTO atencionDiagnosticoDTO);

    /**
     * Updates a atencionDiagnostico.
     *
     * @param atencionDiagnosticoDTO the entity to update.
     * @return the persisted entity.
     */
    AtencionDiagnosticoDTO update(AtencionDiagnosticoDTO atencionDiagnosticoDTO);

    /**
     * Partially updates a atencionDiagnostico.
     *
     * @param atencionDiagnosticoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AtencionDiagnosticoDTO> partialUpdate(AtencionDiagnosticoDTO atencionDiagnosticoDTO);

    /**
     * Get all the atencionDiagnosticos.
     *
     * @return the list of entities.
     */
    List<AtencionDiagnosticoDTO> findAll();

    /**
     * Get all the atencionDiagnosticos with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    List<AtencionDiagnosticoDTO> findAllWithEagerRelationships();

    /**
     * Get the "id" atencionDiagnostico.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AtencionDiagnosticoDTO> findOne(Long id);

    /**
     * Delete the "id" atencionDiagnostico.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
