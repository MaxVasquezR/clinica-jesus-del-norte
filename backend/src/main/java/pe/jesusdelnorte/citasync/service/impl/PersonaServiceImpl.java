package pe.jesusdelnorte.citasync.service.impl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Persona;
import pe.jesusdelnorte.citasync.repository.PersonaRepository;
import pe.jesusdelnorte.citasync.service.PersonaService;
import pe.jesusdelnorte.citasync.service.dto.PersonaDTO;
import pe.jesusdelnorte.citasync.service.mapper.PersonaMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.Persona}.
 */
@Service
@Transactional
public class PersonaServiceImpl implements PersonaService {

    private static final Logger LOG = LoggerFactory.getLogger(PersonaServiceImpl.class);

    private final PersonaRepository personaRepository;

    private final PersonaMapper personaMapper;

    public PersonaServiceImpl(PersonaRepository personaRepository, PersonaMapper personaMapper) {
        this.personaRepository = personaRepository;
        this.personaMapper = personaMapper;
    }

    @Override
    public PersonaDTO save(PersonaDTO personaDTO) {
        LOG.debug("Request to save Persona : {}", personaDTO);
        Persona persona = personaMapper.toEntity(personaDTO);
        persona = personaRepository.save(persona);
        return personaMapper.toDto(persona);
    }

    @Override
    public PersonaDTO update(PersonaDTO personaDTO) {
        LOG.debug("Request to update Persona : {}", personaDTO);
        Persona persona = personaMapper.toEntity(personaDTO);
        persona = personaRepository.save(persona);
        return personaMapper.toDto(persona);
    }

    @Override
    public Optional<PersonaDTO> partialUpdate(PersonaDTO personaDTO) {
        LOG.debug("Request to partially update Persona : {}", personaDTO);

        return personaRepository
            .findById(personaDTO.getId())
            .map(existingPersona -> {
                personaMapper.partialUpdate(existingPersona, personaDTO);

                return existingPersona;
            })
            .map(personaRepository::save)
            .map(personaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PersonaDTO> findAll() {
        LOG.debug("Request to get all Personas");
        return personaRepository.findAll().stream().map(personaMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the personas where Usuario is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<PersonaDTO> findAllWhereUsuarioIsNull() {
        LOG.debug("Request to get all personas where Usuario is null");
        return StreamSupport.stream(personaRepository.findAll().spliterator(), false)
            .filter(persona -> persona.getUsuario() == null)
            .map(personaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the personas where Paciente is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<PersonaDTO> findAllWherePacienteIsNull() {
        LOG.debug("Request to get all personas where Paciente is null");
        return StreamSupport.stream(personaRepository.findAll().spliterator(), false)
            .filter(persona -> persona.getPaciente() == null)
            .map(personaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the personas where Medico is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<PersonaDTO> findAllWhereMedicoIsNull() {
        LOG.debug("Request to get all personas where Medico is null");
        return StreamSupport.stream(personaRepository.findAll().spliterator(), false)
            .filter(persona -> persona.getMedico() == null)
            .map(personaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PersonaDTO> findOne(Long id) {
        LOG.debug("Request to get Persona : {}", id);
        return personaRepository.findById(id).map(personaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Persona : {}", id);
        personaRepository.deleteById(id);
    }
}
