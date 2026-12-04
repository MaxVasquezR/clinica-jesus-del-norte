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
import pe.jesusdelnorte.citasync.repository.PagoTransaccionRepository;
import pe.jesusdelnorte.citasync.service.PagoTransaccionService;
import pe.jesusdelnorte.citasync.service.dto.PagoTransaccionDTO;
import pe.jesusdelnorte.citasync.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link pe.jesusdelnorte.citasync.domain.PagoTransaccion}.
 */
@RestController
@RequestMapping("/api/admin/pago-transaccions")
public class PagoTransaccionResource {

    private static final Logger LOG = LoggerFactory.getLogger(PagoTransaccionResource.class);

    private static final String ENTITY_NAME = "pagoTransaccion";

    @Value("${jhipster.clientApp.name:citasync}")
    private String applicationName;

    private final PagoTransaccionService pagoTransaccionService;

    private final PagoTransaccionRepository pagoTransaccionRepository;

    public PagoTransaccionResource(PagoTransaccionService pagoTransaccionService, PagoTransaccionRepository pagoTransaccionRepository) {
        this.pagoTransaccionService = pagoTransaccionService;
        this.pagoTransaccionRepository = pagoTransaccionRepository;
    }

    /**
     * {@code POST  /pago-transaccions} : Create a new pagoTransaccion.
     *
     * @param pagoTransaccionDTO the pagoTransaccionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new pagoTransaccionDTO, or with status {@code 400 (Bad Request)} if the pagoTransaccion already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PagoTransaccionDTO> createPagoTransaccion(@Valid @RequestBody PagoTransaccionDTO pagoTransaccionDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save PagoTransaccion : {}", pagoTransaccionDTO);
        if (pagoTransaccionDTO.getId() != null) {
            throw new BadRequestAlertException("A new pagoTransaccion cannot already have an ID", ENTITY_NAME, "idexists");
        }
        pagoTransaccionDTO = pagoTransaccionService.save(pagoTransaccionDTO);
        return ResponseEntity.created(new URI("/api/pago-transaccions/" + pagoTransaccionDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, pagoTransaccionDTO.getId().toString()))
            .body(pagoTransaccionDTO);
    }

    /**
     * {@code PUT  /pago-transaccions/:id} : Updates an existing pagoTransaccion.
     *
     * @param id the id of the pagoTransaccionDTO to save.
     * @param pagoTransaccionDTO the pagoTransaccionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated pagoTransaccionDTO,
     * or with status {@code 400 (Bad Request)} if the pagoTransaccionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the pagoTransaccionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PagoTransaccionDTO> updatePagoTransaccion(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody PagoTransaccionDTO pagoTransaccionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update PagoTransaccion : {}, {}", id, pagoTransaccionDTO);
        if (pagoTransaccionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, pagoTransaccionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!pagoTransaccionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        pagoTransaccionDTO = pagoTransaccionService.update(pagoTransaccionDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, pagoTransaccionDTO.getId().toString()))
            .body(pagoTransaccionDTO);
    }

    /**
     * {@code PATCH  /pago-transaccions/:id} : Partial updates given fields of an existing pagoTransaccion, field will ignore if it is null
     *
     * @param id the id of the pagoTransaccionDTO to save.
     * @param pagoTransaccionDTO the pagoTransaccionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated pagoTransaccionDTO,
     * or with status {@code 400 (Bad Request)} if the pagoTransaccionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the pagoTransaccionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the pagoTransaccionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PagoTransaccionDTO> partialUpdatePagoTransaccion(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody PagoTransaccionDTO pagoTransaccionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update PagoTransaccion : {}, {}", id, pagoTransaccionDTO);
        if (pagoTransaccionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, pagoTransaccionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!pagoTransaccionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PagoTransaccionDTO> result = pagoTransaccionService.partialUpdate(pagoTransaccionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, pagoTransaccionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /pago-transaccions} : get all the Pago Transaccions.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Pago Transaccions in body.
     */
    @GetMapping("")
    public List<PagoTransaccionDTO> getAllPagoTransaccions(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all PagoTransaccions");
        if (eagerload) {
            return pagoTransaccionService.findAllWithEagerRelationships();
        } else {
            return pagoTransaccionService.findAll();
        }
    }

    /**
     * {@code GET  /pago-transaccions/:id} : get the "id" pagoTransaccion.
     *
     * @param id the id of the pagoTransaccionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the pagoTransaccionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PagoTransaccionDTO> getPagoTransaccion(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PagoTransaccion : {}", id);
        Optional<PagoTransaccionDTO> pagoTransaccionDTO = pagoTransaccionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(pagoTransaccionDTO);
    }

    /**
     * {@code DELETE  /pago-transaccions/:id} : delete the "id" pagoTransaccion.
     *
     * @param id the id of the pagoTransaccionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePagoTransaccion(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PagoTransaccion : {}", id);
        pagoTransaccionService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
