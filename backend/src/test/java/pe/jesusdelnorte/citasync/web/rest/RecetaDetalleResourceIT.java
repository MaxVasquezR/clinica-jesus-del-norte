package pe.jesusdelnorte.citasync.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static pe.jesusdelnorte.citasync.domain.RecetaDetalleAsserts.*;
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
import pe.jesusdelnorte.citasync.domain.AtencionMedica;
import pe.jesusdelnorte.citasync.domain.RecetaDetalle;
import pe.jesusdelnorte.citasync.repository.RecetaDetalleRepository;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.service.dto.RecetaDetalleDTO;
import pe.jesusdelnorte.citasync.service.mapper.RecetaDetalleMapper;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link RecetaDetalleResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = AuthoritiesConstants.ADMIN)
class RecetaDetalleResourceIT {

    private static final String DEFAULT_MEDICAMENTO = "AAAAAAAAAA";
    private static final String UPDATED_MEDICAMENTO = "BBBBBBBBBB";

    private static final String DEFAULT_DOSIS = "AAAAAAAAAA";
    private static final String UPDATED_DOSIS = "BBBBBBBBBB";

    private static final String DEFAULT_FRECUENCIA = "AAAAAAAAAA";
    private static final String UPDATED_FRECUENCIA = "BBBBBBBBBB";

    private static final Integer DEFAULT_DURACION_DIAS = 1;
    private static final Integer UPDATED_DURACION_DIAS = 2;

    private static final String DEFAULT_INDICACIONES = "AAAAAAAAAA";
    private static final String UPDATED_INDICACIONES = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_CREACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_CREACION = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_ACTUALIZACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_ACTUALIZACION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/admin/receta-detalles";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private RecetaDetalleRepository recetaDetalleRepository;

    @Autowired
    private RecetaDetalleMapper recetaDetalleMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRecetaDetalleMockMvc;

    private RecetaDetalle recetaDetalle;

    private RecetaDetalle insertedRecetaDetalle;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RecetaDetalle createEntity(EntityManager em) {
        RecetaDetalle recetaDetalle = new RecetaDetalle()
            .medicamento(DEFAULT_MEDICAMENTO)
            .dosis(DEFAULT_DOSIS)
            .frecuencia(DEFAULT_FRECUENCIA)
            .duracionDias(DEFAULT_DURACION_DIAS)
            .indicaciones(DEFAULT_INDICACIONES)
            .fechaCreacion(DEFAULT_FECHA_CREACION)
            .usuarioCreacion(DEFAULT_USUARIO_CREACION)
            .fechaActualizacion(DEFAULT_FECHA_ACTUALIZACION)
            .usuarioActualizacion(DEFAULT_USUARIO_ACTUALIZACION);
        // Add required entity
        AtencionMedica atencionMedica;
        if (TestUtil.findAll(em, AtencionMedica.class).isEmpty()) {
            atencionMedica = AtencionMedicaResourceIT.createEntity(em);
            em.persist(atencionMedica);
            em.flush();
        } else {
            atencionMedica = TestUtil.findAll(em, AtencionMedica.class).getFirst();
        }
        recetaDetalle.setAtencion(atencionMedica);
        return recetaDetalle;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RecetaDetalle createUpdatedEntity(EntityManager em) {
        RecetaDetalle updatedRecetaDetalle = new RecetaDetalle()
            .medicamento(UPDATED_MEDICAMENTO)
            .dosis(UPDATED_DOSIS)
            .frecuencia(UPDATED_FRECUENCIA)
            .duracionDias(UPDATED_DURACION_DIAS)
            .indicaciones(UPDATED_INDICACIONES)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        // Add required entity
        AtencionMedica atencionMedica;
        if (TestUtil.findAll(em, AtencionMedica.class).isEmpty()) {
            atencionMedica = AtencionMedicaResourceIT.createUpdatedEntity(em);
            em.persist(atencionMedica);
            em.flush();
        } else {
            atencionMedica = TestUtil.findAll(em, AtencionMedica.class).getFirst();
        }
        updatedRecetaDetalle.setAtencion(atencionMedica);
        return updatedRecetaDetalle;
    }

    @BeforeEach
    void initTest() {
        recetaDetalle = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedRecetaDetalle != null) {
            recetaDetalleRepository.delete(insertedRecetaDetalle);
            insertedRecetaDetalle = null;
        }
    }

    @Test
    @Transactional
    void createRecetaDetalle() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the RecetaDetalle
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(recetaDetalle);
        var returnedRecetaDetalleDTO = om.readValue(
            restRecetaDetalleMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recetaDetalleDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            RecetaDetalleDTO.class
        );

