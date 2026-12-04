package pe.jesusdelnorte.citasync.service.impl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.AtencionMedica;
import pe.jesusdelnorte.citasync.repository.AtencionMedicaRepository;
import pe.jesusdelnorte.citasync.service.AtencionMedicaService;
import pe.jesusdelnorte.citasync.service.dto.AtencionMedicaDTO;
import pe.jesusdelnorte.citasync.service.mapper.AtencionMedicaMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.AtencionMedica}.
 */
@Service
@Transactional
public class AtencionMedicaServiceImpl implements AtencionMedicaService {

    private static final Logger LOG = LoggerFactory.getLogger(AtencionMedicaServiceImpl.class);

    private final AtencionMedicaRepository atencionMedicaRepository;

    private final AtencionMedicaMapper atencionMedicaMapper;

    public AtencionMedicaServiceImpl(AtencionMedicaRepository atencionMedicaRepository, AtencionMedicaMapper atencionMedicaMapper) {
        this.atencionMedicaRepository = atencionMedicaRepository;
        this.atencionMedicaMapper = atencionMedicaMapper;
    }

    @Override
    public AtencionMedicaDTO save(AtencionMedicaDTO atencionMedicaDTO) {
        LOG.debug("Request to save AtencionMedica : {}", atencionMedicaDTO);
        AtencionMedica atencionMedica = atencionMedicaMapper.toEntity(atencionMedicaDTO);
        atencionMedica = atencionMedicaRepository.save(atencionMedica);
        return atencionMedicaMapper.toDto(atencionMedica);
    }

    @Override
    public AtencionMedicaDTO update(AtencionMedicaDTO atencionMedicaDTO) {
        LOG.debug("Request to update AtencionMedica : {}", atencionMedicaDTO);
        AtencionMedica atencionMedica = atencionMedicaMapper.toEntity(atencionMedicaDTO);
        atencionMedica = atencionMedicaRepository.save(atencionMedica);
        return atencionMedicaMapper.toDto(atencionMedica);
    }

    @Override
    public Optional<AtencionMedicaDTO> partialUpdate(AtencionMedicaDTO atencionMedicaDTO) {
        LOG.debug("Request to partially update AtencionMedica : {}", atencionMedicaDTO);

        return atencionMedicaRepository
            .findById(atencionMedicaDTO.getId())
            .map(existingAtencionMedica -> {
                atencionMedicaMapper.partialUpdate(existingAtencionMedica, atencionMedicaDTO);

                return existingAtencionMedica;
            })
            .map(atencionMedicaRepository::save)
            .map(atencionMedicaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AtencionMedicaDTO> findAll() {
        LOG.debug("Request to get all AtencionMedicas");
        return atencionMedicaRepository
            .findAll()
            .stream()
            .map(atencionMedicaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    public List<AtencionMedicaDTO> findAllWithEagerRelationships() {
        return atencionMedicaRepository
            .findAllWithEagerRelationships()
            .stream()
            .map(atencionMedicaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AtencionMedicaDTO> findOne(Long id) {
        LOG.debug("Request to get AtencionMedica : {}", id);
        return atencionMedicaRepository.findOneWithEagerRelationships(id).map(atencionMedicaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AtencionMedica : {}", id);
        atencionMedicaRepository.deleteById(id);
    }
}
