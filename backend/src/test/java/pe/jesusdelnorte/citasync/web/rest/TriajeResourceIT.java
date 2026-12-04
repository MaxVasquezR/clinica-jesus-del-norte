package pe.jesusdelnorte.citasync.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static pe.jesusdelnorte.citasync.domain.TriajeAsserts.*;
import static pe.jesusdelnorte.citasync.web.rest.TestUtil.createUpdateProxyForBean;
import static pe.jesusdelnorte.citasync.web.rest.TestUtil.sameNumber;

import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
import pe.jesusdelnorte.citasync.domain.Triaje;
import pe.jesusdelnorte.citasync.domain.enumeration.PrioridadTriaje;
import pe.jesusdelnorte.citasync.repository.TriajeRepository;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.service.TriajeService;
import pe.jesusdelnorte.citasync.service.dto.TriajeDTO;
import pe.jesusdelnorte.citasync.service.mapper.TriajeMapper;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link TriajeResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser(authorities = AuthoritiesConstants.ADMIN)
class TriajeResourceIT {

    private static final Instant DEFAULT_FECHA_HORA_TRIAJE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_HORA_TRIAJE = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_SINTOMAS = "AAAAAAAAAA";
    private static final String UPDATED_SINTOMAS = "BBBBBBBBBB";

    private static final String DEFAULT_PRESION_ARTERIAL = "917/55";
    private static final String UPDATED_PRESION_ARTERIAL = "90/12";

    private static final Integer DEFAULT_FRECUENCIA_CARDIACA = 30;
    private static final Integer UPDATED_FRECUENCIA_CARDIACA = 31;

    private static final Integer DEFAULT_FRECUENCIA_RESPIRATORIA = 5;
    private static final Integer UPDATED_FRECUENCIA_RESPIRATORIA = 6;

    private static final Integer DEFAULT_SATURACION_OXIGENO = 0;
    private static final Integer UPDATED_SATURACION_OXIGENO = 1;

    private static final BigDecimal DEFAULT_TEMPERATURA = new BigDecimal(30);
    private static final BigDecimal UPDATED_TEMPERATURA = new BigDecimal(31);

    private static final BigDecimal DEFAULT_PESO_KG = new BigDecimal(1);
    private static final BigDecimal UPDATED_PESO_KG = new BigDecimal(2);

    private static final BigDecimal DEFAULT_TALLA_CM = new BigDecimal(30);
    private static final BigDecimal UPDATED_TALLA_CM = new BigDecimal(31);

    private static final PrioridadTriaje DEFAULT_PRIORIDAD = PrioridadTriaje.BAJA;
    private static final PrioridadTriaje UPDATED_PRIORIDAD = PrioridadTriaje.MEDIA;

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_CREACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_CREACION = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_ACTUALIZACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_ACTUALIZACION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/admin/triajes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TriajeRepository triajeRepository;

    @Mock
    private TriajeRepository triajeRepositoryMock;

    @Autowired
    private TriajeMapper triajeMapper;

    @Mock
    private TriajeService triajeServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTriajeMockMvc;

    private Triaje triaje;

    private Triaje insertedTriaje;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Triaje createEntity(EntityManager em) {
        Triaje triaje = new Triaje()
            .fechaHoraTriaje(DEFAULT_FECHA_HORA_TRIAJE)
            .sintomas(DEFAULT_SINTOMAS)
            .presionArterial(DEFAULT_PRESION_ARTERIAL)
            .frecuenciaCardiaca(DEFAULT_FRECUENCIA_CARDIACA)
            .frecuenciaRespiratoria(DEFAULT_FRECUENCIA_RESPIRATORIA)
            .saturacionOxigeno(DEFAULT_SATURACION_OXIGENO)
            .temperatura(DEFAULT_TEMPERATURA)
            .pesoKg(DEFAULT_PESO_KG)
            .tallaCm(DEFAULT_TALLA_CM)
            .prioridad(DEFAULT_PRIORIDAD)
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
        triaje.setCita(citaMedica);
        return triaje;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Triaje createUpdatedEntity(EntityManager em) {
        Triaje updatedTriaje = new Triaje()
            .fechaHoraTriaje(UPDATED_FECHA_HORA_TRIAJE)
            .sintomas(UPDATED_SINTOMAS)
            .presionArterial(UPDATED_PRESION_ARTERIAL)
            .frecuenciaCardiaca(UPDATED_FRECUENCIA_CARDIACA)
            .frecuenciaRespiratoria(UPDATED_FRECUENCIA_RESPIRATORIA)
            .saturacionOxigeno(UPDATED_SATURACION_OXIGENO)
            .temperatura(UPDATED_TEMPERATURA)
            .pesoKg(UPDATED_PESO_KG)
            .tallaCm(UPDATED_TALLA_CM)
            .prioridad(UPDATED_PRIORIDAD)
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
        updatedTriaje.setCita(citaMedica);
        return updatedTriaje;
    }

    @BeforeEach
    void initTest() {
        triaje = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedTriaje != null) {
            triajeRepository.delete(insertedTriaje);
            insertedTriaje = null;
        }
    }

