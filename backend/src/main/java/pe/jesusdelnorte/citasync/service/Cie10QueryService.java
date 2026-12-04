package pe.jesusdelnorte.citasync.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.*; // for static metamodels
import pe.jesusdelnorte.citasync.domain.Cie10;
import pe.jesusdelnorte.citasync.repository.Cie10Repository;
import pe.jesusdelnorte.citasync.service.criteria.Cie10Criteria;
import pe.jesusdelnorte.citasync.service.dto.Cie10DTO;
import pe.jesusdelnorte.citasync.service.mapper.Cie10Mapper;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Cie10} entities in the database.
 * The main input is a {@link Cie10Criteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link Cie10DTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class Cie10QueryService extends QueryService<Cie10> {

    private static final Logger LOG = LoggerFactory.getLogger(Cie10QueryService.class);

    private final Cie10Repository cie10Repository;

    private final Cie10Mapper cie10Mapper;

    public Cie10QueryService(Cie10Repository cie10Repository, Cie10Mapper cie10Mapper) {
        this.cie10Repository = cie10Repository;
        this.cie10Mapper = cie10Mapper;
    }

    /**
     * Return a {@link Page} of {@link Cie10DTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<Cie10DTO> findByCriteria(Cie10Criteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Cie10> specification = createSpecification(criteria);
        return cie10Repository.findAll(specification, page).map(cie10Mapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(Cie10Criteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Cie10> specification = createSpecification(criteria);
        return cie10Repository.count(specification);
    }

    /**
     * Function to convert {@link Cie10Criteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Cie10> createSpecification(Cie10Criteria criteria) {
        Specification<Cie10> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), Cie10_.id),
                    buildStringSpecification(criteria.getCodigo(), Cie10_.codigo),
                    buildStringSpecification(criteria.getDescripcion(), Cie10_.descripcion),
                    buildSpecification(criteria.getActivo(), Cie10_.activo),
                    buildRangeSpecification(criteria.getFechaCreacion(), Cie10_.fechaCreacion),
                    buildStringSpecification(criteria.getUsuarioCreacion(), Cie10_.usuarioCreacion),
                    buildRangeSpecification(criteria.getFechaActualizacion(), Cie10_.fechaActualizacion),
                    buildStringSpecification(criteria.getUsuarioActualizacion(), Cie10_.usuarioActualizacion)
                )
            );
        }
        return specification;
    }
}
