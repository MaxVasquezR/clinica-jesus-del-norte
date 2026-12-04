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
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.repository.CitaMedicaRepository;
import pe.jesusdelnorte.citasync.service.criteria.CitaMedicaCriteria;
import pe.jesusdelnorte.citasync.service.dto.CitaMedicaDTO;
import pe.jesusdelnorte.citasync.service.mapper.CitaMedicaMapper;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link CitaMedica} entities in the database.
 * The main input is a {@link CitaMedicaCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link CitaMedicaDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class CitaMedicaQueryService extends QueryService<CitaMedica> {

    private static final Logger LOG = LoggerFactory.getLogger(CitaMedicaQueryService.class);

    private final CitaMedicaRepository citaMedicaRepository;

    private final CitaMedicaMapper citaMedicaMapper;

    public CitaMedicaQueryService(CitaMedicaRepository citaMedicaRepository, CitaMedicaMapper citaMedicaMapper) {
        this.citaMedicaRepository = citaMedicaRepository;
        this.citaMedicaMapper = citaMedicaMapper;
    }

    /**
     * Return a {@link Page} of {@link CitaMedicaDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<CitaMedicaDTO> findByCriteria(CitaMedicaCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<CitaMedica> specification = createSpecification(criteria);
        return citaMedicaRepository.findAll(specification, page).map(citaMedicaMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(CitaMedicaCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<CitaMedica> specification = createSpecification(criteria);
        return citaMedicaRepository.count(specification);
    }

    /**
     * Function to convert {@link CitaMedicaCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<CitaMedica> createSpecification(CitaMedicaCriteria criteria) {
        Specification<CitaMedica> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(CitaMedica_.paciente, JoinType.LEFT);
                root.fetch(CitaMedica_.medico, JoinType.LEFT);
                root.fetch(CitaMedica_.especialidad, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), CitaMedica_.id),
                    buildStringSpecification(criteria.getCodigoCita(), CitaMedica_.codigoCita),
                    buildRangeSpecification(criteria.getFechaHoraCita(), CitaMedica_.fechaHoraCita),
                    buildStringSpecification(criteria.getMotivoConsulta(), CitaMedica_.motivoConsulta),
                    buildRangeSpecification(criteria.getPrecioConsulta(), CitaMedica_.precioConsulta),
                    buildSpecification(criteria.getEstado(), CitaMedica_.estado),
                    buildRangeSpecification(criteria.getFechaHoraLlegada(), CitaMedica_.fechaHoraLlegada),
                    buildStringSpecification(criteria.getObservacionCancelacion(), CitaMedica_.observacionCancelacion),
                    buildRangeSpecification(criteria.getFechaCreacion(), CitaMedica_.fechaCreacion),
                    buildStringSpecification(criteria.getUsuarioCreacion(), CitaMedica_.usuarioCreacion),
                    buildRangeSpecification(criteria.getFechaActualizacion(), CitaMedica_.fechaActualizacion),
                    buildStringSpecification(criteria.getUsuarioActualizacion(), CitaMedica_.usuarioActualizacion),
                    buildSpecification(criteria.getHistorialCitaId(), root ->
                        root.join(CitaMedica_.historialCitas, JoinType.LEFT).get(HistorialCita_.id)
                    ),
                    buildSpecification(criteria.getPagoId(), root -> root.join(CitaMedica_.pagos, JoinType.LEFT).get(PagoTransaccion_.id)),
                    buildSpecification(criteria.getPacienteId(), root -> root.join(CitaMedica_.paciente, JoinType.LEFT).get(Paciente_.id)),
                    buildSpecification(criteria.getMedicoId(), root -> root.join(CitaMedica_.medico, JoinType.LEFT).get(Medico_.id)),
                    buildSpecification(criteria.getEspecialidadId(), root ->
                        root.join(CitaMedica_.especialidad, JoinType.LEFT).get(Especialidad_.id)
                    ),
                    buildSpecification(criteria.getTriajeId(), root -> root.join(CitaMedica_.triaje, JoinType.LEFT).get(Triaje_.id)),
                    buildSpecification(criteria.getAtencionId(), root ->
                        root.join(CitaMedica_.atencion, JoinType.LEFT).get(AtencionMedica_.id)
                    )
                )
            );
        }
        return specification;
    }
}
