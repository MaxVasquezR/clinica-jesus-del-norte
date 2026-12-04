package pe.jesusdelnorte.citasync.service.impl;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Cie10;
import pe.jesusdelnorte.citasync.repository.Cie10Repository;
import pe.jesusdelnorte.citasync.service.Cie10Service;
import pe.jesusdelnorte.citasync.service.dto.Cie10DTO;
import pe.jesusdelnorte.citasync.service.mapper.Cie10Mapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.Cie10}.
 */
@Service
@Transactional
public class Cie10ServiceImpl implements Cie10Service {

    private static final Logger LOG = LoggerFactory.getLogger(Cie10ServiceImpl.class);

    private final Cie10Repository cie10Repository;

    private final Cie10Mapper cie10Mapper;

    public Cie10ServiceImpl(Cie10Repository cie10Repository, Cie10Mapper cie10Mapper) {
        this.cie10Repository = cie10Repository;
        this.cie10Mapper = cie10Mapper;
    }

    @Override
    public Cie10DTO save(Cie10DTO cie10DTO) {
        LOG.debug("Request to save Cie10 : {}", cie10DTO);
        Cie10 cie10 = cie10Mapper.toEntity(cie10DTO);
        cie10 = cie10Repository.save(cie10);
        return cie10Mapper.toDto(cie10);
    }

    @Override
    public Cie10DTO update(Cie10DTO cie10DTO) {
        LOG.debug("Request to update Cie10 : {}", cie10DTO);
        Cie10 cie10 = cie10Mapper.toEntity(cie10DTO);
        cie10 = cie10Repository.save(cie10);
        return cie10Mapper.toDto(cie10);
    }

    @Override
    public Optional<Cie10DTO> partialUpdate(Cie10DTO cie10DTO) {
        LOG.debug("Request to partially update Cie10 : {}", cie10DTO);

        return cie10Repository
            .findById(cie10DTO.getId())
            .map(existingCie10 -> {
                cie10Mapper.partialUpdate(existingCie10, cie10DTO);

                return existingCie10;
            })
            .map(cie10Repository::save)
            .map(cie10Mapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Cie10DTO> findOne(Long id) {
        LOG.debug("Request to get Cie10 : {}", id);
        return cie10Repository.findById(id).map(cie10Mapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Cie10 : {}", id);
        cie10Repository.deleteById(id);
    }
}
