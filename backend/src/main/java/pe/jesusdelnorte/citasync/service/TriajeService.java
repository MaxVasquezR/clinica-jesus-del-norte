package pe.jesusdelnorte.citasync.service;

import java.util.List;
import java.util.Optional;
import pe.jesusdelnorte.citasync.service.dto.TriajeDTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.Triaje}.
 */
public interface TriajeService {
    /**
     * Save a triaje.
     *
     * @param triajeDTO the entity to save.
     * @return the persisted entity.
     */
    TriajeDTO save(TriajeDTO triajeDTO);

    /**
     * Updates a triaje.
     *
     * @param triajeDTO the entity to update.
     * @return the persisted entity.
     */
    TriajeDTO update(TriajeDTO triajeDTO);

    /**
     * Partially updates a triaje.
     *
     * @param triajeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TriajeDTO> partialUpdate(TriajeDTO triajeDTO);

    /**
     * Get all the triajes.
     *
     * @return the list of entities.
     */
    List<TriajeDTO> findAll();

    /**
     * Get all the triajes with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    List<TriajeDTO> findAllWithEagerRelationships();

    /**
     * Get the "id" triaje.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TriajeDTO> findOne(Long id);

    /**
     * Delete the "id" triaje.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