        // Validate the RecetaDetalle in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedRecetaDetalle = recetaDetalleMapper.toEntity(returnedRecetaDetalleDTO);
        assertRecetaDetalleUpdatableFieldsEquals(returnedRecetaDetalle, getPersistedRecetaDetalle(returnedRecetaDetalle));

        insertedRecetaDetalle = returnedRecetaDetalle;
    }

    @Test
    @Transactional
    void createRecetaDetalleWithExistingId() throws Exception {
        // Create the RecetaDetalle with an existing ID
        recetaDetalle.setId(1L);
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(recetaDetalle);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRecetaDetalleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recetaDetalleDTO)))
            .andExpect(status().isBadRequest());

        // Validate the RecetaDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkMedicamentoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        recetaDetalle.setMedicamento(null);

        // Create the RecetaDetalle, which fails.
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(recetaDetalle);

        restRecetaDetalleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recetaDetalleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDosisIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        recetaDetalle.setDosis(null);

        // Create the RecetaDetalle, which fails.
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(recetaDetalle);

        restRecetaDetalleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recetaDetalleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFrecuenciaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        recetaDetalle.setFrecuencia(null);

        // Create the RecetaDetalle, which fails.
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(recetaDetalle);

        restRecetaDetalleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recetaDetalleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDuracionDiasIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        recetaDetalle.setDuracionDias(null);

        // Create the RecetaDetalle, which fails.
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(recetaDetalle);

        restRecetaDetalleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recetaDetalleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRecetaDetalles() throws Exception {
        // Initialize the database
        insertedRecetaDetalle = recetaDetalleRepository.saveAndFlush(recetaDetalle);

        // Get all the recetaDetalleList
        restRecetaDetalleMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(recetaDetalle.getId().intValue())))
            .andExpect(jsonPath("$.[*].medicamento").value(hasItem(DEFAULT_MEDICAMENTO)))
            .andExpect(jsonPath("$.[*].dosis").value(hasItem(DEFAULT_DOSIS)))
            .andExpect(jsonPath("$.[*].frecuencia").value(hasItem(DEFAULT_FRECUENCIA)))
            .andExpect(jsonPath("$.[*].duracionDias").value(hasItem(DEFAULT_DURACION_DIAS)))
            .andExpect(jsonPath("$.[*].indicaciones").value(hasItem(DEFAULT_INDICACIONES)));
    }

    @Test
    @Transactional
    void getRecetaDetalle() throws Exception {
        // Initialize the database
        insertedRecetaDetalle = recetaDetalleRepository.saveAndFlush(recetaDetalle);

        // Get the recetaDetalle
        restRecetaDetalleMockMvc
            .perform(get(ENTITY_API_URL_ID, recetaDetalle.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(recetaDetalle.getId().intValue()))
            .andExpect(jsonPath("$.medicamento").value(DEFAULT_MEDICAMENTO))
            .andExpect(jsonPath("$.dosis").value(DEFAULT_DOSIS))
            .andExpect(jsonPath("$.frecuencia").value(DEFAULT_FRECUENCIA))
            .andExpect(jsonPath("$.duracionDias").value(DEFAULT_DURACION_DIAS))
            .andExpect(jsonPath("$.indicaciones").value(DEFAULT_INDICACIONES));
    }

    @Test
    @Transactional
    void getNonExistingRecetaDetalle() throws Exception {
        // Get the recetaDetalle
        restRecetaDetalleMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRecetaDetalle() throws Exception {
        // Initialize the database
        insertedRecetaDetalle = recetaDetalleRepository.saveAndFlush(recetaDetalle);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the recetaDetalle
        RecetaDetalle updatedRecetaDetalle = recetaDetalleRepository.findById(recetaDetalle.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedRecetaDetalle are not directly saved in db
        em.detach(updatedRecetaDetalle);
        updatedRecetaDetalle
            .medicamento(UPDATED_MEDICAMENTO)
            .dosis(UPDATED_DOSIS)
            .frecuencia(UPDATED_FRECUENCIA)
            .duracionDias(UPDATED_DURACION_DIAS)
            .indicaciones(UPDATED_INDICACIONES)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(updatedRecetaDetalle);

        restRecetaDetalleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, recetaDetalleDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(recetaDetalleDTO))
            )
            .andExpect(status().isOk());

        // Validate the RecetaDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedRecetaDetalleToMatchAllProperties(updatedRecetaDetalle);
    }

    @Test
    @Transactional
    void putNonExistingRecetaDetalle() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        recetaDetalle.setId(longCount.incrementAndGet());

        // Create the RecetaDetalle
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(recetaDetalle);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRecetaDetalleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, recetaDetalleDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(recetaDetalleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecetaDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRecetaDetalle() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        recetaDetalle.setId(longCount.incrementAndGet());

        // Create the RecetaDetalle
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(recetaDetalle);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecetaDetalleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(recetaDetalleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecetaDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRecetaDetalle() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        recetaDetalle.setId(longCount.incrementAndGet());

        // Create the RecetaDetalle
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(recetaDetalle);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecetaDetalleMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recetaDetalleDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RecetaDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRecetaDetalleWithPatch() throws Exception {
        // Initialize the database
        insertedRecetaDetalle = recetaDetalleRepository.saveAndFlush(recetaDetalle);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the recetaDetalle using partial update
        RecetaDetalle partialUpdatedRecetaDetalle = new RecetaDetalle();
        partialUpdatedRecetaDetalle.setId(recetaDetalle.getId());

        partialUpdatedRecetaDetalle
            .frecuencia(UPDATED_FRECUENCIA)
            .duracionDias(UPDATED_DURACION_DIAS)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restRecetaDetalleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRecetaDetalle.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRecetaDetalle))
            )
            .andExpect(status().isOk());

        // Validate the RecetaDetalle in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRecetaDetalleUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedRecetaDetalle, recetaDetalle),
            getPersistedRecetaDetalle(recetaDetalle)
        );
    }

    @Test
    @Transactional
    void fullUpdateRecetaDetalleWithPatch() throws Exception {
        // Initialize the database
        insertedRecetaDetalle = recetaDetalleRepository.saveAndFlush(recetaDetalle);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the recetaDetalle using partial update
        RecetaDetalle partialUpdatedRecetaDetalle = new RecetaDetalle();
        partialUpdatedRecetaDetalle.setId(recetaDetalle.getId());

        partialUpdatedRecetaDetalle
            .medicamento(UPDATED_MEDICAMENTO)
            .dosis(UPDATED_DOSIS)
            .frecuencia(UPDATED_FRECUENCIA)
            .duracionDias(UPDATED_DURACION_DIAS)
            .indicaciones(UPDATED_INDICACIONES)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restRecetaDetalleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRecetaDetalle.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRecetaDetalle))
            )
            .andExpect(status().isOk());

        // Validate the RecetaDetalle in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRecetaDetalleUpdatableFieldsEquals(partialUpdatedRecetaDetalle, getPersistedRecetaDetalle(partialUpdatedRecetaDetalle));
    }

    @Test
    @Transactional
    void patchNonExistingRecetaDetalle() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        recetaDetalle.setId(longCount.incrementAndGet());

        // Create the RecetaDetalle
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(recetaDetalle);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRecetaDetalleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, recetaDetalleDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(recetaDetalleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecetaDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRecetaDetalle() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        recetaDetalle.setId(longCount.incrementAndGet());

        // Create the RecetaDetalle
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(recetaDetalle);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecetaDetalleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(recetaDetalleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecetaDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRecetaDetalle() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        recetaDetalle.setId(longCount.incrementAndGet());

        // Create the RecetaDetalle
        RecetaDetalleDTO recetaDetalleDTO = recetaDetalleMapper.toDto(recetaDetalle);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecetaDetalleMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(recetaDetalleDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RecetaDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRecetaDetalle() throws Exception {
        // Initialize the database
        insertedRecetaDetalle = recetaDetalleRepository.saveAndFlush(recetaDetalle);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the recetaDetalle
        restRecetaDetalleMockMvc
            .perform(delete(ENTITY_API_URL_ID, recetaDetalle.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return recetaDetalleRepository.count();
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

    protected RecetaDetalle getPersistedRecetaDetalle(RecetaDetalle recetaDetalle) {
        return recetaDetalleRepository.findById(recetaDetalle.getId()).orElseThrow();
    }

    protected void assertPersistedRecetaDetalleToMatchAllProperties(RecetaDetalle expectedRecetaDetalle) {
        assertRecetaDetalleAllPropertiesEquals(expectedRecetaDetalle, getPersistedRecetaDetalle(expectedRecetaDetalle));
    }

    protected void assertPersistedRecetaDetalleToMatchUpdatableProperties(RecetaDetalle expectedRecetaDetalle) {
        assertRecetaDetalleAllUpdatablePropertiesEquals(expectedRecetaDetalle, getPersistedRecetaDetalle(expectedRecetaDetalle));
    }
}
