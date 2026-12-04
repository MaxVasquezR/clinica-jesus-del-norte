package pe.jesusdelnorte.citasync.service;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.jesusdelnorte.citasync.service.dto.AseguradoraDTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.Aseguradora}.
 */
public interface AseguradoraService {
    /**
     * Save a aseguradora.
     *
     * @param aseguradoraDTO the entity to save.
     * @return the persisted entity.
     */
    AseguradoraDTO save(AseguradoraDTO aseguradoraDTO);

    /**
     * Updates a aseguradora.
     *
     * @param aseguradoraDTO the entity to update.
     * @return the persisted entity.
     */
    AseguradoraDTO update(AseguradoraDTO aseguradoraDTO);

    /**
     * Partially updates a aseguradora.
     *
     * @param aseguradoraDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AseguradoraDTO> partialUpdate(AseguradoraDTO aseguradoraDTO);

    /**
     * Get all the aseguradoras.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<AseguradoraDTO> findAll(Pageable pageable);

    /**
     * Get the "id" aseguradora.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AseguradoraDTO> findOne(Long id);

    /**
     * Delete the "id" aseguradora.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
