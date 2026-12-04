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
import pe.jesusdelnorte.citasync.repository.AseguradoraRepository;
import pe.jesusdelnorte.citasync.service.AseguradoraService;
import pe.jesusdelnorte.citasync.service.dto.AseguradoraDTO;
import pe.jesusdelnorte.citasync.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link pe.jesusdelnorte.citasync.domain.Aseguradora}.
 */
@RestController
@RequestMapping("/api/admin/aseguradoras")
public class AseguradoraResource {

    private static final Logger LOG = LoggerFactory.getLogger(AseguradoraResource.class);

    private static final String ENTITY_NAME = "aseguradora";

    @Value("${jhipster.clientApp.name:citasync}")
    private String applicationName;

    private final AseguradoraService aseguradoraService;

    private final AseguradoraRepository aseguradoraRepository;

    public AseguradoraResource(AseguradoraService aseguradoraService, AseguradoraRepository aseguradoraRepository) {
        this.aseguradoraService = aseguradoraService;
        this.aseguradoraRepository = aseguradoraRepository;
    }

    /**
     * {@code POST  /aseguradoras} : Create a new aseguradora.
     *
     * @param aseguradoraDTO the aseguradoraDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new aseguradoraDTO, or with status {@code 400 (Bad Request)} if the aseguradora already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AseguradoraDTO> createAseguradora(@Valid @RequestBody AseguradoraDTO aseguradoraDTO) throws URISyntaxException {
        LOG.debug("REST request to save Aseguradora : {}", aseguradoraDTO);
        if (aseguradoraDTO.getId() != null) {
            throw new BadRequestAlertException("A new aseguradora cannot already have an ID", ENTITY_NAME, "idexists");
        }
        aseguradoraDTO = aseguradoraService.save(aseguradoraDTO);
        return ResponseEntity.created(new URI("/api/aseguradoras/" + aseguradoraDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, aseguradoraDTO.getId().toString()))
            .body(aseguradoraDTO);
    }

    /**
     * {@code PUT  /aseguradoras/:id} : Updates an existing aseguradora.
     *
     * @param id the id of the aseguradoraDTO to save.
     * @param aseguradoraDTO the aseguradoraDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated aseguradoraDTO,
     * or with status {@code 400 (Bad Request)} if the aseguradoraDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the aseguradoraDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AseguradoraDTO> updateAseguradora(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody AseguradoraDTO aseguradoraDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Aseguradora : {}, {}", id, aseguradoraDTO);
        if (aseguradoraDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, aseguradoraDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!aseguradoraRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        aseguradoraDTO = aseguradoraService.update(aseguradoraDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, aseguradoraDTO.getId().toString()))
            .body(aseguradoraDTO);
    }

    /**
     * {@code PATCH  /aseguradoras/:id} : Partial updates given fields of an existing aseguradora, field will ignore if it is null
     *
     * @param id the id of the aseguradoraDTO to save.
     * @param aseguradoraDTO the aseguradoraDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated aseguradoraDTO,
     * or with status {@code 400 (Bad Request)} if the aseguradoraDTO is not valid,
     * or with status {@code 404 (Not Found)} if the aseguradoraDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the aseguradoraDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AseguradoraDTO> partialUpdateAseguradora(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody AseguradoraDTO aseguradoraDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update Aseguradora : {}, {}", id, aseguradoraDTO);
        if (aseguradoraDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, aseguradoraDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!aseguradoraRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AseguradoraDTO> result = aseguradoraService.partialUpdate(aseguradoraDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, aseguradoraDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /aseguradoras} : get all the Aseguradoras.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Aseguradoras in body.
     */
    @GetMapping("")
    public ResponseEntity<List<AseguradoraDTO>> getAllAseguradoras(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Aseguradoras");
        Page<AseguradoraDTO> page = aseguradoraService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /aseguradoras/:id} : get the "id" aseguradora.
     *
     * @param id the id of the aseguradoraDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the aseguradoraDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AseguradoraDTO> getAseguradora(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Aseguradora : {}", id);
        Optional<AseguradoraDTO> aseguradoraDTO = aseguradoraService.findOne(id);
        return ResponseUtil.wrapOrNotFound(aseguradoraDTO);
    }

    /**
     * {@code DELETE  /aseguradoras/:id} : delete the "id" aseguradora.
     *
     * @param id the id of the aseguradoraDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAseguradora(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Aseguradora : {}", id);
        aseguradoraService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
