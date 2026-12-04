package pe.jesusdelnorte.citasync.service;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.jesusdelnorte.citasync.service.dto.MedicoDTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.Medico}.
 */
public interface MedicoService {
    /**
     * Save a medico.
     *
     * @param medicoDTO the entity to save.
     * @return the persisted entity.
     */
    MedicoDTO save(MedicoDTO medicoDTO);

    /**
     * Updates a medico.
     *
     * @param medicoDTO the entity to update.
     * @return the persisted entity.
     */
    MedicoDTO update(MedicoDTO medicoDTO);

    /**
     * Partially updates a medico.
     *
     * @param medicoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MedicoDTO> partialUpdate(MedicoDTO medicoDTO);

    /**
     * Get all the medicos with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<MedicoDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" medico.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MedicoDTO> findOne(Long id);

    /**
     * Delete the "id" medico.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
