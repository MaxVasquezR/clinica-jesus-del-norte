package pe.jesusdelnorte.citasync.service;

import java.util.List;
import java.util.Optional;
import pe.jesusdelnorte.citasync.service.dto.PersonaDTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.Persona}.
 */
public interface PersonaService {
    /**
     * Save a persona.
     *
     * @param personaDTO the entity to save.
     * @return the persisted entity.
     */
    PersonaDTO save(PersonaDTO personaDTO);

    /**
     * Updates a persona.
     *
     * @param personaDTO the entity to update.
     * @return the persisted entity.
     */
    PersonaDTO update(PersonaDTO personaDTO);

    /**
     * Partially updates a persona.
     *
     * @param personaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<PersonaDTO> partialUpdate(PersonaDTO personaDTO);

    /**
     * Get all the personas.
     *
     * @return the list of entities.
     */
    List<PersonaDTO> findAll();

    /**
     * Get all the PersonaDTO where Usuario is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<PersonaDTO> findAllWhereUsuarioIsNull();
    /**
     * Get all the PersonaDTO where Paciente is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<PersonaDTO> findAllWherePacienteIsNull();
    /**
     * Get all the PersonaDTO where Medico is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<PersonaDTO> findAllWhereMedicoIsNull();

    /**
     * Get the "id" persona.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<PersonaDTO> findOne(Long id);

    /**
     * Delete the "id" persona.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
