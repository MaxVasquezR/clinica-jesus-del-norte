package pe.jesusdelnorte.citasync.service.impl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.MedicoEspecialidad;
import pe.jesusdelnorte.citasync.repository.MedicoEspecialidadRepository;
import pe.jesusdelnorte.citasync.service.MedicoEspecialidadService;
import pe.jesusdelnorte.citasync.service.dto.MedicoEspecialidadDTO;
import pe.jesusdelnorte.citasync.service.mapper.MedicoEspecialidadMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.MedicoEspecialidad}.
 */
@Service
@Transactional
public class MedicoEspecialidadServiceImpl implements MedicoEspecialidadService {

    private static final Logger LOG = LoggerFactory.getLogger(MedicoEspecialidadServiceImpl.class);

    private final MedicoEspecialidadRepository medicoEspecialidadRepository;

    private final MedicoEspecialidadMapper medicoEspecialidadMapper;

    public MedicoEspecialidadServiceImpl(
        MedicoEspecialidadRepository medicoEspecialidadRepository,
        MedicoEspecialidadMapper medicoEspecialidadMapper
    ) {
        this.medicoEspecialidadRepository = medicoEspecialidadRepository;
        this.medicoEspecialidadMapper = medicoEspecialidadMapper;
    }

    @Override
    public MedicoEspecialidadDTO save(MedicoEspecialidadDTO medicoEspecialidadDTO) {
        LOG.debug("Request to save MedicoEspecialidad : {}", medicoEspecialidadDTO);
        MedicoEspecialidad medicoEspecialidad = medicoEspecialidadMapper.toEntity(medicoEspecialidadDTO);
        medicoEspecialidad = medicoEspecialidadRepository.save(medicoEspecialidad);
        return medicoEspecialidadMapper.toDto(medicoEspecialidad);
    }

    @Override
    public MedicoEspecialidadDTO update(MedicoEspecialidadDTO medicoEspecialidadDTO) {
        LOG.debug("Request to update MedicoEspecialidad : {}", medicoEspecialidadDTO);
        MedicoEspecialidad medicoEspecialidad = medicoEspecialidadMapper.toEntity(medicoEspecialidadDTO);
        medicoEspecialidad = medicoEspecialidadRepository.save(medicoEspecialidad);
        return medicoEspecialidadMapper.toDto(medicoEspecialidad);
    }

    @Override
    public Optional<MedicoEspecialidadDTO> partialUpdate(MedicoEspecialidadDTO medicoEspecialidadDTO) {
        LOG.debug("Request to partially update MedicoEspecialidad : {}", medicoEspecialidadDTO);

        return medicoEspecialidadRepository
            .findById(medicoEspecialidadDTO.getId())
            .map(existingMedicoEspecialidad -> {
                medicoEspecialidadMapper.partialUpdate(existingMedicoEspecialidad, medicoEspecialidadDTO);

                return existingMedicoEspecialidad;
            })
            .map(medicoEspecialidadRepository::save)
            .map(medicoEspecialidadMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedicoEspecialidadDTO> findAll() {
        LOG.debug("Request to get all MedicoEspecialidads");
        return medicoEspecialidadRepository
            .findAll()
            .stream()
            .map(medicoEspecialidadMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    public List<MedicoEspecialidadDTO> findAllWithEagerRelationships() {
        return medicoEspecialidadRepository
            .findAllWithEagerRelationships()
            .stream()
            .map(medicoEspecialidadMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MedicoEspecialidadDTO> findOne(Long id) {
        LOG.debug("Request to get MedicoEspecialidad : {}", id);
        return medicoEspecialidadRepository.findOneWithEagerRelationships(id).map(medicoEspecialidadMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MedicoEspecialidad : {}", id);
        medicoEspecialidadRepository.deleteById(id);
    }
}
