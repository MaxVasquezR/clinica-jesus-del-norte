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
import pe.jesusdelnorte.citasync.repository.RecetaDetalleRepository;
import pe.jesusdelnorte.citasync.service.RecetaDetalleService;
import pe.jesusdelnorte.citasync.service.dto.RecetaDetalleDTO;
import pe.jesusdelnorte.citasync.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link pe.jesusdelnorte.citasync.domain.RecetaDetalle}.
 */
@RestController
@RequestMapping("/api/admin/receta-detalles")
public class RecetaDetalleResource {

    private static final Logger LOG = LoggerFactory.getLogger(RecetaDetalleResource.class);

    private static final String ENTITY_NAME = "recetaDetalle";

    @Value("${jhipster.clientApp.name:citasync}")
    private String applicationName;

    private final RecetaDetalleService recetaDetalleService;

    private final RecetaDetalleRepository recetaDetalleRepository;

    public RecetaDetalleResource(RecetaDetalleService recetaDetalleService, RecetaDetalleRepository recetaDetalleRepository) {
        this.recetaDetalleService = recetaDetalleService;
        this.recetaDetalleRepository = recetaDetalleRepository;
    }

    /**
     * {@code POST  /receta-detalles} : Create a new recetaDetalle.
     *
     * @param recetaDetalleDTO the recetaDetalleDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new recetaDetalleDTO, or with status {@code 400 (Bad Request)} if the recetaDetalle already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<RecetaDetalleDTO> createRecetaDetalle(@Valid @RequestBody RecetaDetalleDTO recetaDetalleDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save RecetaDetalle : {}", recetaDetalleDTO);
        if (recetaDetalleDTO.getId() != null) {
            throw new BadRequestAlertException("A new recetaDetalle cannot already have an ID", ENTITY_NAME, "idexists");
        }
        recetaDetalleDTO = recetaDetalleService.save(recetaDetalleDTO);
        return ResponseEntity.created(new URI("/api/receta-detalles/" + recetaDetalleDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, recetaDetalleDTO.getId().toString()))
            .body(recetaDetalleDTO);
    }

    /**
     * {@code PUT  /receta-detalles/:id} : Updates an existing recetaDetalle.
     *
     * @param id the id of the recetaDetalleDTO to save.
     * @param recetaDetalleDTO the recetaDetalleDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated recetaDetalleDTO,
     * or with status {@code 400 (Bad Request)} if the recetaDetalleDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the recetaDetalleDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RecetaDetalleDTO> updateRecetaDetalle(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RecetaDetalleDTO recetaDetalleDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update RecetaDetalle : {}, {}", id, recetaDetalleDTO);
        if (recetaDetalleDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, recetaDetalleDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!recetaDetalleRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        recetaDetalleDTO = recetaDetalleService.update(recetaDetalleDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, recetaDetalleDTO.getId().toString()))
            .body(recetaDetalleDTO);
    }

    /**
     * {@code PATCH  /receta-detalles/:id} : Partial updates given fields of an existing recetaDetalle, field will ignore if it is null
     *
     * @param id the id of the recetaDetalleDTO to save.
     * @param recetaDetalleDTO the recetaDetalleDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated recetaDetalleDTO,
     * or with status {@code 400 (Bad Request)} if the recetaDetalleDTO is not valid,
     * or with status {@code 404 (Not Found)} if the recetaDetalleDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the recetaDetalleDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RecetaDetalleDTO> partialUpdateRecetaDetalle(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RecetaDetalleDTO recetaDetalleDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update RecetaDetalle : {}, {}", id, recetaDetalleDTO);
        if (recetaDetalleDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, recetaDetalleDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!recetaDetalleRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RecetaDetalleDTO> result = recetaDetalleService.partialUpdate(recetaDetalleDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, recetaDetalleDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /receta-detalles} : get all the Receta Detalles.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Receta Detalles in body.
     */
    @GetMapping("")
    public List<RecetaDetalleDTO> getAllRecetaDetalles() {
        LOG.debug("REST request to get all RecetaDetalles");
        return recetaDetalleService.findAll();
    }

    /**
     * {@code GET  /receta-detalles/:id} : get the "id" recetaDetalle.
     *
     * @param id the id of the recetaDetalleDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the recetaDetalleDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RecetaDetalleDTO> getRecetaDetalle(@PathVariable("id") Long id) {
        LOG.debug("REST request to get RecetaDetalle : {}", id);
        Optional<RecetaDetalleDTO> recetaDetalleDTO = recetaDetalleService.findOne(id);
        return ResponseUtil.wrapOrNotFound(recetaDetalleDTO);
    }

    /**
     * {@code DELETE  /receta-detalles/:id} : delete the "id" recetaDetalle.
     *
     * @param id the id of the recetaDetalleDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecetaDetalle(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete RecetaDetalle : {}", id);
        recetaDetalleService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
