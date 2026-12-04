package pe.jesusdelnorte.citasync.service;

import java.util.Optional;
import pe.jesusdelnorte.citasync.service.dto.Cie10DTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.Cie10}.
 */
public interface Cie10Service {
    /**
     * Save a cie10.
     *
     * @param cie10DTO the entity to save.
     * @return the persisted entity.
     */
    Cie10DTO save(Cie10DTO cie10DTO);

    /**
     * Updates a cie10.
     *
     * @param cie10DTO the entity to update.
     * @return the persisted entity.
     */
    Cie10DTO update(Cie10DTO cie10DTO);

    /**
     * Partially updates a cie10.
     *
     * @param cie10DTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<Cie10DTO> partialUpdate(Cie10DTO cie10DTO);

    /**
     * Get the "id" cie10.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<Cie10DTO> findOne(Long id);

    /**
     * Delete the "id" cie10.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
