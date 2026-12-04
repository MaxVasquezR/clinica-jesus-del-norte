package pe.jesusdelnorte.citasync.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static pe.jesusdelnorte.citasync.domain.AseguradoraAsserts.*;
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
import pe.jesusdelnorte.citasync.domain.Aseguradora;
import pe.jesusdelnorte.citasync.repository.AseguradoraRepository;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.service.dto.AseguradoraDTO;
import pe.jesusdelnorte.citasync.service.mapper.AseguradoraMapper;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link AseguradoraResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = AuthoritiesConstants.ADMIN)
class AseguradoraResourceIT {

    private static final String DEFAULT_NOMBRE = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/admin/aseguradoras";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AseguradoraRepository aseguradoraRepository;

    @Autowired
    private AseguradoraMapper aseguradoraMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAseguradoraMockMvc;

    private Aseguradora aseguradora;

    private Aseguradora insertedAseguradora;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Aseguradora createEntity() {
        return new Aseguradora()
            .nombre(DEFAULT_NOMBRE)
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
    public static Aseguradora createUpdatedEntity() {
        return new Aseguradora()
            .nombre(UPDATED_NOMBRE)
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
    }

    @BeforeEach
    void initTest() {
        aseguradora = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAseguradora != null) {
            aseguradoraRepository.delete(insertedAseguradora);
            insertedAseguradora = null;
        }
    }

    @Test
    @Transactional
    void createAseguradora() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Aseguradora
        AseguradoraDTO aseguradoraDTO = aseguradoraMapper.toDto(aseguradora);
        var returnedAseguradoraDTO = om.readValue(
            restAseguradoraMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(aseguradoraDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AseguradoraDTO.class
        );

        // Validate the Aseguradora in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAseguradora = aseguradoraMapper.toEntity(returnedAseguradoraDTO);
        assertAseguradoraUpdatableFieldsEquals(returnedAseguradora, getPersistedAseguradora(returnedAseguradora));

        insertedAseguradora = returnedAseguradora;
    }

