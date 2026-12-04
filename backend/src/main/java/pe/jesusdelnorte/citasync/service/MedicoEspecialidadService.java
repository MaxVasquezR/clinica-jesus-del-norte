package pe.jesusdelnorte.citasync.service;

import java.util.List;
import java.util.Optional;
import pe.jesusdelnorte.citasync.service.dto.MedicoEspecialidadDTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.MedicoEspecialidad}.
 */
public interface MedicoEspecialidadService {
    /**
     * Save a medicoEspecialidad.
     *
     * @param medicoEspecialidadDTO the entity to save.
     * @return the persisted entity.
     */
    MedicoEspecialidadDTO save(MedicoEspecialidadDTO medicoEspecialidadDTO);

    /**
     * Updates a medicoEspecialidad.
     *
     * @param medicoEspecialidadDTO the entity to update.
     * @return the persisted entity.
     */
    MedicoEspecialidadDTO update(MedicoEspecialidadDTO medicoEspecialidadDTO);

    /**
     * Partially updates a medicoEspecialidad.
     *
     * @param medicoEspecialidadDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MedicoEspecialidadDTO> partialUpdate(MedicoEspecialidadDTO medicoEspecialidadDTO);

    /**
     * Get all the medicoEspecialidads.
     *
     * @return the list of entities.
     */
    List<MedicoEspecialidadDTO> findAll();

    /**
     * Get all the medicoEspecialidads with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    List<MedicoEspecialidadDTO> findAllWithEagerRelationships();

    /**
     * Get the "id" medicoEspecialidad.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MedicoEspecialidadDTO> findOne(Long id);

    /**
     * Delete the "id" medicoEspecialidad.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
