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
import pe.jesusdelnorte.citasync.repository.RolRepository;
import pe.jesusdelnorte.citasync.service.RolService;
import pe.jesusdelnorte.citasync.service.dto.RolDTO;
import pe.jesusdelnorte.citasync.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link pe.jesusdelnorte.citasync.domain.Rol}.
 */
@RestController
@RequestMapping("/api/admin/rols")
public class RolResource {

    private static final Logger LOG = LoggerFactory.getLogger(RolResource.class);

    private static final String ENTITY_NAME = "rol";

    @Value("${jhipster.clientApp.name:citasync}")
    private String applicationName;

    private final RolService rolService;

    private final RolRepository rolRepository;

    public RolResource(RolService rolService, RolRepository rolRepository) {
        this.rolService = rolService;
        this.rolRepository = rolRepository;
    }

    /**
     * {@code POST  /rols} : Create a new rol.
     *
     * @param rolDTO the rolDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new rolDTO, or with status {@code 400 (Bad Request)} if the rol already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<RolDTO> createRol(@Valid @RequestBody RolDTO rolDTO) throws URISyntaxException {
        LOG.debug("REST request to save Rol : {}", rolDTO);
        if (rolDTO.getId() != null) {
            throw new BadRequestAlertException("A new rol cannot already have an ID", ENTITY_NAME, "idexists");
        }
        rolDTO = rolService.save(rolDTO);
        return ResponseEntity.created(new URI("/api/rols/" + rolDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, rolDTO.getId().toString()))
            .body(rolDTO);
    }

    /**
     * {@code PUT  /rols/:id} : Updates an existing rol.
     *
     * @param id the id of the rolDTO to save.
     * @param rolDTO the rolDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated rolDTO,
     * or with status {@code 400 (Bad Request)} if the rolDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the rolDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RolDTO> updateRol(@PathVariable(value = "id", required = false) final Long id, @Valid @RequestBody RolDTO rolDTO)
        throws URISyntaxException {
        LOG.debug("REST request to update Rol : {}, {}", id, rolDTO);
        if (rolDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, rolDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!rolRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        rolDTO = rolService.update(rolDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, rolDTO.getId().toString()))
            .body(rolDTO);
    }

    /**
     * {@code PATCH  /rols/:id} : Partial updates given fields of an existing rol, field will ignore if it is null
     *
     * @param id the id of the rolDTO to save.
     * @param rolDTO the rolDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated rolDTO,
     * or with status {@code 400 (Bad Request)} if the rolDTO is not valid,
     * or with status {@code 404 (Not Found)} if the rolDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the rolDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RolDTO> partialUpdateRol(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RolDTO rolDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update Rol : {}, {}", id, rolDTO);
        if (rolDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, rolDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!rolRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RolDTO> result = rolService.partialUpdate(rolDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, rolDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /rols} : get all the Rols.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Rols in body.
     */
    @GetMapping("")
    public List<RolDTO> getAllRols() {
        LOG.debug("REST request to get all Rols");
        return rolService.findAll();
    }

    /**
     * {@code GET  /rols/:id} : get the "id" rol.
     *
     * @param id the id of the rolDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the rolDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RolDTO> getRol(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Rol : {}", id);
        Optional<RolDTO> rolDTO = rolService.findOne(id);
        return ResponseUtil.wrapOrNotFound(rolDTO);
    }

    /**
     * {@code DELETE  /rols/:id} : delete the "id" rol.
     *
     * @param id the id of the rolDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRol(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Rol : {}", id);
        rolService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
