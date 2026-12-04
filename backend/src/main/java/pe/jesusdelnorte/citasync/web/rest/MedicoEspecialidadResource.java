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
import pe.jesusdelnorte.citasync.repository.MedicoEspecialidadRepository;
import pe.jesusdelnorte.citasync.service.MedicoEspecialidadService;
import pe.jesusdelnorte.citasync.service.dto.MedicoEspecialidadDTO;
import pe.jesusdelnorte.citasync.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link pe.jesusdelnorte.citasync.domain.MedicoEspecialidad}.
 */
@RestController
@RequestMapping("/api/admin/medico-especialidads")
public class MedicoEspecialidadResource {

    private static final Logger LOG = LoggerFactory.getLogger(MedicoEspecialidadResource.class);

    private static final String ENTITY_NAME = "medicoEspecialidad";

    @Value("${jhipster.clientApp.name:citasync}")
    private String applicationName;

    private final MedicoEspecialidadService medicoEspecialidadService;

    private final MedicoEspecialidadRepository medicoEspecialidadRepository;

    public MedicoEspecialidadResource(
        MedicoEspecialidadService medicoEspecialidadService,
        MedicoEspecialidadRepository medicoEspecialidadRepository
    ) {
        this.medicoEspecialidadService = medicoEspecialidadService;
        this.medicoEspecialidadRepository = medicoEspecialidadRepository;
    }

    /**
     * {@code POST  /medico-especialidads} : Create a new medicoEspecialidad.
     *
     * @param medicoEspecialidadDTO the medicoEspecialidadDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new medicoEspecialidadDTO, or with status {@code 400 (Bad Request)} if the medicoEspecialidad already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MedicoEspecialidadDTO> createMedicoEspecialidad(@Valid @RequestBody MedicoEspecialidadDTO medicoEspecialidadDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save MedicoEspecialidad : {}", medicoEspecialidadDTO);
        if (medicoEspecialidadDTO.getId() != null) {
            throw new BadRequestAlertException("A new medicoEspecialidad cannot already have an ID", ENTITY_NAME, "idexists");
        }
        medicoEspecialidadDTO = medicoEspecialidadService.save(medicoEspecialidadDTO);
        return ResponseEntity.created(new URI("/api/medico-especialidads/" + medicoEspecialidadDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, medicoEspecialidadDTO.getId().toString()))
            .body(medicoEspecialidadDTO);
    }

    /**
     * {@code PUT  /medico-especialidads/:id} : Updates an existing medicoEspecialidad.
     *
     * @param id the id of the medicoEspecialidadDTO to save.
     * @param medicoEspecialidadDTO the medicoEspecialidadDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated medicoEspecialidadDTO,
     * or with status {@code 400 (Bad Request)} if the medicoEspecialidadDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the medicoEspecialidadDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MedicoEspecialidadDTO> updateMedicoEspecialidad(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MedicoEspecialidadDTO medicoEspecialidadDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MedicoEspecialidad : {}, {}", id, medicoEspecialidadDTO);
        if (medicoEspecialidadDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, medicoEspecialidadDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!medicoEspecialidadRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        medicoEspecialidadDTO = medicoEspecialidadService.update(medicoEspecialidadDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, medicoEspecialidadDTO.getId().toString()))
            .body(medicoEspecialidadDTO);
    }

    /**
     * {@code PATCH  /medico-especialidads/:id} : Partial updates given fields of an existing medicoEspecialidad, field will ignore if it is null
     *
     * @param id the id of the medicoEspecialidadDTO to save.
     * @param medicoEspecialidadDTO the medicoEspecialidadDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated medicoEspecialidadDTO,
     * or with status {@code 400 (Bad Request)} if the medicoEspecialidadDTO is not valid,
     * or with status {@code 404 (Not Found)} if the medicoEspecialidadDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the medicoEspecialidadDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MedicoEspecialidadDTO> partialUpdateMedicoEspecialidad(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MedicoEspecialidadDTO medicoEspecialidadDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MedicoEspecialidad : {}, {}", id, medicoEspecialidadDTO);
        if (medicoEspecialidadDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, medicoEspecialidadDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!medicoEspecialidadRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MedicoEspecialidadDTO> result = medicoEspecialidadService.partialUpdate(medicoEspecialidadDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, medicoEspecialidadDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /medico-especialidads} : get all the Medico Especialidads.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Medico Especialidads in body.
     */
    @GetMapping("")
    public List<MedicoEspecialidadDTO> getAllMedicoEspecialidads(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all MedicoEspecialidads");
        if (eagerload) {
            return medicoEspecialidadService.findAllWithEagerRelationships();
        } else {
            return medicoEspecialidadService.findAll();
        }
    }

    /**
     * {@code GET  /medico-especialidads/:id} : get the "id" medicoEspecialidad.
     *
     * @param id the id of the medicoEspecialidadDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the medicoEspecialidadDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MedicoEspecialidadDTO> getMedicoEspecialidad(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MedicoEspecialidad : {}", id);
        Optional<MedicoEspecialidadDTO> medicoEspecialidadDTO = medicoEspecialidadService.findOne(id);
        return ResponseUtil.wrapOrNotFound(medicoEspecialidadDTO);
    }

    /**
     * {@code DELETE  /medico-especialidads/:id} : delete the "id" medicoEspecialidad.
     *
     * @param id the id of the medicoEspecialidadDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicoEspecialidad(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MedicoEspecialidad : {}", id);
        medicoEspecialidadService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
