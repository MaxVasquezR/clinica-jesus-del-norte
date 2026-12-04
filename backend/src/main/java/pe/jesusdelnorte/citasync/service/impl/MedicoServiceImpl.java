package pe.jesusdelnorte.citasync.service.impl;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Medico;
import pe.jesusdelnorte.citasync.repository.MedicoRepository;
import pe.jesusdelnorte.citasync.service.MedicoService;
import pe.jesusdelnorte.citasync.service.dto.MedicoDTO;
import pe.jesusdelnorte.citasync.service.mapper.MedicoMapper;

/**
 * Service Implementation for managing {@link pe.jesusdelnorte.citasync.domain.Medico}.
 */
@Service
@Transactional
public class MedicoServiceImpl implements MedicoService {

    private static final Logger LOG = LoggerFactory.getLogger(MedicoServiceImpl.class);

    private final MedicoRepository medicoRepository;

    private final MedicoMapper medicoMapper;

    public MedicoServiceImpl(MedicoRepository medicoRepository, MedicoMapper medicoMapper) {
        this.medicoRepository = medicoRepository;
        this.medicoMapper = medicoMapper;
    }

    @Override
    public MedicoDTO save(MedicoDTO medicoDTO) {
        LOG.debug("Request to save Medico : {}", medicoDTO);
        Medico medico = medicoMapper.toEntity(medicoDTO);
        medico = medicoRepository.save(medico);
        return medicoMapper.toDto(medico);
    }

    @Override
    public MedicoDTO update(MedicoDTO medicoDTO) {
        LOG.debug("Request to update Medico : {}", medicoDTO);
        Medico medico = medicoMapper.toEntity(medicoDTO);
        medico = medicoRepository.save(medico);
        return medicoMapper.toDto(medico);
    }

    @Override
    public Optional<MedicoDTO> partialUpdate(MedicoDTO medicoDTO) {
        LOG.debug("Request to partially update Medico : {}", medicoDTO);

        return medicoRepository
            .findById(medicoDTO.getId())
            .map(existingMedico -> {
                medicoMapper.partialUpdate(existingMedico, medicoDTO);

                return existingMedico;
            })
            .map(medicoRepository::save)
            .map(medicoMapper::toDto);
    }

    public Page<MedicoDTO> findAllWithEagerRelationships(Pageable pageable) {
        return medicoRepository.findAllWithEagerRelationships(pageable).map(medicoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MedicoDTO> findOne(Long id) {
        LOG.debug("Request to get Medico : {}", id);
        return medicoRepository.findOneWithEagerRelationships(id).map(medicoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Medico : {}", id);
        medicoRepository.deleteById(id);
    }
}
