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
import pe.jesusdelnorte.citasync.repository.HorarioMedicoRepository;
import pe.jesusdelnorte.citasync.service.HorarioMedicoService;
import pe.jesusdelnorte.citasync.service.dto.HorarioMedicoDTO;
import pe.jesusdelnorte.citasync.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link pe.jesusdelnorte.citasync.domain.HorarioMedico}.
 */
@RestController
@RequestMapping("/api/admin/horario-medicos")
public class HorarioMedicoResource {

    private static final Logger LOG = LoggerFactory.getLogger(HorarioMedicoResource.class);

    private static final String ENTITY_NAME = "horarioMedico";

    @Value("${jhipster.clientApp.name:citasync}")
    private String applicationName;

    private final HorarioMedicoService horarioMedicoService;

    private final HorarioMedicoRepository horarioMedicoRepository;

    public HorarioMedicoResource(HorarioMedicoService horarioMedicoService, HorarioMedicoRepository horarioMedicoRepository) {
        this.horarioMedicoService = horarioMedicoService;
        this.horarioMedicoRepository = horarioMedicoRepository;
    }

    /**
     * {@code POST  /horario-medicos} : Create a new horarioMedico.
     *
     * @param horarioMedicoDTO the horarioMedicoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new horarioMedicoDTO, or with status {@code 400 (Bad Request)} if the horarioMedico already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<HorarioMedicoDTO> createHorarioMedico(@Valid @RequestBody HorarioMedicoDTO horarioMedicoDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save HorarioMedico : {}", horarioMedicoDTO);
        if (horarioMedicoDTO.getId() != null) {
            throw new BadRequestAlertException("A new horarioMedico cannot already have an ID", ENTITY_NAME, "idexists");
        }
        horarioMedicoDTO = horarioMedicoService.save(horarioMedicoDTO);
        return ResponseEntity.created(new URI("/api/horario-medicos/" + horarioMedicoDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, horarioMedicoDTO.getId().toString()))
            .body(horarioMedicoDTO);
    }

    /**
     * {@code PUT  /horario-medicos/:id} : Updates an existing horarioMedico.
     *
     * @param id the id of the horarioMedicoDTO to save.
     * @param horarioMedicoDTO the horarioMedicoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated horarioMedicoDTO,
     * or with status {@code 400 (Bad Request)} if the horarioMedicoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the horarioMedicoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<HorarioMedicoDTO> updateHorarioMedico(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody HorarioMedicoDTO horarioMedicoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update HorarioMedico : {}, {}", id, horarioMedicoDTO);
        if (horarioMedicoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, horarioMedicoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!horarioMedicoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        horarioMedicoDTO = horarioMedicoService.update(horarioMedicoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, horarioMedicoDTO.getId().toString()))
            .body(horarioMedicoDTO);
    }

    /**
     * {@code PATCH  /horario-medicos/:id} : Partial updates given fields of an existing horarioMedico, field will ignore if it is null
     *
     * @param id the id of the horarioMedicoDTO to save.
     * @param horarioMedicoDTO the horarioMedicoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated horarioMedicoDTO,
     * or with status {@code 400 (Bad Request)} if the horarioMedicoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the horarioMedicoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the horarioMedicoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<HorarioMedicoDTO> partialUpdateHorarioMedico(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody HorarioMedicoDTO horarioMedicoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update HorarioMedico : {}, {}", id, horarioMedicoDTO);
        if (horarioMedicoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, horarioMedicoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!horarioMedicoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<HorarioMedicoDTO> result = horarioMedicoService.partialUpdate(horarioMedicoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, horarioMedicoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /horario-medicos} : get all the Horario Medicos.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Horario Medicos in body.
     */
    @GetMapping("")
    public List<HorarioMedicoDTO> getAllHorarioMedicos(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all HorarioMedicos");
        if (eagerload) {
            return horarioMedicoService.findAllWithEagerRelationships();
        } else {
            return horarioMedicoService.findAll();
        }
    }

    /**
     * {@code GET  /horario-medicos/:id} : get the "id" horarioMedico.
     *
     * @param id the id of the horarioMedicoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the horarioMedicoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<HorarioMedicoDTO> getHorarioMedico(@PathVariable("id") Long id) {
        LOG.debug("REST request to get HorarioMedico : {}", id);
        Optional<HorarioMedicoDTO> horarioMedicoDTO = horarioMedicoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(horarioMedicoDTO);
    }

    /**
     * {@code DELETE  /horario-medicos/:id} : delete the "id" horarioMedico.
     *
     * @param id the id of the horarioMedicoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHorarioMedico(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete HorarioMedico : {}", id);
        horarioMedicoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
