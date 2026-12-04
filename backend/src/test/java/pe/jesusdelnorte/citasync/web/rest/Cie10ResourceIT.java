package pe.jesusdelnorte.citasync.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static pe.jesusdelnorte.citasync.domain.Cie10Asserts.*;
import static pe.jesusdelnorte.citasync.web.rest.TestUtil.createUpdateProxyForBean;

import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.IntegrationTest;
import pe.jesusdelnorte.citasync.domain.Cie10;
import pe.jesusdelnorte.citasync.repository.Cie10Repository;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.service.dto.Cie10DTO;
import pe.jesusdelnorte.citasync.service.mapper.Cie10Mapper;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link Cie10Resource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = AuthoritiesConstants.ADMIN)
class Cie10ResourceIT {

    private static final String DEFAULT_CODIGO = "L56";
    private static final String UPDATED_CODIGO = "W47";

    private static final String DEFAULT_DESCRIPCION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPCION = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ACTIVO = false;
    private static final Boolean UPDATED_ACTIVO = true;

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_CREACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_CREACION = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_ACTUALIZACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_ACTUALIZACION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/admin/cie-10-s";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private Cie10Repository cie10Repository;

    @Autowired
    private Cie10Mapper cie10Mapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCie10MockMvc;

    private Cie10 cie10;

    private Cie10 insertedCie10;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Cie10 createEntity() {
        return new Cie10()
            .codigo(DEFAULT_CODIGO)
            .descripcion(DEFAULT_DESCRIPCION)
            .activo(DEFAULT_ACTIVO)
            .fechaCreacion(DEFAULT_FECHA_CREACION)
            .usuarioCreacion(DEFAULT_USUARIO_CREACION)
            .fechaActualizacion(DEFAULT_FECHA_ACTUALIZACION)
            .usuarioActualizacion(DEFAULT_USUARIO_ACTUALIZACION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Cie10 createUpdatedEntity() {
        return new Cie10()
            .codigo(UPDATED_CODIGO)
            .descripcion(UPDATED_DESCRIPCION)
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
    }

    @BeforeEach
    void initTest() {
        cie10 = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedCie10 != null) {
            cie10Repository.delete(insertedCie10);
            insertedCie10 = null;
        }
    }

    @Test
    @Transactional
    void createCie10() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Cie10
        Cie10DTO cie10DTO = cie10Mapper.toDto(cie10);
        var returnedCie10DTO = om.readValue(
            restCie10MockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cie10DTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Cie10DTO.class
        );

        // Validate the Cie10 in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCie10 = cie10Mapper.toEntity(returnedCie10DTO);
        assertCie10UpdatableFieldsEquals(returnedCie10, getPersistedCie10(returnedCie10));

        insertedCie10 = returnedCie10;
    }

