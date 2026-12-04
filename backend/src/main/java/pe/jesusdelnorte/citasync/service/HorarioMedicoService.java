package pe.jesusdelnorte.citasync.service;

import java.util.List;
import java.util.Optional;
import pe.jesusdelnorte.citasync.service.dto.HorarioMedicoDTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.HorarioMedico}.
 */
public interface HorarioMedicoService {
    /**
     * Save a horarioMedico.
     *
     * @param horarioMedicoDTO the entity to save.
     * @return the persisted entity.
     */
    HorarioMedicoDTO save(HorarioMedicoDTO horarioMedicoDTO);

    /**
     * Updates a horarioMedico.
     *
     * @param horarioMedicoDTO the entity to update.
     * @return the persisted entity.
     */
    HorarioMedicoDTO update(HorarioMedicoDTO horarioMedicoDTO);

    /**
     * Partially updates a horarioMedico.
     *
     * @param horarioMedicoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<HorarioMedicoDTO> partialUpdate(HorarioMedicoDTO horarioMedicoDTO);

    /**
     * Get all the horarioMedicos.
     *
     * @return the list of entities.
     */
    List<HorarioMedicoDTO> findAll();

    /**
     * Get all the horarioMedicos with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    List<HorarioMedicoDTO> findAllWithEagerRelationships();

    /**
     * Get the "id" horarioMedico.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<HorarioMedicoDTO> findOne(Long id);

    /**
     * Delete the "id" horarioMedico.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
