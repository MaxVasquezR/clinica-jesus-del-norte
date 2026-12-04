package pe.jesusdelnorte.citasync.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pe.jesusdelnorte.citasync.repository.Cie10Repository;
import pe.jesusdelnorte.citasync.service.Cie10QueryService;
import pe.jesusdelnorte.citasync.service.Cie10Service;
import pe.jesusdelnorte.citasync.service.criteria.Cie10Criteria;
import pe.jesusdelnorte.citasync.service.dto.Cie10DTO;
import pe.jesusdelnorte.citasync.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link pe.jesusdelnorte.citasync.domain.Cie10}.
 */
@RestController
@RequestMapping("/api/admin/cie-10-s")
public class Cie10Resource {

    private static final Logger LOG = LoggerFactory.getLogger(Cie10Resource.class);

    private static final String ENTITY_NAME = "cie10";

    @Value("${jhipster.clientApp.name:citasync}")
    private String applicationName;

    private final Cie10Service cie10Service;

    private final Cie10Repository cie10Repository;

    private final Cie10QueryService cie10QueryService;

    public Cie10Resource(Cie10Service cie10Service, Cie10Repository cie10Repository, Cie10QueryService cie10QueryService) {
        this.cie10Service = cie10Service;
        this.cie10Repository = cie10Repository;
        this.cie10QueryService = cie10QueryService;
    }

    /**
     * {@code POST  /cie-10-s} : Create a new cie10.
     *
     * @param cie10DTO the cie10DTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new cie10DTO, or with status {@code 400 (Bad Request)} if the cie10 already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<Cie10DTO> createCie10(@Valid @RequestBody Cie10DTO cie10DTO) throws URISyntaxException {
        LOG.debug("REST request to save Cie10 : {}", cie10DTO);
        if (cie10DTO.getId() != null) {
            throw new BadRequestAlertException("A new cie10 cannot already have an ID", ENTITY_NAME, "idexists");
        }
        cie10DTO = cie10Service.save(cie10DTO);
        return ResponseEntity.created(new URI("/api/cie-10-s/" + cie10DTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, cie10DTO.getId().toString()))
            .body(cie10DTO);
    }

    /**
     * {@code PUT  /cie-10-s/:id} : Updates an existing cie10.
     *
     * @param id the id of the cie10DTO to save.
     * @param cie10DTO the cie10DTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated cie10DTO,
     * or with status {@code 400 (Bad Request)} if the cie10DTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the cie10DTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Cie10DTO> updateCie10(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody Cie10DTO cie10DTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Cie10 : {}, {}", id, cie10DTO);
        if (cie10DTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, cie10DTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!cie10Repository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        cie10DTO = cie10Service.update(cie10DTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, cie10DTO.getId().toString()))
            .body(cie10DTO);
    }

    /**
     * {@code PATCH  /cie-10-s/:id} : Partial updates given fields of an existing cie10, field will ignore if it is null
     *
     * @param id the id of the cie10DTO to save.
     * @param cie10DTO the cie10DTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated cie10DTO,
     * or with status {@code 400 (Bad Request)} if the cie10DTO is not valid,
     * or with status {@code 404 (Not Found)} if the cie10DTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the cie10DTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<Cie10DTO> partialUpdateCie10(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody Cie10DTO cie10DTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update Cie10 : {}, {}", id, cie10DTO);
        if (cie10DTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, cie10DTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!cie10Repository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Cie10DTO> result = cie10Service.partialUpdate(cie10DTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, cie10DTO.getId().toString())
        );
    }

    /**
     * {@code GET  /cie-10-s} : get all the Cie 10s.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Cie 10s in body.
     */
    @GetMapping("")
    public ResponseEntity<List<Cie10DTO>> getAllCie10s(
        Cie10Criteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get Cie10s by criteria: {}", criteria);

        Page<Cie10DTO> page = cie10QueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /cie-10-s/count} : count all the cie10s.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countCie10s(Cie10Criteria criteria) {
        LOG.debug("REST request to count Cie10s by criteria: {}", criteria);
        return ResponseEntity.ok().body(cie10QueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /cie-10-s/:id} : get the "id" cie10.
     *
     * @param id the id of the cie10DTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the cie10DTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Cie10DTO> getCie10(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Cie10 : {}", id);
        Optional<Cie10DTO> cie10DTO = cie10Service.findOne(id);
        return ResponseUtil.wrapOrNotFound(cie10DTO);
    }

    /**
     * {@code DELETE  /cie-10-s/:id} : delete the "id" cie10.
     *
     * @param id the id of the cie10DTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCie10(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Cie10 : {}", id);
        cie10Service.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
