package pe.jesusdelnorte.citasync.service;

import java.util.List;
import java.util.Optional;
import pe.jesusdelnorte.citasync.service.dto.AtencionMedicaDTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.AtencionMedica}.
 */
public interface AtencionMedicaService {
    /**
     * Save a atencionMedica.
     *
     * @param atencionMedicaDTO the entity to save.
     * @return the persisted entity.
     */
    AtencionMedicaDTO save(AtencionMedicaDTO atencionMedicaDTO);

    /**
     * Updates a atencionMedica.
     *
     * @param atencionMedicaDTO the entity to update.
     * @return the persisted entity.
     */
    AtencionMedicaDTO update(AtencionMedicaDTO atencionMedicaDTO);

    /**
     * Partially updates a atencionMedica.
     *
     * @param atencionMedicaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AtencionMedicaDTO> partialUpdate(AtencionMedicaDTO atencionMedicaDTO);

    /**
     * Get all the atencionMedicas.
     *
     * @return the list of entities.
     */
    List<AtencionMedicaDTO> findAll();

    /**
     * Get all the atencionMedicas with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    List<AtencionMedicaDTO> findAllWithEagerRelationships();

    /**
     * Get the "id" atencionMedica.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AtencionMedicaDTO> findOne(Long id);

    /**
     * Delete the "id" atencionMedica.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