    @Test
    @Transactional
    void createAseguradoraWithExistingId() throws Exception {
        // Create the Aseguradora with an existing ID
        aseguradora.setId(1L);
        AseguradoraDTO aseguradoraDTO = aseguradoraMapper.toDto(aseguradora);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAseguradoraMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(aseguradoraDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Aseguradora in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        aseguradora.setNombre(null);

        // Create the Aseguradora, which fails.
        AseguradoraDTO aseguradoraDTO = aseguradoraMapper.toDto(aseguradora);

        restAseguradoraMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(aseguradoraDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActivoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        aseguradora.setActivo(null);

        // Create the Aseguradora, which fails.
        AseguradoraDTO aseguradoraDTO = aseguradoraMapper.toDto(aseguradora);

        restAseguradoraMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(aseguradoraDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAseguradoras() throws Exception {
        // Initialize the database
        insertedAseguradora = aseguradoraRepository.saveAndFlush(aseguradora);

        // Get all the aseguradoraList
        restAseguradoraMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(aseguradora.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO)));
    }

    @Test
    @Transactional
    void getAseguradora() throws Exception {
        // Initialize the database
        insertedAseguradora = aseguradoraRepository.saveAndFlush(aseguradora);

        // Get the aseguradora
        restAseguradoraMockMvc
            .perform(get(ENTITY_API_URL_ID, aseguradora.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(aseguradora.getId().intValue()))
            .andExpect(jsonPath("$.nombre").value(DEFAULT_NOMBRE))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO));
    }

    @Test
    @Transactional
    void getNonExistingAseguradora() throws Exception {
        // Get the aseguradora
        restAseguradoraMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAseguradora() throws Exception {
        // Initialize the database
        insertedAseguradora = aseguradoraRepository.saveAndFlush(aseguradora);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the aseguradora
        Aseguradora updatedAseguradora = aseguradoraRepository.findById(aseguradora.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAseguradora are not directly saved in db
        em.detach(updatedAseguradora);
        updatedAseguradora
            .nombre(UPDATED_NOMBRE)
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        AseguradoraDTO aseguradoraDTO = aseguradoraMapper.toDto(updatedAseguradora);

        restAseguradoraMockMvc
            .perform(
                put(ENTITY_API_URL_ID, aseguradoraDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(aseguradoraDTO))
            )
            .andExpect(status().isOk());

        // Validate the Aseguradora in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAseguradoraToMatchAllProperties(updatedAseguradora);
    }

    @Test
    @Transactional
    void putNonExistingAseguradora() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        aseguradora.setId(longCount.incrementAndGet());

        // Create the Aseguradora
        AseguradoraDTO aseguradoraDTO = aseguradoraMapper.toDto(aseguradora);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAseguradoraMockMvc
            .perform(
                put(ENTITY_API_URL_ID, aseguradoraDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(aseguradoraDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Aseguradora in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAseguradora() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        aseguradora.setId(longCount.incrementAndGet());

        // Create the Aseguradora
        AseguradoraDTO aseguradoraDTO = aseguradoraMapper.toDto(aseguradora);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAseguradoraMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(aseguradoraDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Aseguradora in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAseguradora() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        aseguradora.setId(longCount.incrementAndGet());

        // Create the Aseguradora
        AseguradoraDTO aseguradoraDTO = aseguradoraMapper.toDto(aseguradora);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAseguradoraMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(aseguradoraDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Aseguradora in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAseguradoraWithPatch() throws Exception {
        // Initialize the database
        insertedAseguradora = aseguradoraRepository.saveAndFlush(aseguradora);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the aseguradora using partial update
        Aseguradora partialUpdatedAseguradora = new Aseguradora();
        partialUpdatedAseguradora.setId(aseguradora.getId());

        partialUpdatedAseguradora.nombre(UPDATED_NOMBRE).activo(UPDATED_ACTIVO).fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restAseguradoraMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAseguradora.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAseguradora))
            )
            .andExpect(status().isOk());

        // Validate the Aseguradora in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAseguradoraUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAseguradora, aseguradora),
            getPersistedAseguradora(aseguradora)
        );
    }

    @Test
    @Transactional
    void fullUpdateAseguradoraWithPatch() throws Exception {
        // Initialize the database
        insertedAseguradora = aseguradoraRepository.saveAndFlush(aseguradora);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the aseguradora using partial update
        Aseguradora partialUpdatedAseguradora = new Aseguradora();
        partialUpdatedAseguradora.setId(aseguradora.getId());

        partialUpdatedAseguradora
            .nombre(UPDATED_NOMBRE)
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restAseguradoraMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAseguradora.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAseguradora))
            )
            .andExpect(status().isOk());

        // Validate the Aseguradora in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAseguradoraUpdatableFieldsEquals(partialUpdatedAseguradora, getPersistedAseguradora(partialUpdatedAseguradora));
    }

    @Test
    @Transactional
    void patchNonExistingAseguradora() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        aseguradora.setId(longCount.incrementAndGet());

        // Create the Aseguradora
        AseguradoraDTO aseguradoraDTO = aseguradoraMapper.toDto(aseguradora);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAseguradoraMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, aseguradoraDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(aseguradoraDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Aseguradora in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAseguradora() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        aseguradora.setId(longCount.incrementAndGet());

        // Create the Aseguradora
        AseguradoraDTO aseguradoraDTO = aseguradoraMapper.toDto(aseguradora);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAseguradoraMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(aseguradoraDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Aseguradora in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAseguradora() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        aseguradora.setId(longCount.incrementAndGet());

        // Create the Aseguradora
        AseguradoraDTO aseguradoraDTO = aseguradoraMapper.toDto(aseguradora);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAseguradoraMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(aseguradoraDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Aseguradora in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAseguradora() throws Exception {
        // Initialize the database
        insertedAseguradora = aseguradoraRepository.saveAndFlush(aseguradora);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the aseguradora
        restAseguradoraMockMvc
            .perform(delete(ENTITY_API_URL_ID, aseguradora.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return aseguradoraRepository.count();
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

    protected Aseguradora getPersistedAseguradora(Aseguradora aseguradora) {
        return aseguradoraRepository.findById(aseguradora.getId()).orElseThrow();
    }

    protected void assertPersistedAseguradoraToMatchAllProperties(Aseguradora expectedAseguradora) {
        assertAseguradoraAllPropertiesEquals(expectedAseguradora, getPersistedAseguradora(expectedAseguradora));
    }

    protected void assertPersistedAseguradoraToMatchUpdatableProperties(Aseguradora expectedAseguradora) {
        assertAseguradoraAllUpdatablePropertiesEquals(expectedAseguradora, getPersistedAseguradora(expectedAseguradora));
    }
}
