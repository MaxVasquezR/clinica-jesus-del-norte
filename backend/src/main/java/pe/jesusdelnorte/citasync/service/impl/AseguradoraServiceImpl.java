package pe.jesusdelnorte.citasync.service.impl;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Aseguradora;
import pe.jesusdelnorte.citasync.repository.AseguradoraRepository;
import pe.jesusdelnorte.citasync.service.AseguradoraService;
import pe.jesusdelnorte.citasync.service.dto.AseguradoraDTO;
import pe.jesusdelnorte.citasync.service.mapper.AseguradoraMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.Aseguradora}.
 */
@Service
@Transactional
public class AseguradoraServiceImpl implements AseguradoraService {

    private static final Logger LOG = LoggerFactory.getLogger(AseguradoraServiceImpl.class);

    private final AseguradoraRepository aseguradoraRepository;

    private final AseguradoraMapper aseguradoraMapper;

    public AseguradoraServiceImpl(AseguradoraRepository aseguradoraRepository, AseguradoraMapper aseguradoraMapper) {
        this.aseguradoraRepository = aseguradoraRepository;
        this.aseguradoraMapper = aseguradoraMapper;
    }

    @Override
    public AseguradoraDTO save(AseguradoraDTO aseguradoraDTO) {
        LOG.debug("Request to save Aseguradora : {}", aseguradoraDTO);
        Aseguradora aseguradora = aseguradoraMapper.toEntity(aseguradoraDTO);
        aseguradora = aseguradoraRepository.save(aseguradora);
        return aseguradoraMapper.toDto(aseguradora);
    }

    @Override
    public AseguradoraDTO update(AseguradoraDTO aseguradoraDTO) {
        LOG.debug("Request to update Aseguradora : {}", aseguradoraDTO);
        Aseguradora aseguradora = aseguradoraMapper.toEntity(aseguradoraDTO);
        aseguradora = aseguradoraRepository.save(aseguradora);
        return aseguradoraMapper.toDto(aseguradora);
    }

    @Override
    public Optional<AseguradoraDTO> partialUpdate(AseguradoraDTO aseguradoraDTO) {
        LOG.debug("Request to partially update Aseguradora : {}", aseguradoraDTO);

        return aseguradoraRepository
            .findById(aseguradoraDTO.getId())
            .map(existingAseguradora -> {
                aseguradoraMapper.partialUpdate(existingAseguradora, aseguradoraDTO);

                return existingAseguradora;
            })
            .map(aseguradoraRepository::save)
            .map(aseguradoraMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AseguradoraDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Aseguradoras");
        return aseguradoraRepository.findAll(pageable).map(aseguradoraMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AseguradoraDTO> findOne(Long id) {
        LOG.debug("Request to get Aseguradora : {}", id);
        return aseguradoraRepository.findById(id).map(aseguradoraMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Aseguradora : {}", id);
        aseguradoraRepository.deleteById(id);
    }
}