    @Test
    @Transactional
    void createCie10WithExistingId() throws Exception {
        // Create the Cie10 with an existing ID
        cie10.setId(1L);
        Cie10DTO cie10DTO = cie10Mapper.toDto(cie10);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCie10MockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cie10DTO)))
            .andExpect(status().isBadRequest());

        // Validate the Cie10 in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodigoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        cie10.setCodigo(null);

        // Create the Cie10, which fails.
        Cie10DTO cie10DTO = cie10Mapper.toDto(cie10);

        restCie10MockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cie10DTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDescripcionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        cie10.setDescripcion(null);

        // Create the Cie10, which fails.
        Cie10DTO cie10DTO = cie10Mapper.toDto(cie10);

        restCie10MockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cie10DTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActivoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        cie10.setActivo(null);

        // Create the Cie10, which fails.
        Cie10DTO cie10DTO = cie10Mapper.toDto(cie10);

        restCie10MockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cie10DTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCie10s() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List
        restCie10MockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(cie10.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigo").value(hasItem(DEFAULT_CODIGO)))
            .andExpect(jsonPath("$.[*].descripcion").value(hasItem(DEFAULT_DESCRIPCION)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO)));
    }

    @Test
    @Transactional
    void getCie10() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get the cie10
        restCie10MockMvc
            .perform(get(ENTITY_API_URL_ID, cie10.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(cie10.getId().intValue()))
            .andExpect(jsonPath("$.codigo").value(DEFAULT_CODIGO))
            .andExpect(jsonPath("$.descripcion").value(DEFAULT_DESCRIPCION))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO));
    }

    @Test
    @Transactional
    void getCie10sByIdFiltering() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        Long id = cie10.getId();

        defaultCie10Filtering("id.equals=" + id, "id.notEquals=" + id);

        defaultCie10Filtering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultCie10Filtering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllCie10sByCodigoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where codigo equals to
        defaultCie10Filtering("codigo.equals=" + DEFAULT_CODIGO, "codigo.equals=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllCie10sByCodigoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where codigo in
        defaultCie10Filtering("codigo.in=" + DEFAULT_CODIGO + "," + UPDATED_CODIGO, "codigo.in=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllCie10sByCodigoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where codigo is not null
        defaultCie10Filtering("codigo.specified=true", "codigo.specified=false");
    }

    @Test
    @Transactional
    void getAllCie10sByCodigoContainsSomething() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where codigo contains
        defaultCie10Filtering("codigo.contains=" + DEFAULT_CODIGO, "codigo.contains=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllCie10sByCodigoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where codigo does not contain
        defaultCie10Filtering("codigo.doesNotContain=" + UPDATED_CODIGO, "codigo.doesNotContain=" + DEFAULT_CODIGO);
    }

    @Test
    @Transactional
    void getAllCie10sByDescripcionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where descripcion equals to
        defaultCie10Filtering("descripcion.equals=" + DEFAULT_DESCRIPCION, "descripcion.equals=" + UPDATED_DESCRIPCION);
    }

    @Test
    @Transactional
    void getAllCie10sByDescripcionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where descripcion in
        defaultCie10Filtering("descripcion.in=" + DEFAULT_DESCRIPCION + "," + UPDATED_DESCRIPCION, "descripcion.in=" + UPDATED_DESCRIPCION);
    }

    @Test
    @Transactional
    void getAllCie10sByDescripcionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where descripcion is not null
        defaultCie10Filtering("descripcion.specified=true", "descripcion.specified=false");
    }

    @Test
    @Transactional
    void getAllCie10sByDescripcionContainsSomething() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where descripcion contains
        defaultCie10Filtering("descripcion.contains=" + DEFAULT_DESCRIPCION, "descripcion.contains=" + UPDATED_DESCRIPCION);
    }

    @Test
    @Transactional
    void getAllCie10sByDescripcionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where descripcion does not contain
        defaultCie10Filtering("descripcion.doesNotContain=" + UPDATED_DESCRIPCION, "descripcion.doesNotContain=" + DEFAULT_DESCRIPCION);
    }

    @Test
    @Transactional
    void getAllCie10sByActivoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where activo equals to
        defaultCie10Filtering("activo.equals=" + DEFAULT_ACTIVO, "activo.equals=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllCie10sByActivoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where activo in
        defaultCie10Filtering("activo.in=" + DEFAULT_ACTIVO + "," + UPDATED_ACTIVO, "activo.in=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllCie10sByActivoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        // Get all the cie10List where activo is not null
        defaultCie10Filtering("activo.specified=true", "activo.specified=false");
    }

    private void defaultCie10Filtering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultCie10ShouldBeFound(shouldBeFound);
        defaultCie10ShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultCie10ShouldBeFound(String filter) throws Exception {
        restCie10MockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(cie10.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigo").value(hasItem(DEFAULT_CODIGO)))
            .andExpect(jsonPath("$.[*].descripcion").value(hasItem(DEFAULT_DESCRIPCION)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO)));

        // Check, that the count call also returns 1
        restCie10MockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultCie10ShouldNotBeFound(String filter) throws Exception {
        restCie10MockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restCie10MockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingCie10() throws Exception {
        // Get the cie10
        restCie10MockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCie10() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the cie10
        Cie10 updatedCie10 = cie10Repository.findById(cie10.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCie10 are not directly saved in db
        em.detach(updatedCie10);
        updatedCie10
            .codigo(UPDATED_CODIGO)
            .descripcion(UPDATED_DESCRIPCION)
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        Cie10DTO cie10DTO = cie10Mapper.toDto(updatedCie10);

        restCie10MockMvc
            .perform(
                put(ENTITY_API_URL_ID, cie10DTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cie10DTO))
            )
            .andExpect(status().isOk());

        // Validate the Cie10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCie10ToMatchAllProperties(updatedCie10);
    }

    @Test
    @Transactional
    void putNonExistingCie10() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        cie10.setId(longCount.incrementAndGet());

        // Create the Cie10
        Cie10DTO cie10DTO = cie10Mapper.toDto(cie10);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCie10MockMvc
            .perform(
                put(ENTITY_API_URL_ID, cie10DTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cie10DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Cie10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCie10() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        cie10.setId(longCount.incrementAndGet());

        // Create the Cie10
        Cie10DTO cie10DTO = cie10Mapper.toDto(cie10);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCie10MockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(cie10DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Cie10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCie10() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        cie10.setId(longCount.incrementAndGet());

        // Create the Cie10
        Cie10DTO cie10DTO = cie10Mapper.toDto(cie10);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCie10MockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(cie10DTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Cie10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCie10WithPatch() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the cie10 using partial update
        Cie10 partialUpdatedCie10 = new Cie10();
        partialUpdatedCie10.setId(cie10.getId());

        partialUpdatedCie10
            .codigo(UPDATED_CODIGO)
            .descripcion(UPDATED_DESCRIPCION)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restCie10MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCie10.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCie10))
            )
            .andExpect(status().isOk());

        // Validate the Cie10 in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCie10UpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedCie10, cie10), getPersistedCie10(cie10));
    }

    @Test
    @Transactional
    void fullUpdateCie10WithPatch() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the cie10 using partial update
        Cie10 partialUpdatedCie10 = new Cie10();
        partialUpdatedCie10.setId(cie10.getId());

        partialUpdatedCie10
            .codigo(UPDATED_CODIGO)
            .descripcion(UPDATED_DESCRIPCION)
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restCie10MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCie10.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCie10))
            )
            .andExpect(status().isOk());

        // Validate the Cie10 in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCie10UpdatableFieldsEquals(partialUpdatedCie10, getPersistedCie10(partialUpdatedCie10));
    }

    @Test
    @Transactional
    void patchNonExistingCie10() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        cie10.setId(longCount.incrementAndGet());

        // Create the Cie10
        Cie10DTO cie10DTO = cie10Mapper.toDto(cie10);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCie10MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, cie10DTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(cie10DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Cie10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCie10() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        cie10.setId(longCount.incrementAndGet());

        // Create the Cie10
        Cie10DTO cie10DTO = cie10Mapper.toDto(cie10);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCie10MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(cie10DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Cie10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCie10() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        cie10.setId(longCount.incrementAndGet());

        // Create the Cie10
        Cie10DTO cie10DTO = cie10Mapper.toDto(cie10);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCie10MockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(cie10DTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Cie10 in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCie10() throws Exception {
        // Initialize the database
        insertedCie10 = cie10Repository.saveAndFlush(cie10);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the cie10
        restCie10MockMvc
            .perform(delete(ENTITY_API_URL_ID, cie10.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return cie10Repository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected Cie10 getPersistedCie10(Cie10 cie10) {
        return cie10Repository.findById(cie10.getId()).orElseThrow();
    }

    protected void assertPersistedCie10ToMatchAllProperties(Cie10 expectedCie10) {
        assertCie10AllPropertiesEquals(expectedCie10, getPersistedCie10(expectedCie10));
    }

    protected void assertPersistedCie10ToMatchUpdatableProperties(Cie10 expectedCie10) {
        assertCie10AllUpdatablePropertiesEquals(expectedCie10, getPersistedCie10(expectedCie10));
    }
}
