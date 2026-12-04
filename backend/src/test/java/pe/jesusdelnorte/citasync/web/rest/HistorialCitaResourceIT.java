package pe.jesusdelnorte.citasync.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static pe.jesusdelnorte.citasync.domain.HistorialCitaAsserts.*;
import static pe.jesusdelnorte.citasync.web.rest.TestUtil.createUpdateProxyForBean;

import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.IntegrationTest;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.domain.HistorialCita;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;
import pe.jesusdelnorte.citasync.repository.HistorialCitaRepository;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.service.HistorialCitaService;
import pe.jesusdelnorte.citasync.service.dto.HistorialCitaDTO;
import pe.jesusdelnorte.citasync.service.mapper.HistorialCitaMapper;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link HistorialCitaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser(authorities = AuthoritiesConstants.ADMIN)
class HistorialCitaResourceIT {

    private static final EstadoCita DEFAULT_ESTADO_ANTERIOR = EstadoCita.SOLICITADA;
    private static final EstadoCita UPDATED_ESTADO_ANTERIOR = EstadoCita.CONFIRMADA;

    private static final EstadoCita DEFAULT_ESTADO_NUEVO = EstadoCita.SOLICITADA;
    private static final EstadoCita UPDATED_ESTADO_NUEVO = EstadoCita.CONFIRMADA;

    private static final String DEFAULT_OBSERVACION = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVACION = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_CREACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_CREACION = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_ACTUALIZACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_ACTUALIZACION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/admin/historial-citas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private HistorialCitaRepository historialCitaRepository;

    @Mock
    private HistorialCitaRepository historialCitaRepositoryMock;

    @Autowired
    private HistorialCitaMapper historialCitaMapper;

    @Mock
    private HistorialCitaService historialCitaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restHistorialCitaMockMvc;

    private HistorialCita historialCita;

    private HistorialCita insertedHistorialCita;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HistorialCita createEntity(EntityManager em) {
        HistorialCita historialCita = new HistorialCita()
            .estadoAnterior(DEFAULT_ESTADO_ANTERIOR)
            .estadoNuevo(DEFAULT_ESTADO_NUEVO)
            .observacion(DEFAULT_OBSERVACION)
            .fechaCreacion(DEFAULT_FECHA_CREACION)
            .usuarioCreacion(DEFAULT_USUARIO_CREACION)
            .fechaActualizacion(DEFAULT_FECHA_ACTUALIZACION)
            .usuarioActualizacion(DEFAULT_USUARIO_ACTUALIZACION);
        // Add required entity
        CitaMedica citaMedica;
        if (TestUtil.findAll(em, CitaMedica.class).isEmpty()) {
            citaMedica = CitaMedicaResourceIT.createEntity(em);
            em.persist(citaMedica);
            em.flush();
        } else {
            citaMedica = TestUtil.findAll(em, CitaMedica.class).getFirst();
        }
        historialCita.setCita(citaMedica);
        return historialCita;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HistorialCita createUpdatedEntity(EntityManager em) {
        HistorialCita updatedHistorialCita = new HistorialCita()
            .estadoAnterior(UPDATED_ESTADO_ANTERIOR)
            .estadoNuevo(UPDATED_ESTADO_NUEVO)
            .observacion(UPDATED_OBSERVACION)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        // Add required entity
        CitaMedica citaMedica;
        if (TestUtil.findAll(em, CitaMedica.class).isEmpty()) {
            citaMedica = CitaMedicaResourceIT.createUpdatedEntity(em);
            em.persist(citaMedica);
            em.flush();
        } else {
            citaMedica = TestUtil.findAll(em, CitaMedica.class).getFirst();
        }
        updatedHistorialCita.setCita(citaMedica);
        return updatedHistorialCita;
    }

    @BeforeEach
    void initTest() {
        historialCita = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedHistorialCita != null) {
            historialCitaRepository.delete(insertedHistorialCita);
            insertedHistorialCita = null;
        }
    }

