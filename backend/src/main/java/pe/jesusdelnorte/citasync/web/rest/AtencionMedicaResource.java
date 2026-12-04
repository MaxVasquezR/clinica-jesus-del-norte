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
import pe.jesusdelnorte.citasync.repository.AtencionMedicaRepository;
import pe.jesusdelnorte.citasync.service.AtencionMedicaService;
import pe.jesusdelnorte.citasync.service.dto.AtencionMedicaDTO;
import pe.jesusdelnorte.citasync.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link pe.jesusdelnorte.citasync.domain.AtencionMedica}.
 */
@RestController
@RequestMapping("/api/admin/atencion-medicas")
public class AtencionMedicaResource {

    private static final Logger LOG = LoggerFactory.getLogger(AtencionMedicaResource.class);

    private static final String ENTITY_NAME = "atencionMedica";

    @Value("${jhipster.clientApp.name:citasync}")
    private String applicationName;

    private final AtencionMedicaService atencionMedicaService;

    private final AtencionMedicaRepository atencionMedicaRepository;

    public AtencionMedicaResource(AtencionMedicaService atencionMedicaService, AtencionMedicaRepository atencionMedicaRepository) {
        this.atencionMedicaService = atencionMedicaService;
        this.atencionMedicaRepository = atencionMedicaRepository;
    }

    /**
     * {@code POST  /atencion-medicas} : Create a new atencionMedica.
     *
     * @param atencionMedicaDTO the atencionMedicaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new atencionMedicaDTO, or with status {@code 400 (Bad Request)} if the atencionMedica already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AtencionMedicaDTO> createAtencionMedica(@Valid @RequestBody AtencionMedicaDTO atencionMedicaDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save AtencionMedica : {}", atencionMedicaDTO);
        if (atencionMedicaDTO.getId() != null) {
            throw new BadRequestAlertException("A new atencionMedica cannot already have an ID", ENTITY_NAME, "idexists");
        }
        atencionMedicaDTO = atencionMedicaService.save(atencionMedicaDTO);
        return ResponseEntity.created(new URI("/api/atencion-medicas/" + atencionMedicaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, atencionMedicaDTO.getId().toString()))
            .body(atencionMedicaDTO);
    }

    /**
     * {@code PUT  /atencion-medicas/:id} : Updates an existing atencionMedica.
     *
     * @param id the id of the atencionMedicaDTO to save.
     * @param atencionMedicaDTO the atencionMedicaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated atencionMedicaDTO,
     * or with status {@code 400 (Bad Request)} if the atencionMedicaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the atencionMedicaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AtencionMedicaDTO> updateAtencionMedica(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody AtencionMedicaDTO atencionMedicaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update AtencionMedica : {}, {}", id, atencionMedicaDTO);
        if (atencionMedicaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, atencionMedicaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!atencionMedicaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        atencionMedicaDTO = atencionMedicaService.update(atencionMedicaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, atencionMedicaDTO.getId().toString()))
            .body(atencionMedicaDTO);
    }

    /**
     * {@code PATCH  /atencion-medicas/:id} : Partial updates given fields of an existing atencionMedica, field will ignore if it is null
     *
     * @param id the id of the atencionMedicaDTO to save.
     * @param atencionMedicaDTO the atencionMedicaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated atencionMedicaDTO,
     * or with status {@code 400 (Bad Request)} if the atencionMedicaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the atencionMedicaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the atencionMedicaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AtencionMedicaDTO> partialUpdateAtencionMedica(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody AtencionMedicaDTO atencionMedicaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update AtencionMedica : {}, {}", id, atencionMedicaDTO);
        if (atencionMedicaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, atencionMedicaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!atencionMedicaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AtencionMedicaDTO> result = atencionMedicaService.partialUpdate(atencionMedicaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, atencionMedicaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /atencion-medicas} : get all the Atencion Medicas.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Atencion Medicas in body.
     */
    @GetMapping("")
    public List<AtencionMedicaDTO> getAllAtencionMedicas(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all AtencionMedicas");
        if (eagerload) {
            return atencionMedicaService.findAllWithEagerRelationships();
        } else {
            return atencionMedicaService.findAll();
        }
    }

    /**
     * {@code GET  /atencion-medicas/:id} : get the "id" atencionMedica.
     *
     * @param id the id of the atencionMedicaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the atencionMedicaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AtencionMedicaDTO> getAtencionMedica(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AtencionMedica : {}", id);
        Optional<AtencionMedicaDTO> atencionMedicaDTO = atencionMedicaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(atencionMedicaDTO);
    }

    /**
     * {@code DELETE  /atencion-medicas/:id} : delete the "id" atencionMedica.
     *
     * @param id the id of the atencionMedicaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAtencionMedica(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AtencionMedica : {}", id);
        atencionMedicaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
