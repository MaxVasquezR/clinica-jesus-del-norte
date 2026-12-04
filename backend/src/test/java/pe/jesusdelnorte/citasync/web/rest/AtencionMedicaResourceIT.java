package pe.jesusdelnorte.citasync.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static pe.jesusdelnorte.citasync.domain.AtencionMedicaAsserts.*;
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
import pe.jesusdelnorte.citasync.domain.AtencionMedica;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoAtencion;
import pe.jesusdelnorte.citasync.repository.AtencionMedicaRepository;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.service.AtencionMedicaService;
import pe.jesusdelnorte.citasync.service.dto.AtencionMedicaDTO;
import pe.jesusdelnorte.citasync.service.mapper.AtencionMedicaMapper;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link AtencionMedicaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser(authorities = AuthoritiesConstants.ADMIN)
class AtencionMedicaResourceIT {

    private static final Instant DEFAULT_FECHA_HORA_INICIO = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_HORA_INICIO = Instant.ofEpochMilli(1701899113661L);

    private static final Instant DEFAULT_FECHA_HORA_FIN = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_HORA_FIN = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_EVOLUCION = "AAAAAAAAAA";
    private static final String UPDATED_EVOLUCION = "BBBBBBBBBB";

    private static final String DEFAULT_TRATAMIENTO = "AAAAAAAAAA";
    private static final String UPDATED_TRATAMIENTO = "BBBBBBBBBB";

    private static final EstadoAtencion DEFAULT_ESTADO = EstadoAtencion.EN_CURSO;
    private static final EstadoAtencion UPDATED_ESTADO = EstadoAtencion.COMPLETADA;

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_CREACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_CREACION = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_ACTUALIZACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_ACTUALIZACION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/admin/atencion-medicas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AtencionMedicaRepository atencionMedicaRepository;

    @Mock
    private AtencionMedicaRepository atencionMedicaRepositoryMock;

    @Autowired
    private AtencionMedicaMapper atencionMedicaMapper;

    @Mock
    private AtencionMedicaService atencionMedicaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAtencionMedicaMockMvc;

    private AtencionMedica atencionMedica;

    private AtencionMedica insertedAtencionMedica;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AtencionMedica createEntity(EntityManager em) {
        AtencionMedica atencionMedica = new AtencionMedica()
            .fechaHoraInicio(DEFAULT_FECHA_HORA_INICIO)
            .fechaHoraFin(DEFAULT_FECHA_HORA_FIN)
            .evolucion(DEFAULT_EVOLUCION)
            .tratamiento(DEFAULT_TRATAMIENTO)
            .estado(DEFAULT_ESTADO)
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
        atencionMedica.setCita(citaMedica);
        return atencionMedica;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AtencionMedica createUpdatedEntity(EntityManager em) {
        AtencionMedica updatedAtencionMedica = new AtencionMedica()
            .fechaHoraInicio(UPDATED_FECHA_HORA_INICIO)
            .fechaHoraFin(UPDATED_FECHA_HORA_FIN)
            .evolucion(UPDATED_EVOLUCION)
            .tratamiento(UPDATED_TRATAMIENTO)
            .estado(UPDATED_ESTADO)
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
        updatedAtencionMedica.setCita(citaMedica);
        return updatedAtencionMedica;
    }

    @BeforeEach
    void initTest() {
        atencionMedica = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedAtencionMedica != null) {
            atencionMedicaRepository.delete(insertedAtencionMedica);
            insertedAtencionMedica = null;
        }
    }

    @Test
    @Transactional
    void createAtencionMedica() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AtencionMedica
        AtencionMedicaDTO atencionMedicaDTO = atencionMedicaMapper.toDto(atencionMedica);
        var returnedAtencionMedicaDTO = om.readValue(
            restAtencionMedicaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(atencionMedicaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AtencionMedicaDTO.class
        );

        // Validate the AtencionMedica in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAtencionMedica = atencionMedicaMapper.toEntity(returnedAtencionMedicaDTO);
        assertAtencionMedicaUpdatableFieldsEquals(returnedAtencionMedica, getPersistedAtencionMedica(returnedAtencionMedica));

        insertedAtencionMedica = returnedAtencionMedica;
    }

