package pe.jesusdelnorte.citasync.service.impl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.RecetaDetalle;
import pe.jesusdelnorte.citasync.repository.RecetaDetalleRepository;
import pe.jesusdelnorte.citasync.service.RecetaDetalleService;
import pe.jesusdelnorte.citasync.service.dto.RecetaDetalleDTO;
import pe.jesusdelnorte.citasync.service.mapper.RecetaDetalleMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.RecetaDetalle}.
 */
@Service
@Transactional
public class RecetaDetalleServiceImpl implements RecetaDetalleService {

    private static final Logger LOG = LoggerFactory.getLogger(RecetaDetalleServiceImpl.class);

    private final RecetaDetalleRepository recetaDetalleRepository;

    private final RecetaDetalleMapper recetaDetalleMapper;

    public RecetaDetalleServiceImpl(RecetaDetalleRepository recetaDetalleRepository, RecetaDetalleMapper recetaDetalleMapper) {
        this.recetaDetalleRepository = recetaDetalleRepository;
        this.recetaDetalleMapper = recetaDetalleMapper;
    }

    @Override
    public RecetaDetalleDTO save(RecetaDetalleDTO recetaDetalleDTO) {
        LOG.debug("Request to save RecetaDetalle : {}", recetaDetalleDTO);
        RecetaDetalle recetaDetalle = recetaDetalleMapper.toEntity(recetaDetalleDTO);
        recetaDetalle = recetaDetalleRepository.save(recetaDetalle);
        return recetaDetalleMapper.toDto(recetaDetalle);
    }

    @Override
    public RecetaDetalleDTO update(RecetaDetalleDTO recetaDetalleDTO) {
        LOG.debug("Request to update RecetaDetalle : {}", recetaDetalleDTO);
        RecetaDetalle recetaDetalle = recetaDetalleMapper.toEntity(recetaDetalleDTO);
        recetaDetalle = recetaDetalleRepository.save(recetaDetalle);
        return recetaDetalleMapper.toDto(recetaDetalle);
    }

    @Override
    public Optional<RecetaDetalleDTO> partialUpdate(RecetaDetalleDTO recetaDetalleDTO) {
        LOG.debug("Request to partially update RecetaDetalle : {}", recetaDetalleDTO);

        return recetaDetalleRepository
            .findById(recetaDetalleDTO.getId())
            .map(existingRecetaDetalle -> {
                recetaDetalleMapper.partialUpdate(existingRecetaDetalle, recetaDetalleDTO);

                return existingRecetaDetalle;
            })
            .map(recetaDetalleRepository::save)
            .map(recetaDetalleMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RecetaDetalleDTO> findAll() {
        LOG.debug("Request to get all RecetaDetalles");
        return recetaDetalleRepository.findAll().stream().map(recetaDetalleMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RecetaDetalleDTO> findOne(Long id) {
        LOG.debug("Request to get RecetaDetalle : {}", id);
        return recetaDetalleRepository.findById(id).map(recetaDetalleMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete RecetaDetalle : {}", id);
        recetaDetalleRepository.deleteById(id);
    }
}
