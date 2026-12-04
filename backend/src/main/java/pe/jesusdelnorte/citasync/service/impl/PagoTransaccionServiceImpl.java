package pe.jesusdelnorte.citasync.service.impl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.PagoTransaccion;
import pe.jesusdelnorte.citasync.repository.PagoTransaccionRepository;
import pe.jesusdelnorte.citasync.service.PagoTransaccionService;
import pe.jesusdelnorte.citasync.service.dto.PagoTransaccionDTO;
import pe.jesusdelnorte.citasync.service.mapper.PagoTransaccionMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.PagoTransaccion}.
 */
@Service
@Transactional
public class PagoTransaccionServiceImpl implements PagoTransaccionService {

    private static final Logger LOG = LoggerFactory.getLogger(PagoTransaccionServiceImpl.class);

    private final PagoTransaccionRepository pagoTransaccionRepository;

    private final PagoTransaccionMapper pagoTransaccionMapper;

    public PagoTransaccionServiceImpl(PagoTransaccionRepository pagoTransaccionRepository, PagoTransaccionMapper pagoTransaccionMapper) {
        this.pagoTransaccionRepository = pagoTransaccionRepository;
        this.pagoTransaccionMapper = pagoTransaccionMapper;
    }

    @Override
    public PagoTransaccionDTO save(PagoTransaccionDTO pagoTransaccionDTO) {
        LOG.debug("Request to save PagoTransaccion : {}", pagoTransaccionDTO);
        PagoTransaccion pagoTransaccion = pagoTransaccionMapper.toEntity(pagoTransaccionDTO);
        pagoTransaccion = pagoTransaccionRepository.save(pagoTransaccion);
        return pagoTransaccionMapper.toDto(pagoTransaccion);
    }

    @Override
    public PagoTransaccionDTO update(PagoTransaccionDTO pagoTransaccionDTO) {
        LOG.debug("Request to update PagoTransaccion : {}", pagoTransaccionDTO);
        PagoTransaccion pagoTransaccion = pagoTransaccionMapper.toEntity(pagoTransaccionDTO);
        pagoTransaccion = pagoTransaccionRepository.save(pagoTransaccion);
        return pagoTransaccionMapper.toDto(pagoTransaccion);
    }

    @Override
    public Optional<PagoTransaccionDTO> partialUpdate(PagoTransaccionDTO pagoTransaccionDTO) {
        LOG.debug("Request to partially update PagoTransaccion : {}", pagoTransaccionDTO);

        return pagoTransaccionRepository
            .findById(pagoTransaccionDTO.getId())
            .map(existingPagoTransaccion -> {
                pagoTransaccionMapper.partialUpdate(existingPagoTransaccion, pagoTransaccionDTO);

                return existingPagoTransaccion;
            })
            .map(pagoTransaccionRepository::save)
            .map(pagoTransaccionMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PagoTransaccionDTO> findAll() {
        LOG.debug("Request to get all PagoTransaccions");
        return pagoTransaccionRepository
            .findAll()
            .stream()
            .map(pagoTransaccionMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    public List<PagoTransaccionDTO> findAllWithEagerRelationships() {
        return pagoTransaccionRepository
            .findAllWithEagerRelationships()
            .stream()
            .map(pagoTransaccionMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PagoTransaccionDTO> findOne(Long id) {
        LOG.debug("Request to get PagoTransaccion : {}", id);
        return pagoTransaccionRepository.findOneWithEagerRelationships(id).map(pagoTransaccionMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete PagoTransaccion : {}", id);
        pagoTransaccionRepository.deleteById(id);
    }
}
