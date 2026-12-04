package pe.jesusdelnorte.citasync.service;

import java.util.List;
import java.util.Optional;
import pe.jesusdelnorte.citasync.service.dto.HistorialCitaDTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.HistorialCita}.
 */
public interface HistorialCitaService {
    /**
     * Save a historialCita.
     *
     * @param historialCitaDTO the entity to save.
     * @return the persisted entity.
     */
    HistorialCitaDTO save(HistorialCitaDTO historialCitaDTO);

    /**
     * Updates a historialCita.
     *
     * @param historialCitaDTO the entity to update.
     * @return the persisted entity.
     */
    HistorialCitaDTO update(HistorialCitaDTO historialCitaDTO);

    /**
     * Partially updates a historialCita.
     *
     * @param historialCitaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<HistorialCitaDTO> partialUpdate(HistorialCitaDTO historialCitaDTO);

    /**
     * Get all the historialCitas.
     *
     * @return the list of entities.
     */
    List<HistorialCitaDTO> findAll();

    /**
     * Get all the historialCitas with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    List<HistorialCitaDTO> findAllWithEagerRelationships();

    /**
     * Get the "id" historialCita.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<HistorialCitaDTO> findOne(Long id);

    /**
     * Delete the "id" historialCita.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
