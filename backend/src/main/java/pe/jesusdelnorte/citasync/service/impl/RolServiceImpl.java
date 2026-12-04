package pe.jesusdelnorte.citasync.service.impl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Rol;
import pe.jesusdelnorte.citasync.repository.RolRepository;
import pe.jesusdelnorte.citasync.service.RolService;
import pe.jesusdelnorte.citasync.service.dto.RolDTO;
import pe.jesusdelnorte.citasync.service.mapper.RolMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.Rol}.
 */
@Service
@Transactional
public class RolServiceImpl implements RolService {

    private static final Logger LOG = LoggerFactory.getLogger(RolServiceImpl.class);

    private final RolRepository rolRepository;

    private final RolMapper rolMapper;

    public RolServiceImpl(RolRepository rolRepository, RolMapper rolMapper) {
        this.rolRepository = rolRepository;
        this.rolMapper = rolMapper;
    }

    @Override
    public RolDTO save(RolDTO rolDTO) {
        LOG.debug("Request to save Rol : {}", rolDTO);
        Rol rol = rolMapper.toEntity(rolDTO);
        rol = rolRepository.save(rol);
        return rolMapper.toDto(rol);
    }

    @Override
    public RolDTO update(RolDTO rolDTO) {
        LOG.debug("Request to update Rol : {}", rolDTO);
        Rol rol = rolMapper.toEntity(rolDTO);
        rol = rolRepository.save(rol);
        return rolMapper.toDto(rol);
    }

    @Override
    public Optional<RolDTO> partialUpdate(RolDTO rolDTO) {
        LOG.debug("Request to partially update Rol : {}", rolDTO);

        return rolRepository
            .findById(rolDTO.getId())
            .map(existingRol -> {
                rolMapper.partialUpdate(existingRol, rolDTO);

                return existingRol;
            })
            .map(rolRepository::save)
            .map(rolMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RolDTO> findAll() {
        LOG.debug("Request to get all Rols");
        return rolRepository.findAll().stream().map(rolMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RolDTO> findOne(Long id) {
        LOG.debug("Request to get Rol : {}", id);
        return rolRepository.findById(id).map(rolMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Rol : {}", id);
        rolRepository.deleteById(id);
    }
}
