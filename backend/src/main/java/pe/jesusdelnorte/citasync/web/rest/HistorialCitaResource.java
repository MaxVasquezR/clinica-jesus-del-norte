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
import pe.jesusdelnorte.citasync.repository.HistorialCitaRepository;
import pe.jesusdelnorte.citasync.service.HistorialCitaService;
import pe.jesusdelnorte.citasync.service.dto.HistorialCitaDTO;
import pe.jesusdelnorte.citasync.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link pe.jesusdelnorte.citasync.domain.HistorialCita}.
 */
@RestController
@RequestMapping("/api/admin/historial-citas")
public class HistorialCitaResource {

    private static final Logger LOG = LoggerFactory.getLogger(HistorialCitaResource.class);

    private static final String ENTITY_NAME = "historialCita";

    @Value("${jhipster.clientApp.name:citasync}")
    private String applicationName;

    private final HistorialCitaService historialCitaService;

    private final HistorialCitaRepository historialCitaRepository;

    public HistorialCitaResource(HistorialCitaService historialCitaService, HistorialCitaRepository historialCitaRepository) {
        this.historialCitaService = historialCitaService;
        this.historialCitaRepository = historialCitaRepository;
    }

    /**
     * {@code POST  /historial-citas} : Create a new historialCita.
     *
     * @param historialCitaDTO the historialCitaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new historialCitaDTO, or with status {@code 400 (Bad Request)} if the historialCita already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<HistorialCitaDTO> createHistorialCita(@Valid @RequestBody HistorialCitaDTO historialCitaDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save HistorialCita : {}", historialCitaDTO);
        if (historialCitaDTO.getId() != null) {
            throw new BadRequestAlertException("A new historialCita cannot already have an ID", ENTITY_NAME, "idexists");
        }
        historialCitaDTO = historialCitaService.save(historialCitaDTO);
        return ResponseEntity.created(new URI("/api/historial-citas/" + historialCitaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, historialCitaDTO.getId().toString()))
            .body(historialCitaDTO);
    }

    /**
     * {@code PUT  /historial-citas/:id} : Updates an existing historialCita.
     *
     * @param id the id of the historialCitaDTO to save.
     * @param historialCitaDTO the historialCitaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated historialCitaDTO,
     * or with status {@code 400 (Bad Request)} if the historialCitaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the historialCitaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<HistorialCitaDTO> updateHistorialCita(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody HistorialCitaDTO historialCitaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update HistorialCita : {}, {}", id, historialCitaDTO);
        if (historialCitaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, historialCitaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!historialCitaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        historialCitaDTO = historialCitaService.update(historialCitaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, historialCitaDTO.getId().toString()))
            .body(historialCitaDTO);
    }

    /**
     * {@code PATCH  /historial-citas/:id} : Partial updates given fields of an existing historialCita, field will ignore if it is null
     *
     * @param id the id of the historialCitaDTO to save.
     * @param historialCitaDTO the historialCitaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated historialCitaDTO,
     * or with status {@code 400 (Bad Request)} if the historialCitaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the historialCitaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the historialCitaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<HistorialCitaDTO> partialUpdateHistorialCita(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody HistorialCitaDTO historialCitaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update HistorialCita : {}, {}", id, historialCitaDTO);
        if (historialCitaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, historialCitaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!historialCitaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<HistorialCitaDTO> result = historialCitaService.partialUpdate(historialCitaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, historialCitaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /historial-citas} : get all the Historial Citas.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Historial Citas in body.
     */
    @GetMapping("")
    public List<HistorialCitaDTO> getAllHistorialCitas(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all HistorialCitas");
        if (eagerload) {
            return historialCitaService.findAllWithEagerRelationships();
        } else {
            return historialCitaService.findAll();
        }
    }

    /**
     * {@code GET  /historial-citas/:id} : get the "id" historialCita.
     *
     * @param id the id of the historialCitaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the historialCitaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<HistorialCitaDTO> getHistorialCita(@PathVariable("id") Long id) {
        LOG.debug("REST request to get HistorialCita : {}", id);
        Optional<HistorialCitaDTO> historialCitaDTO = historialCitaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(historialCitaDTO);
    }

    /**
     * {@code DELETE  /historial-citas/:id} : delete the "id" historialCita.
     *
     * @param id the id of the historialCitaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHistorialCita(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete HistorialCita : {}", id);
        historialCitaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
