package pe.jesusdelnorte.citasync.service.impl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.HistorialCita;
import pe.jesusdelnorte.citasync.repository.HistorialCitaRepository;
import pe.jesusdelnorte.citasync.service.HistorialCitaService;
import pe.jesusdelnorte.citasync.service.dto.HistorialCitaDTO;
import pe.jesusdelnorte.citasync.service.mapper.HistorialCitaMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.HistorialCita}.
 */
@Service
@Transactional
public class HistorialCitaServiceImpl implements HistorialCitaService {

    private static final Logger LOG = LoggerFactory.getLogger(HistorialCitaServiceImpl.class);

    private final HistorialCitaRepository historialCitaRepository;

    private final HistorialCitaMapper historialCitaMapper;

    public HistorialCitaServiceImpl(HistorialCitaRepository historialCitaRepository, HistorialCitaMapper historialCitaMapper) {
        this.historialCitaRepository = historialCitaRepository;
        this.historialCitaMapper = historialCitaMapper;
    }

    @Override
    public HistorialCitaDTO save(HistorialCitaDTO historialCitaDTO) {
        LOG.debug("Request to save HistorialCita : {}", historialCitaDTO);
        HistorialCita historialCita = historialCitaMapper.toEntity(historialCitaDTO);
        historialCita = historialCitaRepository.save(historialCita);
        return historialCitaMapper.toDto(historialCita);
    }

    @Override
    public HistorialCitaDTO update(HistorialCitaDTO historialCitaDTO) {
        LOG.debug("Request to update HistorialCita : {}", historialCitaDTO);
        HistorialCita historialCita = historialCitaMapper.toEntity(historialCitaDTO);
        historialCita = historialCitaRepository.save(historialCita);
        return historialCitaMapper.toDto(historialCita);
    }

    @Override
    public Optional<HistorialCitaDTO> partialUpdate(HistorialCitaDTO historialCitaDTO) {
        LOG.debug("Request to partially update HistorialCita : {}", historialCitaDTO);

        return historialCitaRepository
            .findById(historialCitaDTO.getId())
            .map(existingHistorialCita -> {
                historialCitaMapper.partialUpdate(existingHistorialCita, historialCitaDTO);

                return existingHistorialCita;
            })
            .map(historialCitaRepository::save)
            .map(historialCitaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HistorialCitaDTO> findAll() {
        LOG.debug("Request to get all HistorialCitas");
        return historialCitaRepository.findAll().stream().map(historialCitaMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    public List<HistorialCitaDTO> findAllWithEagerRelationships() {
        return historialCitaRepository
            .findAllWithEagerRelationships()
            .stream()
            .map(historialCitaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<HistorialCitaDTO> findOne(Long id) {
        LOG.debug("Request to get HistorialCita : {}", id);
        return historialCitaRepository.findOneWithEagerRelationships(id).map(historialCitaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete HistorialCita : {}", id);
        historialCitaRepository.deleteById(id);
    }
}
