package pe.jesusdelnorte.citasync.service.impl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.HorarioMedico;
import pe.jesusdelnorte.citasync.repository.HorarioMedicoRepository;
import pe.jesusdelnorte.citasync.service.HorarioMedicoService;
import pe.jesusdelnorte.citasync.service.dto.HorarioMedicoDTO;
import pe.jesusdelnorte.citasync.service.mapper.HorarioMedicoMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.HorarioMedico}.
 */
@Service
@Transactional
public class HorarioMedicoServiceImpl implements HorarioMedicoService {

    private static final Logger LOG = LoggerFactory.getLogger(HorarioMedicoServiceImpl.class);

    private final HorarioMedicoRepository horarioMedicoRepository;

    private final HorarioMedicoMapper horarioMedicoMapper;

    public HorarioMedicoServiceImpl(HorarioMedicoRepository horarioMedicoRepository, HorarioMedicoMapper horarioMedicoMapper) {
        this.horarioMedicoRepository = horarioMedicoRepository;
        this.horarioMedicoMapper = horarioMedicoMapper;
    }

    @Override
    public HorarioMedicoDTO save(HorarioMedicoDTO horarioMedicoDTO) {
        LOG.debug("Request to save HorarioMedico : {}", horarioMedicoDTO);
        HorarioMedico horarioMedico = horarioMedicoMapper.toEntity(horarioMedicoDTO);
        horarioMedico = horarioMedicoRepository.save(horarioMedico);
        return horarioMedicoMapper.toDto(horarioMedico);
    }

    @Override
    public HorarioMedicoDTO update(HorarioMedicoDTO horarioMedicoDTO) {
        LOG.debug("Request to update HorarioMedico : {}", horarioMedicoDTO);
        HorarioMedico horarioMedico = horarioMedicoMapper.toEntity(horarioMedicoDTO);
        horarioMedico = horarioMedicoRepository.save(horarioMedico);
        return horarioMedicoMapper.toDto(horarioMedico);
    }

    @Override
    public Optional<HorarioMedicoDTO> partialUpdate(HorarioMedicoDTO horarioMedicoDTO) {
        LOG.debug("Request to partially update HorarioMedico : {}", horarioMedicoDTO);

        return horarioMedicoRepository
            .findById(horarioMedicoDTO.getId())
            .map(existingHorarioMedico -> {
                horarioMedicoMapper.partialUpdate(existingHorarioMedico, horarioMedicoDTO);

                return existingHorarioMedico;
            })
            .map(horarioMedicoRepository::save)
            .map(horarioMedicoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HorarioMedicoDTO> findAll() {
        LOG.debug("Request to get all HorarioMedicos");
        return horarioMedicoRepository.findAll().stream().map(horarioMedicoMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    public List<HorarioMedicoDTO> findAllWithEagerRelationships() {
        return horarioMedicoRepository
            .findAllWithEagerRelationships()
            .stream()
            .map(horarioMedicoMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<HorarioMedicoDTO> findOne(Long id) {
        LOG.debug("Request to get HorarioMedico : {}", id);
        return horarioMedicoRepository.findOneWithEagerRelationships(id).map(horarioMedicoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete HorarioMedico : {}", id);
        horarioMedicoRepository.deleteById(id);
    }
}