    @Test
    @Transactional
    void createAtencionMedicaWithExistingId() throws Exception {
        // Create the AtencionMedica with an existing ID
        atencionMedica.setId(1L);
        AtencionMedicaDTO atencionMedicaDTO = atencionMedicaMapper.toDto(atencionMedica);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAtencionMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(atencionMedicaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AtencionMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFechaHoraInicioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        atencionMedica.setFechaHoraInicio(null);

        // Create the AtencionMedica, which fails.
        AtencionMedicaDTO atencionMedicaDTO = atencionMedicaMapper.toDto(atencionMedica);

        restAtencionMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(atencionMedicaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        atencionMedica.setEstado(null);

        // Create the AtencionMedica, which fails.
        AtencionMedicaDTO atencionMedicaDTO = atencionMedicaMapper.toDto(atencionMedica);

        restAtencionMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(atencionMedicaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAtencionMedicas() throws Exception {
        // Initialize the database
        insertedAtencionMedica = atencionMedicaRepository.saveAndFlush(atencionMedica);

        // Get all the atencionMedicaList
        restAtencionMedicaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(atencionMedica.getId().intValue())))
            .andExpect(jsonPath("$.[*].fechaHoraInicio").value(hasItem(DEFAULT_FECHA_HORA_INICIO.toString())))
            .andExpect(jsonPath("$.[*].fechaHoraFin").value(hasItem(DEFAULT_FECHA_HORA_FIN.toString())))
            .andExpect(jsonPath("$.[*].evolucion").value(hasItem(DEFAULT_EVOLUCION)))
            .andExpect(jsonPath("$.[*].tratamiento").value(hasItem(DEFAULT_TRATAMIENTO)))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(TestUtil.jsonEnum(DEFAULT_ESTADO))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllAtencionMedicasWithEagerRelationshipsIsEnabled() throws Exception {
        when(atencionMedicaServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restAtencionMedicaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(atencionMedicaServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllAtencionMedicasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(atencionMedicaServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restAtencionMedicaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(atencionMedicaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getAtencionMedica() throws Exception {
        // Initialize the database
        insertedAtencionMedica = atencionMedicaRepository.saveAndFlush(atencionMedica);

        // Get the atencionMedica
        restAtencionMedicaMockMvc
            .perform(get(ENTITY_API_URL_ID, atencionMedica.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(atencionMedica.getId().intValue()))
            .andExpect(jsonPath("$.fechaHoraInicio").value(DEFAULT_FECHA_HORA_INICIO.toString()))
            .andExpect(jsonPath("$.fechaHoraFin").value(DEFAULT_FECHA_HORA_FIN.toString()))
            .andExpect(jsonPath("$.evolucion").value(DEFAULT_EVOLUCION))
            .andExpect(jsonPath("$.tratamiento").value(DEFAULT_TRATAMIENTO))
            .andExpect(jsonPath("$.estado").value(TestUtil.jsonEnum(DEFAULT_ESTADO)));
    }

    @Test
    @Transactional
    void getNonExistingAtencionMedica() throws Exception {
        // Get the atencionMedica
        restAtencionMedicaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAtencionMedica() throws Exception {
        // Initialize the database
        insertedAtencionMedica = atencionMedicaRepository.saveAndFlush(atencionMedica);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the atencionMedica
        AtencionMedica updatedAtencionMedica = atencionMedicaRepository.findById(atencionMedica.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAtencionMedica are not directly saved in db
        em.detach(updatedAtencionMedica);
        updatedAtencionMedica
            .fechaHoraInicio(UPDATED_FECHA_HORA_INICIO)
            .fechaHoraFin(UPDATED_FECHA_HORA_FIN)
            .evolucion(UPDATED_EVOLUCION)
            .tratamiento(UPDATED_TRATAMIENTO)
            .estado(UPDATED_ESTADO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        AtencionMedicaDTO atencionMedicaDTO = atencionMedicaMapper.toDto(updatedAtencionMedica);

        restAtencionMedicaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, atencionMedicaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(atencionMedicaDTO))
            )
            .andExpect(status().isOk());

        // Validate the AtencionMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAtencionMedicaToMatchAllProperties(updatedAtencionMedica);
    }

    @Test
    @Transactional
    void putNonExistingAtencionMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        atencionMedica.setId(longCount.incrementAndGet());

        // Create the AtencionMedica
        AtencionMedicaDTO atencionMedicaDTO = atencionMedicaMapper.toDto(atencionMedica);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAtencionMedicaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, atencionMedicaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(atencionMedicaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AtencionMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAtencionMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        atencionMedica.setId(longCount.incrementAndGet());

        // Create the AtencionMedica
        AtencionMedicaDTO atencionMedicaDTO = atencionMedicaMapper.toDto(atencionMedica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAtencionMedicaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(atencionMedicaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AtencionMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAtencionMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        atencionMedica.setId(longCount.incrementAndGet());

        // Create the AtencionMedica
        AtencionMedicaDTO atencionMedicaDTO = atencionMedicaMapper.toDto(atencionMedica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAtencionMedicaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(atencionMedicaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AtencionMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAtencionMedicaWithPatch() throws Exception {
        // Initialize the database
        insertedAtencionMedica = atencionMedicaRepository.saveAndFlush(atencionMedica);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the atencionMedica using partial update
        AtencionMedica partialUpdatedAtencionMedica = new AtencionMedica();
        partialUpdatedAtencionMedica.setId(atencionMedica.getId());

        partialUpdatedAtencionMedica
            .fechaHoraInicio(UPDATED_FECHA_HORA_INICIO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION);

        restAtencionMedicaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAtencionMedica.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAtencionMedica))
            )
            .andExpect(status().isOk());

        // Validate the AtencionMedica in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAtencionMedicaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAtencionMedica, atencionMedica),
            getPersistedAtencionMedica(atencionMedica)
        );
    }

    @Test
    @Transactional
    void fullUpdateAtencionMedicaWithPatch() throws Exception {
        // Initialize the database
        insertedAtencionMedica = atencionMedicaRepository.saveAndFlush(atencionMedica);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the atencionMedica using partial update
        AtencionMedica partialUpdatedAtencionMedica = new AtencionMedica();
        partialUpdatedAtencionMedica.setId(atencionMedica.getId());

        partialUpdatedAtencionMedica
            .fechaHoraInicio(UPDATED_FECHA_HORA_INICIO)
            .fechaHoraFin(UPDATED_FECHA_HORA_FIN)
            .evolucion(UPDATED_EVOLUCION)
            .tratamiento(UPDATED_TRATAMIENTO)
            .estado(UPDATED_ESTADO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restAtencionMedicaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAtencionMedica.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAtencionMedica))
            )
            .andExpect(status().isOk());

        // Validate the AtencionMedica in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAtencionMedicaUpdatableFieldsEquals(partialUpdatedAtencionMedica, getPersistedAtencionMedica(partialUpdatedAtencionMedica));
    }

    @Test
    @Transactional
    void patchNonExistingAtencionMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        atencionMedica.setId(longCount.incrementAndGet());

        // Create the AtencionMedica
        AtencionMedicaDTO atencionMedicaDTO = atencionMedicaMapper.toDto(atencionMedica);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAtencionMedicaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, atencionMedicaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(atencionMedicaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AtencionMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAtencionMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        atencionMedica.setId(longCount.incrementAndGet());

        // Create the AtencionMedica
        AtencionMedicaDTO atencionMedicaDTO = atencionMedicaMapper.toDto(atencionMedica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAtencionMedicaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(atencionMedicaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AtencionMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAtencionMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        atencionMedica.setId(longCount.incrementAndGet());

        // Create the AtencionMedica
        AtencionMedicaDTO atencionMedicaDTO = atencionMedicaMapper.toDto(atencionMedica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAtencionMedicaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(atencionMedicaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AtencionMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAtencionMedica() throws Exception {
        // Initialize the database
        insertedAtencionMedica = atencionMedicaRepository.saveAndFlush(atencionMedica);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the atencionMedica
        restAtencionMedicaMockMvc
            .perform(delete(ENTITY_API_URL_ID, atencionMedica.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return atencionMedicaRepository.count();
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

    protected AtencionMedica getPersistedAtencionMedica(AtencionMedica atencionMedica) {
        return atencionMedicaRepository.findById(atencionMedica.getId()).orElseThrow();
    }

    protected void assertPersistedAtencionMedicaToMatchAllProperties(AtencionMedica expectedAtencionMedica) {
        assertAtencionMedicaAllPropertiesEquals(expectedAtencionMedica, getPersistedAtencionMedica(expectedAtencionMedica));
    }

    protected void assertPersistedAtencionMedicaToMatchUpdatableProperties(AtencionMedica expectedAtencionMedica) {
        assertAtencionMedicaAllUpdatablePropertiesEquals(expectedAtencionMedica, getPersistedAtencionMedica(expectedAtencionMedica));
    }
}
