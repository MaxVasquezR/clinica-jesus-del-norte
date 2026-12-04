package pe.jesusdelnorte.citasync.service.impl;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Especialidad;
import pe.jesusdelnorte.citasync.repository.EspecialidadRepository;
import pe.jesusdelnorte.citasync.service.EspecialidadService;
import pe.jesusdelnorte.citasync.service.dto.EspecialidadDTO;
import pe.jesusdelnorte.citasync.service.mapper.EspecialidadMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.Especialidad}.
 */
@Service
@Transactional
public class EspecialidadServiceImpl implements EspecialidadService {

    private static final Logger LOG = LoggerFactory.getLogger(EspecialidadServiceImpl.class);

    private final EspecialidadRepository especialidadRepository;

    private final EspecialidadMapper especialidadMapper;

    public EspecialidadServiceImpl(EspecialidadRepository especialidadRepository, EspecialidadMapper especialidadMapper) {
        this.especialidadRepository = especialidadRepository;
        this.especialidadMapper = especialidadMapper;
    }

    @Override
    public EspecialidadDTO save(EspecialidadDTO especialidadDTO) {
        LOG.debug("Request to save Especialidad : {}", especialidadDTO);
        Especialidad especialidad = especialidadMapper.toEntity(especialidadDTO);
        especialidad = especialidadRepository.save(especialidad);
        return especialidadMapper.toDto(especialidad);
    }

    @Override
    public EspecialidadDTO update(EspecialidadDTO especialidadDTO) {
        LOG.debug("Request to update Especialidad : {}", especialidadDTO);
        Especialidad especialidad = especialidadMapper.toEntity(especialidadDTO);
        especialidad = especialidadRepository.save(especialidad);
        return especialidadMapper.toDto(especialidad);
    }

    @Override
    public Optional<EspecialidadDTO> partialUpdate(EspecialidadDTO especialidadDTO) {
        LOG.debug("Request to partially update Especialidad : {}", especialidadDTO);

        return especialidadRepository
            .findById(especialidadDTO.getId())
            .map(existingEspecialidad -> {
                especialidadMapper.partialUpdate(existingEspecialidad, especialidadDTO);

                return existingEspecialidad;
            })
            .map(especialidadRepository::save)
            .map(especialidadMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EspecialidadDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Especialidads");
        return especialidadRepository.findAll(pageable).map(especialidadMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EspecialidadDTO> findOne(Long id) {
        LOG.debug("Request to get Especialidad : {}", id);
        return especialidadRepository.findById(id).map(especialidadMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Especialidad : {}", id);
        especialidadRepository.deleteById(id);
    }
}
