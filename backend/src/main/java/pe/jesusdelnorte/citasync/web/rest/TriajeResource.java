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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.jesusdelnorte.citasync.repository.TriajeRepository;
import pe.jesusdelnorte.citasync.service.TriajeService;
import pe.jesusdelnorte.citasync.service.dto.TriajeDTO;
import pe.jesusdelnorte.citasync.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link pe.jesusdelnorte.citasync.domain.Triaje}.
 */
@RestController
@RequestMapping("/api/admin/triajes")
public class TriajeResource {

    private static final Logger LOG = LoggerFactory.getLogger(TriajeResource.class);

    private static final String ENTITY_NAME = "triaje";

    @Value("${jhipster.clientApp.name:citasync}")
    private String applicationName;

    private final TriajeService triajeService;

    private final TriajeRepository triajeRepository;

    public TriajeResource(TriajeService triajeService, TriajeRepository triajeRepository) {
        this.triajeService = triajeService;
        this.triajeRepository = triajeRepository;
    }

    /**
     * {@code POST  /triajes} : Create a new triaje.
     *
     * @param triajeDTO the triajeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new triajeDTO, or with status {@code 400 (Bad Request)} if the triaje already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TriajeDTO> createTriaje(@Valid @RequestBody TriajeDTO triajeDTO) throws URISyntaxException {
        LOG.debug("REST request to save Triaje : {}", triajeDTO);
        if (triajeDTO.getId() != null) {
            throw new BadRequestAlertException("A new triaje cannot already have an ID", ENTITY_NAME, "idexists");
        }
        triajeDTO = triajeService.save(triajeDTO);
        return ResponseEntity.created(new URI("/api/triajes/" + triajeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, triajeDTO.getId().toString()))
            .body(triajeDTO);
    }

    /**
     * {@code PUT  /triajes/:id} : Updates an existing triaje.
     *
     * @param id the id of the triajeDTO to save.
     * @param triajeDTO the triajeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated triajeDTO,
     * or with status {@code 400 (Bad Request)} if the triajeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the triajeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TriajeDTO> updateTriaje(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TriajeDTO triajeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Triaje : {}, {}", id, triajeDTO);
        if (triajeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, triajeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!triajeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        triajeDTO = triajeService.update(triajeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, triajeDTO.getId().toString()))
            .body(triajeDTO);
    }

    /**
     * {@code PATCH  /triajes/:id} : Partial updates given fields of an existing triaje, field will ignore if it is null
     *
     * @param id the id of the triajeDTO to save.
     * @param triajeDTO the triajeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated triajeDTO,
     * or with status {@code 400 (Bad Request)} if the triajeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the triajeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the triajeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TriajeDTO> partialUpdateTriaje(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TriajeDTO triajeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update Triaje : {}, {}", id, triajeDTO);
        if (triajeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, triajeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!triajeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TriajeDTO> result = triajeService.partialUpdate(triajeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, triajeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /triajes} : get all the Triajes.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Triajes in body.
     */
    @GetMapping("")
    public List<TriajeDTO> getAllTriajes(@RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload) {
        LOG.debug("REST request to get all Triajes");
        if (eagerload) {
            return triajeService.findAllWithEagerRelationships();
        } else {
            return triajeService.findAll();
        }
    }

    /**
     * {@code GET  /triajes/:id} : get the "id" triaje.
     *
     * @param id the id of the triajeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the triajeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TriajeDTO> getTriaje(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Triaje : {}", id);
        Optional<TriajeDTO> triajeDTO = triajeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(triajeDTO);
    }

    /**
     * {@code DELETE  /triajes/:id} : delete the "id" triaje.
     *
     * @param id the id of the triajeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTriaje(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Triaje : {}", id);
        triajeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
