package pe.jesusdelnorte.citasync.service;

import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.*; // for static metamodels
import pe.jesusdelnorte.citasync.domain.Medico;
import pe.jesusdelnorte.citasync.repository.MedicoRepository;
import pe.jesusdelnorte.citasync.service.criteria.MedicoCriteria;
import pe.jesusdelnorte.citasync.service.dto.MedicoDTO;
import pe.jesusdelnorte.citasync.service.mapper.MedicoMapper;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Medico} entities in the database.
 * The main input is a {@link MedicoCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MedicoDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MedicoQueryService extends QueryService<Medico> {

    private static final Logger LOG = LoggerFactory.getLogger(MedicoQueryService.class);

    private final MedicoRepository medicoRepository;

    private final MedicoMapper medicoMapper;

    public MedicoQueryService(MedicoRepository medicoRepository, MedicoMapper medicoMapper) {
        this.medicoRepository = medicoRepository;
        this.medicoMapper = medicoMapper;
    }

    /**
     * Return a {@link Page} of {@link MedicoDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MedicoDTO> findByCriteria(MedicoCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Medico> specification = createSpecification(criteria);
        return medicoRepository.findAll(specification, page).map(medicoMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MedicoCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Medico> specification = createSpecification(criteria);
        return medicoRepository.count(specification);
    }

    /**
     * Function to convert {@link MedicoCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Medico> createSpecification(MedicoCriteria criteria) {
        Specification<Medico> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(Medico_.persona, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), Medico_.id),
                    buildStringSpecification(criteria.getCodigoColegiatura(), Medico_.codigoColegiatura),
                    buildStringSpecification(criteria.getRne(), Medico_.rne),
                    buildSpecification(criteria.getActivo(), Medico_.activo),
                    buildRangeSpecification(criteria.getFechaCreacion(), Medico_.fechaCreacion),
                    buildStringSpecification(criteria.getUsuarioCreacion(), Medico_.usuarioCreacion),
                    buildRangeSpecification(criteria.getFechaActualizacion(), Medico_.fechaActualizacion),
                    buildStringSpecification(criteria.getUsuarioActualizacion(), Medico_.usuarioActualizacion),
                    buildSpecification(criteria.getPersonaId(), root -> root.join(Medico_.persona, JoinType.LEFT).get(Persona_.id)),
                    buildSpecification(criteria.getEspecialidadAsignadaId(), root ->
                        root.join(Medico_.especialidadAsignadas, JoinType.LEFT).get(MedicoEspecialidad_.id)
                    ),
                    buildSpecification(criteria.getHorarioId(), root -> root.join(Medico_.horarios, JoinType.LEFT).get(HorarioMedico_.id))
                )
            );
        }
        return specification;
    }
}