    @Test
    @Transactional
    void createTriaje() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Triaje
        TriajeDTO triajeDTO = triajeMapper.toDto(triaje);
        var returnedTriajeDTO = om.readValue(
            restTriajeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(triajeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TriajeDTO.class
        );

        // Validate the Triaje in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTriaje = triajeMapper.toEntity(returnedTriajeDTO);
        assertTriajeUpdatableFieldsEquals(returnedTriaje, getPersistedTriaje(returnedTriaje));

        insertedTriaje = returnedTriaje;
    }

    @Test
    @Transactional
    void createTriajeWithExistingId() throws Exception {
        // Create the Triaje with an existing ID
        triaje.setId(1L);
        TriajeDTO triajeDTO = triajeMapper.toDto(triaje);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTriajeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(triajeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Triaje in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFechaHoraTriajeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        triaje.setFechaHoraTriaje(null);

        // Create the Triaje, which fails.
        TriajeDTO triajeDTO = triajeMapper.toDto(triaje);

        restTriajeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(triajeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPrioridadIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        triaje.setPrioridad(null);

        // Create the Triaje, which fails.
        TriajeDTO triajeDTO = triajeMapper.toDto(triaje);

        restTriajeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(triajeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTriajes() throws Exception {
        // Initialize the database
        insertedTriaje = triajeRepository.saveAndFlush(triaje);

        // Get all the triajeList
        restTriajeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(triaje.getId().intValue())))
            .andExpect(jsonPath("$.[*].fechaHoraTriaje").value(hasItem(DEFAULT_FECHA_HORA_TRIAJE.toString())))
            .andExpect(jsonPath("$.[*].sintomas").value(hasItem(DEFAULT_SINTOMAS)))
            .andExpect(jsonPath("$.[*].presionArterial").value(hasItem(DEFAULT_PRESION_ARTERIAL)))
            .andExpect(jsonPath("$.[*].frecuenciaCardiaca").value(hasItem(DEFAULT_FRECUENCIA_CARDIACA)))
            .andExpect(jsonPath("$.[*].frecuenciaRespiratoria").value(hasItem(DEFAULT_FRECUENCIA_RESPIRATORIA)))
            .andExpect(jsonPath("$.[*].saturacionOxigeno").value(hasItem(DEFAULT_SATURACION_OXIGENO)))
            .andExpect(jsonPath("$.[*].temperatura").value(hasItem(sameNumber(DEFAULT_TEMPERATURA))))
            .andExpect(jsonPath("$.[*].pesoKg").value(hasItem(sameNumber(DEFAULT_PESO_KG))))
            .andExpect(jsonPath("$.[*].tallaCm").value(hasItem(sameNumber(DEFAULT_TALLA_CM))))
            .andExpect(jsonPath("$.[*].prioridad").value(hasItem(TestUtil.jsonEnum(DEFAULT_PRIORIDAD))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTriajesWithEagerRelationshipsIsEnabled() throws Exception {
        when(triajeServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTriajeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(triajeServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTriajesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(triajeServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTriajeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(triajeRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTriaje() throws Exception {
        // Initialize the database
        insertedTriaje = triajeRepository.saveAndFlush(triaje);

        // Get the triaje
        restTriajeMockMvc
            .perform(get(ENTITY_API_URL_ID, triaje.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(triaje.getId().intValue()))
            .andExpect(jsonPath("$.fechaHoraTriaje").value(DEFAULT_FECHA_HORA_TRIAJE.toString()))
            .andExpect(jsonPath("$.sintomas").value(DEFAULT_SINTOMAS))
            .andExpect(jsonPath("$.presionArterial").value(DEFAULT_PRESION_ARTERIAL))
            .andExpect(jsonPath("$.frecuenciaCardiaca").value(DEFAULT_FRECUENCIA_CARDIACA))
            .andExpect(jsonPath("$.frecuenciaRespiratoria").value(DEFAULT_FRECUENCIA_RESPIRATORIA))
            .andExpect(jsonPath("$.saturacionOxigeno").value(DEFAULT_SATURACION_OXIGENO))
            .andExpect(jsonPath("$.temperatura").value(sameNumber(DEFAULT_TEMPERATURA)))
            .andExpect(jsonPath("$.pesoKg").value(sameNumber(DEFAULT_PESO_KG)))
            .andExpect(jsonPath("$.tallaCm").value(sameNumber(DEFAULT_TALLA_CM)))
            .andExpect(jsonPath("$.prioridad").value(TestUtil.jsonEnum(DEFAULT_PRIORIDAD)));
    }

    @Test
    @Transactional
    void getNonExistingTriaje() throws Exception {
        // Get the triaje
        restTriajeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTriaje() throws Exception {
        // Initialize the database
        insertedTriaje = triajeRepository.saveAndFlush(triaje);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the triaje
        Triaje updatedTriaje = triajeRepository.findById(triaje.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTriaje are not directly saved in db
        em.detach(updatedTriaje);
        updatedTriaje
            .fechaHoraTriaje(UPDATED_FECHA_HORA_TRIAJE)
            .sintomas(UPDATED_SINTOMAS)
            .presionArterial(UPDATED_PRESION_ARTERIAL)
            .frecuenciaCardiaca(UPDATED_FRECUENCIA_CARDIACA)
            .frecuenciaRespiratoria(UPDATED_FRECUENCIA_RESPIRATORIA)
            .saturacionOxigeno(UPDATED_SATURACION_OXIGENO)
            .temperatura(UPDATED_TEMPERATURA)
            .pesoKg(UPDATED_PESO_KG)
            .tallaCm(UPDATED_TALLA_CM)
            .prioridad(UPDATED_PRIORIDAD)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        TriajeDTO triajeDTO = triajeMapper.toDto(updatedTriaje);

        restTriajeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, triajeDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(triajeDTO))
            )
            .andExpect(status().isOk());

        // Validate the Triaje in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTriajeToMatchAllProperties(updatedTriaje);
    }

    @Test
    @Transactional
    void putNonExistingTriaje() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        triaje.setId(longCount.incrementAndGet());

        // Create the Triaje
        TriajeDTO triajeDTO = triajeMapper.toDto(triaje);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTriajeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, triajeDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(triajeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Triaje in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTriaje() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        triaje.setId(longCount.incrementAndGet());

        // Create the Triaje
        TriajeDTO triajeDTO = triajeMapper.toDto(triaje);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTriajeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(triajeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Triaje in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTriaje() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        triaje.setId(longCount.incrementAndGet());

        // Create the Triaje
        TriajeDTO triajeDTO = triajeMapper.toDto(triaje);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTriajeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(triajeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Triaje in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTriajeWithPatch() throws Exception {
        // Initialize the database
        insertedTriaje = triajeRepository.saveAndFlush(triaje);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the triaje using partial update
        Triaje partialUpdatedTriaje = new Triaje();
        partialUpdatedTriaje.setId(triaje.getId());

        partialUpdatedTriaje
            .frecuenciaCardiaca(UPDATED_FRECUENCIA_CARDIACA)
            .tallaCm(UPDATED_TALLA_CM)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restTriajeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTriaje.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTriaje))
            )
            .andExpect(status().isOk());

        // Validate the Triaje in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTriajeUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedTriaje, triaje), getPersistedTriaje(triaje));
    }

    @Test
    @Transactional
    void fullUpdateTriajeWithPatch() throws Exception {
        // Initialize the database
        insertedTriaje = triajeRepository.saveAndFlush(triaje);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the triaje using partial update
        Triaje partialUpdatedTriaje = new Triaje();
        partialUpdatedTriaje.setId(triaje.getId());

        partialUpdatedTriaje
            .fechaHoraTriaje(UPDATED_FECHA_HORA_TRIAJE)
            .sintomas(UPDATED_SINTOMAS)
            .presionArterial(UPDATED_PRESION_ARTERIAL)
            .frecuenciaCardiaca(UPDATED_FRECUENCIA_CARDIACA)
            .frecuenciaRespiratoria(UPDATED_FRECUENCIA_RESPIRATORIA)
            .saturacionOxigeno(UPDATED_SATURACION_OXIGENO)
            .temperatura(UPDATED_TEMPERATURA)
            .pesoKg(UPDATED_PESO_KG)
            .tallaCm(UPDATED_TALLA_CM)
            .prioridad(UPDATED_PRIORIDAD)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restTriajeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTriaje.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTriaje))
            )
            .andExpect(status().isOk());

        // Validate the Triaje in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTriajeUpdatableFieldsEquals(partialUpdatedTriaje, getPersistedTriaje(partialUpdatedTriaje));
    }

    @Test
    @Transactional
    void patchNonExistingTriaje() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        triaje.setId(longCount.incrementAndGet());

        // Create the Triaje
        TriajeDTO triajeDTO = triajeMapper.toDto(triaje);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTriajeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, triajeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(triajeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Triaje in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTriaje() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        triaje.setId(longCount.incrementAndGet());

        // Create the Triaje
        TriajeDTO triajeDTO = triajeMapper.toDto(triaje);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTriajeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(triajeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Triaje in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTriaje() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        triaje.setId(longCount.incrementAndGet());

        // Create the Triaje
        TriajeDTO triajeDTO = triajeMapper.toDto(triaje);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTriajeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(triajeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Triaje in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTriaje() throws Exception {
        // Initialize the database
        insertedTriaje = triajeRepository.saveAndFlush(triaje);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the triaje
        restTriajeMockMvc
            .perform(delete(ENTITY_API_URL_ID, triaje.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return triajeRepository.count();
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

    protected Triaje getPersistedTriaje(Triaje triaje) {
        return triajeRepository.findById(triaje.getId()).orElseThrow();
    }

    protected void assertPersistedTriajeToMatchAllProperties(Triaje expectedTriaje) {
        assertTriajeAllPropertiesEquals(expectedTriaje, getPersistedTriaje(expectedTriaje));
    }

    protected void assertPersistedTriajeToMatchUpdatableProperties(Triaje expectedTriaje) {
        assertTriajeAllUpdatablePropertiesEquals(expectedTriaje, getPersistedTriaje(expectedTriaje));
    }
}