    @Test
    @Transactional
    void createHistorialCita() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the HistorialCita
        HistorialCitaDTO historialCitaDTO = historialCitaMapper.toDto(historialCita);
        var returnedHistorialCitaDTO = om.readValue(
            restHistorialCitaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historialCitaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            HistorialCitaDTO.class
        );

        // Validate the HistorialCita in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedHistorialCita = historialCitaMapper.toEntity(returnedHistorialCitaDTO);
        assertHistorialCitaUpdatableFieldsEquals(returnedHistorialCita, getPersistedHistorialCita(returnedHistorialCita));

        insertedHistorialCita = returnedHistorialCita;
    }

    @Test
    @Transactional
    void createHistorialCitaWithExistingId() throws Exception {
        // Create the HistorialCita with an existing ID
        historialCita.setId(1L);
        HistorialCitaDTO historialCitaDTO = historialCitaMapper.toDto(historialCita);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restHistorialCitaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historialCitaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the HistorialCita in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkEstadoNuevoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        historialCita.setEstadoNuevo(null);

        // Create the HistorialCita, which fails.
        HistorialCitaDTO historialCitaDTO = historialCitaMapper.toDto(historialCita);

        restHistorialCitaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historialCitaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllHistorialCitas() throws Exception {
        // Initialize the database
        insertedHistorialCita = historialCitaRepository.saveAndFlush(historialCita);

        // Get all the historialCitaList
        restHistorialCitaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(historialCita.getId().intValue())))
            .andExpect(jsonPath("$.[*].estadoAnterior").value(hasItem(TestUtil.jsonEnum(DEFAULT_ESTADO_ANTERIOR))))
            .andExpect(jsonPath("$.[*].estadoNuevo").value(hasItem(TestUtil.jsonEnum(DEFAULT_ESTADO_NUEVO))))
            .andExpect(jsonPath("$.[*].observacion").value(hasItem(DEFAULT_OBSERVACION)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHistorialCitasWithEagerRelationshipsIsEnabled() throws Exception {
        when(historialCitaServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restHistorialCitaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(historialCitaServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHistorialCitasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(historialCitaServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restHistorialCitaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(historialCitaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getHistorialCita() throws Exception {
        // Initialize the database
        insertedHistorialCita = historialCitaRepository.saveAndFlush(historialCita);

        // Get the historialCita
        restHistorialCitaMockMvc
            .perform(get(ENTITY_API_URL_ID, historialCita.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(historialCita.getId().intValue()))
            .andExpect(jsonPath("$.estadoAnterior").value(TestUtil.jsonEnum(DEFAULT_ESTADO_ANTERIOR)))
            .andExpect(jsonPath("$.estadoNuevo").value(TestUtil.jsonEnum(DEFAULT_ESTADO_NUEVO)))
            .andExpect(jsonPath("$.observacion").value(DEFAULT_OBSERVACION));
    }

    @Test
    @Transactional
    void getNonExistingHistorialCita() throws Exception {
        // Get the historialCita
        restHistorialCitaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingHistorialCita() throws Exception {
        // Initialize the database
        insertedHistorialCita = historialCitaRepository.saveAndFlush(historialCita);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the historialCita
        HistorialCita updatedHistorialCita = historialCitaRepository.findById(historialCita.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedHistorialCita are not directly saved in db
        em.detach(updatedHistorialCita);
        updatedHistorialCita
            .estadoAnterior(UPDATED_ESTADO_ANTERIOR)
            .estadoNuevo(UPDATED_ESTADO_NUEVO)
            .observacion(UPDATED_OBSERVACION)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        HistorialCitaDTO historialCitaDTO = historialCitaMapper.toDto(updatedHistorialCita);

        restHistorialCitaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, historialCitaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(historialCitaDTO))
            )
            .andExpect(status().isOk());

        // Validate the HistorialCita in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedHistorialCitaToMatchAllProperties(updatedHistorialCita);
    }

    @Test
    @Transactional
    void putNonExistingHistorialCita() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historialCita.setId(longCount.incrementAndGet());

        // Create the HistorialCita
        HistorialCitaDTO historialCitaDTO = historialCitaMapper.toDto(historialCita);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHistorialCitaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, historialCitaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(historialCitaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HistorialCita in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchHistorialCita() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historialCita.setId(longCount.incrementAndGet());

        // Create the HistorialCita
        HistorialCitaDTO historialCitaDTO = historialCitaMapper.toDto(historialCita);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHistorialCitaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(historialCitaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HistorialCita in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamHistorialCita() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historialCita.setId(longCount.incrementAndGet());

        // Create the HistorialCita
        HistorialCitaDTO historialCitaDTO = historialCitaMapper.toDto(historialCita);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHistorialCitaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(historialCitaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HistorialCita in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateHistorialCitaWithPatch() throws Exception {
        // Initialize the database
        insertedHistorialCita = historialCitaRepository.saveAndFlush(historialCita);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the historialCita using partial update
        HistorialCita partialUpdatedHistorialCita = new HistorialCita();
        partialUpdatedHistorialCita.setId(historialCita.getId());

        partialUpdatedHistorialCita
            .estadoAnterior(UPDATED_ESTADO_ANTERIOR)
            .estadoNuevo(UPDATED_ESTADO_NUEVO)
            .observacion(UPDATED_OBSERVACION)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION);

        restHistorialCitaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHistorialCita.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHistorialCita))
            )
            .andExpect(status().isOk());

        // Validate the HistorialCita in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHistorialCitaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedHistorialCita, historialCita),
            getPersistedHistorialCita(historialCita)
        );
    }

    @Test
    @Transactional
    void fullUpdateHistorialCitaWithPatch() throws Exception {
        // Initialize the database
        insertedHistorialCita = historialCitaRepository.saveAndFlush(historialCita);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the historialCita using partial update
        HistorialCita partialUpdatedHistorialCita = new HistorialCita();
        partialUpdatedHistorialCita.setId(historialCita.getId());

        partialUpdatedHistorialCita
            .estadoAnterior(UPDATED_ESTADO_ANTERIOR)
            .estadoNuevo(UPDATED_ESTADO_NUEVO)
            .observacion(UPDATED_OBSERVACION)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restHistorialCitaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHistorialCita.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHistorialCita))
            )
            .andExpect(status().isOk());

        // Validate the HistorialCita in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHistorialCitaUpdatableFieldsEquals(partialUpdatedHistorialCita, getPersistedHistorialCita(partialUpdatedHistorialCita));
    }

    @Test
    @Transactional
    void patchNonExistingHistorialCita() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historialCita.setId(longCount.incrementAndGet());

        // Create the HistorialCita
        HistorialCitaDTO historialCitaDTO = historialCitaMapper.toDto(historialCita);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHistorialCitaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, historialCitaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(historialCitaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HistorialCita in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchHistorialCita() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historialCita.setId(longCount.incrementAndGet());

        // Create the HistorialCita
        HistorialCitaDTO historialCitaDTO = historialCitaMapper.toDto(historialCita);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHistorialCitaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(historialCitaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HistorialCita in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamHistorialCita() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historialCita.setId(longCount.incrementAndGet());

        // Create the HistorialCita
        HistorialCitaDTO historialCitaDTO = historialCitaMapper.toDto(historialCita);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHistorialCitaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(historialCitaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HistorialCita in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteHistorialCita() throws Exception {
        // Initialize the database
        insertedHistorialCita = historialCitaRepository.saveAndFlush(historialCita);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the historialCita
        restHistorialCitaMockMvc
            .perform(delete(ENTITY_API_URL_ID, historialCita.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return historialCitaRepository.count();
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

    protected HistorialCita getPersistedHistorialCita(HistorialCita historialCita) {
        return historialCitaRepository.findById(historialCita.getId()).orElseThrow();
    }

    protected void assertPersistedHistorialCitaToMatchAllProperties(HistorialCita expectedHistorialCita) {
        assertHistorialCitaAllPropertiesEquals(expectedHistorialCita, getPersistedHistorialCita(expectedHistorialCita));
    }

    protected void assertPersistedHistorialCitaToMatchUpdatableProperties(HistorialCita expectedHistorialCita) {
        assertHistorialCitaAllUpdatablePropertiesEquals(expectedHistorialCita, getPersistedHistorialCita(expectedHistorialCita));
    }
}
