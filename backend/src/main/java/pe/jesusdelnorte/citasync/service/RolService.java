package pe.jesusdelnorte.citasync.service;

import java.util.List;
import java.util.Optional;
import pe.jesusdelnorte.citasync.service.dto.RolDTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.Rol}.
 */
public interface RolService {
    /**
     * Save a rol.
     *
     * @param rolDTO the entity to save.
     * @return the persisted entity.
     */
    RolDTO save(RolDTO rolDTO);

    /**
     * Updates a rol.
     *
     * @param rolDTO the entity to update.
     * @return the persisted entity.
     */
    RolDTO update(RolDTO rolDTO);

    /**
     * Partially updates a rol.
     *
     * @param rolDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RolDTO> partialUpdate(RolDTO rolDTO);

    /**
     * Get all the rols.
     *
     * @return the list of entities.
     */
    List<RolDTO> findAll();

    /**
     * Get the "id" rol.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RolDTO> findOne(Long id);

    /**
     * Delete the "id" rol.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
