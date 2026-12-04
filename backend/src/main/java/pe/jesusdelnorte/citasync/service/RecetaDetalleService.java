package pe.jesusdelnorte.citasync.service;

import java.util.List;
import java.util.Optional;
import pe.jesusdelnorte.citasync.service.dto.RecetaDetalleDTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.RecetaDetalle}.
 */
public interface RecetaDetalleService {
    /**
     * Save a recetaDetalle.
     *
     * @param recetaDetalleDTO the entity to save.
     * @return the persisted entity.
     */
    RecetaDetalleDTO save(RecetaDetalleDTO recetaDetalleDTO);

    /**
     * Updates a recetaDetalle.
     *
     * @param recetaDetalleDTO the entity to update.
     * @return the persisted entity.
     */
    RecetaDetalleDTO update(RecetaDetalleDTO recetaDetalleDTO);

    /**
     * Partially updates a recetaDetalle.
     *
     * @param recetaDetalleDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RecetaDetalleDTO> partialUpdate(RecetaDetalleDTO recetaDetalleDTO);

    /**
     * Get all the recetaDetalles.
     *
     * @return the list of entities.
     */
    List<RecetaDetalleDTO> findAll();

    /**
     * Get the "id" recetaDetalle.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RecetaDetalleDTO> findOne(Long id);

    /**
     * Delete the "id" recetaDetalle.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
