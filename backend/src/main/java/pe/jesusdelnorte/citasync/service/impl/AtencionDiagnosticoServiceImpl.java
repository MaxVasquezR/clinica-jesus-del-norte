package pe.jesusdelnorte.citasync.service.impl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.AtencionDiagnostico;
import pe.jesusdelnorte.citasync.repository.AtencionDiagnosticoRepository;
import pe.jesusdelnorte.citasync.service.AtencionDiagnosticoService;
import pe.jesusdelnorte.citasync.service.dto.AtencionDiagnosticoDTO;
import pe.jesusdelnorte.citasync.service.mapper.AtencionDiagnosticoMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.AtencionDiagnostico}.
 */
@Service
@Transactional
public class AtencionDiagnosticoServiceImpl implements AtencionDiagnosticoService {

    private static final Logger LOG = LoggerFactory.getLogger(AtencionDiagnosticoServiceImpl.class);

    private final AtencionDiagnosticoRepository atencionDiagnosticoRepository;

    private final AtencionDiagnosticoMapper atencionDiagnosticoMapper;

    public AtencionDiagnosticoServiceImpl(
        AtencionDiagnosticoRepository atencionDiagnosticoRepository,
        AtencionDiagnosticoMapper atencionDiagnosticoMapper
    ) {
        this.atencionDiagnosticoRepository = atencionDiagnosticoRepository;
        this.atencionDiagnosticoMapper = atencionDiagnosticoMapper;
    }

    @Override
    public AtencionDiagnosticoDTO save(AtencionDiagnosticoDTO atencionDiagnosticoDTO) {
        LOG.debug("Request to save AtencionDiagnostico : {}", atencionDiagnosticoDTO);
        AtencionDiagnostico atencionDiagnostico = atencionDiagnosticoMapper.toEntity(atencionDiagnosticoDTO);
        atencionDiagnostico = atencionDiagnosticoRepository.save(atencionDiagnostico);
        return atencionDiagnosticoMapper.toDto(atencionDiagnostico);
    }

    @Override
    public AtencionDiagnosticoDTO update(AtencionDiagnosticoDTO atencionDiagnosticoDTO) {
        LOG.debug("Request to update AtencionDiagnostico : {}", atencionDiagnosticoDTO);
        AtencionDiagnostico atencionDiagnostico = atencionDiagnosticoMapper.toEntity(atencionDiagnosticoDTO);
        atencionDiagnostico = atencionDiagnosticoRepository.save(atencionDiagnostico);
        return atencionDiagnosticoMapper.toDto(atencionDiagnostico);
    }

    @Override
    public Optional<AtencionDiagnosticoDTO> partialUpdate(AtencionDiagnosticoDTO atencionDiagnosticoDTO) {
        LOG.debug("Request to partially update AtencionDiagnostico : {}", atencionDiagnosticoDTO);

        return atencionDiagnosticoRepository
            .findById(atencionDiagnosticoDTO.getId())
            .map(existingAtencionDiagnostico -> {
                atencionDiagnosticoMapper.partialUpdate(existingAtencionDiagnostico, atencionDiagnosticoDTO);

                return existingAtencionDiagnostico;
            })
            .map(atencionDiagnosticoRepository::save)
            .map(atencionDiagnosticoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AtencionDiagnosticoDTO> findAll() {
        LOG.debug("Request to get all AtencionDiagnosticos");
        return atencionDiagnosticoRepository
            .findAll()
            .stream()
            .map(atencionDiagnosticoMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    public List<AtencionDiagnosticoDTO> findAllWithEagerRelationships() {
        return atencionDiagnosticoRepository
            .findAllWithEagerRelationships()
            .stream()
            .map(atencionDiagnosticoMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AtencionDiagnosticoDTO> findOne(Long id) {
        LOG.debug("Request to get AtencionDiagnostico : {}", id);
        return atencionDiagnosticoRepository.findOneWithEagerRelationships(id).map(atencionDiagnosticoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AtencionDiagnostico : {}", id);
        atencionDiagnosticoRepository.deleteById(id);
    }
}
