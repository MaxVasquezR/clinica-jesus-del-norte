package pe.jesusdelnorte.citasync.service.impl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Triaje;
import pe.jesusdelnorte.citasync.repository.TriajeRepository;
import pe.jesusdelnorte.citasync.service.TriajeService;
import pe.jesusdelnorte.citasync.service.dto.TriajeDTO;
import pe.jesusdelnorte.citasync.service.mapper.TriajeMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.Triaje}.
 */
@Service
@Transactional
public class TriajeServiceImpl implements TriajeService {

    private static final Logger LOG = LoggerFactory.getLogger(TriajeServiceImpl.class);

    private final TriajeRepository triajeRepository;

    private final TriajeMapper triajeMapper;

    public TriajeServiceImpl(TriajeRepository triajeRepository, TriajeMapper triajeMapper) {
        this.triajeRepository = triajeRepository;
        this.triajeMapper = triajeMapper;
    }

    @Override
    public TriajeDTO save(TriajeDTO triajeDTO) {
        LOG.debug("Request to save Triaje : {}", triajeDTO);
        Triaje triaje = triajeMapper.toEntity(triajeDTO);
        triaje = triajeRepository.save(triaje);
        return triajeMapper.toDto(triaje);
    }

    @Override
    public TriajeDTO update(TriajeDTO triajeDTO) {
        LOG.debug("Request to update Triaje : {}", triajeDTO);
        Triaje triaje = triajeMapper.toEntity(triajeDTO);
        triaje = triajeRepository.save(triaje);
        return triajeMapper.toDto(triaje);
    }

    @Override
    public Optional<TriajeDTO> partialUpdate(TriajeDTO triajeDTO) {
        LOG.debug("Request to partially update Triaje : {}", triajeDTO);

        return triajeRepository
            .findById(triajeDTO.getId())
            .map(existingTriaje -> {
                triajeMapper.partialUpdate(existingTriaje, triajeDTO);

                return existingTriaje;
            })
            .map(triajeRepository::save)
            .map(triajeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TriajeDTO> findAll() {
        LOG.debug("Request to get all Triajes");
        return triajeRepository.findAll().stream().map(triajeMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    public List<TriajeDTO> findAllWithEagerRelationships() {
        return triajeRepository
            .findAllWithEagerRelationships()
            .stream()
            .map(triajeMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TriajeDTO> findOne(Long id) {
        LOG.debug("Request to get Triaje : {}", id);
        return triajeRepository.findOneWithEagerRelationships(id).map(triajeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Triaje : {}", id);
        triajeRepository.deleteById(id);
    }
}
