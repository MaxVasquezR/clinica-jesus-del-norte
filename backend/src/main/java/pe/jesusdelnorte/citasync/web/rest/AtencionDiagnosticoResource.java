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
import pe.jesusdelnorte.citasync.repository.AtencionDiagnosticoRepository;
import pe.jesusdelnorte.citasync.service.AtencionDiagnosticoService;
import pe.jesusdelnorte.citasync.service.dto.AtencionDiagnosticoDTO;
import pe.jesusdelnorte.citasync.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link pe.jesusdelnorte.citasync.domain.AtencionDiagnostico}.
 */
@RestController
@RequestMapping("/api/admin/atencion-diagnosticos")
public class AtencionDiagnosticoResource {

    private static final Logger LOG = LoggerFactory.getLogger(AtencionDiagnosticoResource.class);

    private static final String ENTITY_NAME = "atencionDiagnostico";

    @Value("${jhipster.clientApp.name:citasync}")
    private String applicationName;

    private final AtencionDiagnosticoService atencionDiagnosticoService;

    private final AtencionDiagnosticoRepository atencionDiagnosticoRepository;

    public AtencionDiagnosticoResource(
        AtencionDiagnosticoService atencionDiagnosticoService,
        AtencionDiagnosticoRepository atencionDiagnosticoRepository
    ) {
        this.atencionDiagnosticoService = atencionDiagnosticoService;
        this.atencionDiagnosticoRepository = atencionDiagnosticoRepository;
    }

    /**
     * {@code POST  /atencion-diagnosticos} : Create a new atencionDiagnostico.
     *
     * @param atencionDiagnosticoDTO the atencionDiagnosticoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new atencionDiagnosticoDTO, or with status {@code 400 (Bad Request)} if the atencionDiagnostico already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AtencionDiagnosticoDTO> createAtencionDiagnostico(
        @Valid @RequestBody AtencionDiagnosticoDTO atencionDiagnosticoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save AtencionDiagnostico : {}", atencionDiagnosticoDTO);
        if (atencionDiagnosticoDTO.getId() != null) {
            throw new BadRequestAlertException("A new atencionDiagnostico cannot already have an ID", ENTITY_NAME, "idexists");
        }
        atencionDiagnosticoDTO = atencionDiagnosticoService.save(atencionDiagnosticoDTO);
        return ResponseEntity.created(new URI("/api/atencion-diagnosticos/" + atencionDiagnosticoDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, atencionDiagnosticoDTO.getId().toString()))
            .body(atencionDiagnosticoDTO);
    }

    /**
     * {@code PUT  /atencion-diagnosticos/:id} : Updates an existing atencionDiagnostico.
     *
     * @param id the id of the atencionDiagnosticoDTO to save.
     * @param atencionDiagnosticoDTO the atencionDiagnosticoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated atencionDiagnosticoDTO,
     * or with status {@code 400 (Bad Request)} if the atencionDiagnosticoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the atencionDiagnosticoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AtencionDiagnosticoDTO> updateAtencionDiagnostico(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody AtencionDiagnosticoDTO atencionDiagnosticoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update AtencionDiagnostico : {}, {}", id, atencionDiagnosticoDTO);
        if (atencionDiagnosticoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, atencionDiagnosticoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!atencionDiagnosticoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        atencionDiagnosticoDTO = atencionDiagnosticoService.update(atencionDiagnosticoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, atencionDiagnosticoDTO.getId().toString()))
            .body(atencionDiagnosticoDTO);
    }

    /**
     * {@code PATCH  /atencion-diagnosticos/:id} : Partial updates given fields of an existing atencionDiagnostico, field will ignore if it is null
     *
     * @param id the id of the atencionDiagnosticoDTO to save.
     * @param atencionDiagnosticoDTO the atencionDiagnosticoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated atencionDiagnosticoDTO,
     * or with status {@code 400 (Bad Request)} if the atencionDiagnosticoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the atencionDiagnosticoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the atencionDiagnosticoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AtencionDiagnosticoDTO> partialUpdateAtencionDiagnostico(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody AtencionDiagnosticoDTO atencionDiagnosticoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update AtencionDiagnostico : {}, {}", id, atencionDiagnosticoDTO);
        if (atencionDiagnosticoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, atencionDiagnosticoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!atencionDiagnosticoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AtencionDiagnosticoDTO> result = atencionDiagnosticoService.partialUpdate(atencionDiagnosticoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, atencionDiagnosticoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /atencion-diagnosticos} : get all the Atencion Diagnosticos.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Atencion Diagnosticos in body.
     */
    @GetMapping("")
    public List<AtencionDiagnosticoDTO> getAllAtencionDiagnosticos(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all AtencionDiagnosticos");
        if (eagerload) {
            return atencionDiagnosticoService.findAllWithEagerRelationships();
        } else {
            return atencionDiagnosticoService.findAll();
        }
    }

    /**
     * {@code GET  /atencion-diagnosticos/:id} : get the "id" atencionDiagnostico.
     *
     * @param id the id of the atencionDiagnosticoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the atencionDiagnosticoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AtencionDiagnosticoDTO> getAtencionDiagnostico(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AtencionDiagnostico : {}", id);
        Optional<AtencionDiagnosticoDTO> atencionDiagnosticoDTO = atencionDiagnosticoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(atencionDiagnosticoDTO);
    }

    /**
     * {@code DELETE  /atencion-diagnosticos/:id} : delete the "id" atencionDiagnostico.
     *
     * @param id the id of the atencionDiagnosticoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAtencionDiagnostico(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AtencionDiagnostico : {}", id);
        atencionDiagnosticoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
