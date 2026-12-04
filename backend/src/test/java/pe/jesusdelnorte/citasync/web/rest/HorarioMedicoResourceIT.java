package pe.jesusdelnorte.citasync.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static pe.jesusdelnorte.citasync.domain.HorarioMedicoAsserts.*;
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
import pe.jesusdelnorte.citasync.domain.HorarioMedico;
import pe.jesusdelnorte.citasync.domain.Medico;
import pe.jesusdelnorte.citasync.domain.enumeration.DiaSemana;
import pe.jesusdelnorte.citasync.repository.HorarioMedicoRepository;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.service.HorarioMedicoService;
import pe.jesusdelnorte.citasync.service.dto.HorarioMedicoDTO;
import pe.jesusdelnorte.citasync.service.mapper.HorarioMedicoMapper;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link HorarioMedicoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser(authorities = AuthoritiesConstants.ADMIN)
class HorarioMedicoResourceIT {

    private static final DiaSemana DEFAULT_DIA_SEMANA = DiaSemana.LUNES;
    private static final DiaSemana UPDATED_DIA_SEMANA = DiaSemana.MARTES;

    private static final String DEFAULT_HORA_INICIO = "08:00";
    private static final String UPDATED_HORA_INICIO = "09:00";

    private static final String DEFAULT_HORA_FIN = "14:00";
    private static final String UPDATED_HORA_FIN = "15:00";

    private static final Integer DEFAULT_DURACION_CITA_MINUTOS = 5;
    private static final Integer UPDATED_DURACION_CITA_MINUTOS = 6;

    private static final String DEFAULT_CONSULTORIO = "AAAAAAAAAA";
    private static final String UPDATED_CONSULTORIO = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/admin/horario-medicos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private HorarioMedicoRepository horarioMedicoRepository;

    @Mock
    private HorarioMedicoRepository horarioMedicoRepositoryMock;

    @Autowired
    private HorarioMedicoMapper horarioMedicoMapper;

    @Mock
    private HorarioMedicoService horarioMedicoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restHorarioMedicoMockMvc;

    private HorarioMedico horarioMedico;

    private HorarioMedico insertedHorarioMedico;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HorarioMedico createEntity(EntityManager em) {
        HorarioMedico horarioMedico = new HorarioMedico()
            .diaSemana(DEFAULT_DIA_SEMANA)
            .horaInicio(DEFAULT_HORA_INICIO)
            .horaFin(DEFAULT_HORA_FIN)
            .duracionCitaMinutos(DEFAULT_DURACION_CITA_MINUTOS)
            .consultorio(DEFAULT_CONSULTORIO)
            .activo(DEFAULT_ACTIVO)
            .fechaCreacion(DEFAULT_FECHA_CREACION)
            .usuarioCreacion(DEFAULT_USUARIO_CREACION)
            .fechaActualizacion(DEFAULT_FECHA_ACTUALIZACION)
            .usuarioActualizacion(DEFAULT_USUARIO_ACTUALIZACION);
        // Add required entity
        Medico medico;
        if (TestUtil.findAll(em, Medico.class).isEmpty()) {
            medico = MedicoResourceIT.createEntity(em);
            em.persist(medico);
            em.flush();
        } else {
            medico = TestUtil.findAll(em, Medico.class).getFirst();
        }
        horarioMedico.setMedico(medico);
        return horarioMedico;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HorarioMedico createUpdatedEntity(EntityManager em) {
        HorarioMedico updatedHorarioMedico = new HorarioMedico()
            .diaSemana(UPDATED_DIA_SEMANA)
            .horaInicio(UPDATED_HORA_INICIO)
            .horaFin(UPDATED_HORA_FIN)
            .duracionCitaMinutos(UPDATED_DURACION_CITA_MINUTOS)
            .consultorio(UPDATED_CONSULTORIO)
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        // Add required entity
        Medico medico;
        if (TestUtil.findAll(em, Medico.class).isEmpty()) {
            medico = MedicoResourceIT.createUpdatedEntity(em);
            em.persist(medico);
            em.flush();
        } else {
            medico = TestUtil.findAll(em, Medico.class).getFirst();
        }
        updatedHorarioMedico.setMedico(medico);
        return updatedHorarioMedico;
    }

    @BeforeEach
    void initTest() {
        horarioMedico = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedHorarioMedico != null) {
            horarioMedicoRepository.delete(insertedHorarioMedico);
            insertedHorarioMedico = null;
        }
    }

    @Test
    @Transactional
    void createHorarioMedico() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the HorarioMedico
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);
        var returnedHorarioMedicoDTO = om.readValue(
            restHorarioMedicoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioMedicoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            HorarioMedicoDTO.class
        );

        // Validate the HorarioMedico in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedHorarioMedico = horarioMedicoMapper.toEntity(returnedHorarioMedicoDTO);
        assertHorarioMedicoUpdatableFieldsEquals(returnedHorarioMedico, getPersistedHorarioMedico(returnedHorarioMedico));

        insertedHorarioMedico = returnedHorarioMedico;
    }

    @Test
    @Transactional
    void createHorarioMedicoWithExistingId() throws Exception {
        // Create the HorarioMedico with an existing ID
        horarioMedico.setId(1L);
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restHorarioMedicoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioMedicoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the HorarioMedico in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDiaSemanaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        horarioMedico.setDiaSemana(null);

        // Create the HorarioMedico, which fails.
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);

        restHorarioMedicoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioMedicoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHoraInicioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        horarioMedico.setHoraInicio(null);

        // Create the HorarioMedico, which fails.
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);

        restHorarioMedicoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioMedicoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHoraFinIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        horarioMedico.setHoraFin(null);

        // Create the HorarioMedico, which fails.
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);

        restHorarioMedicoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioMedicoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDuracionCitaMinutosIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        horarioMedico.setDuracionCitaMinutos(null);

        // Create the HorarioMedico, which fails.
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);

        restHorarioMedicoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioMedicoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActivoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        horarioMedico.setActivo(null);

        // Create the HorarioMedico, which fails.
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);

        restHorarioMedicoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioMedicoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllHorarioMedicos() throws Exception {
        // Initialize the database
        insertedHorarioMedico = horarioMedicoRepository.saveAndFlush(horarioMedico);

        // Get all the horarioMedicoList
        restHorarioMedicoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(horarioMedico.getId().intValue())))
            .andExpect(jsonPath("$.[*].diaSemana").value(hasItem(TestUtil.jsonEnum(DEFAULT_DIA_SEMANA))))
            .andExpect(jsonPath("$.[*].horaInicio").value(hasItem(DEFAULT_HORA_INICIO)))
            .andExpect(jsonPath("$.[*].horaFin").value(hasItem(DEFAULT_HORA_FIN)))
            .andExpect(jsonPath("$.[*].duracionCitaMinutos").value(hasItem(DEFAULT_DURACION_CITA_MINUTOS)))
            .andExpect(jsonPath("$.[*].consultorio").value(hasItem(DEFAULT_CONSULTORIO)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHorarioMedicosWithEagerRelationshipsIsEnabled() throws Exception {
        when(horarioMedicoServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restHorarioMedicoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(horarioMedicoServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHorarioMedicosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(horarioMedicoServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restHorarioMedicoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(horarioMedicoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getHorarioMedico() throws Exception {
        // Initialize the database
        insertedHorarioMedico = horarioMedicoRepository.saveAndFlush(horarioMedico);

        // Get the horarioMedico
        restHorarioMedicoMockMvc
            .perform(get(ENTITY_API_URL_ID, horarioMedico.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(horarioMedico.getId().intValue()))
            .andExpect(jsonPath("$.diaSemana").value(TestUtil.jsonEnum(DEFAULT_DIA_SEMANA)))
            .andExpect(jsonPath("$.horaInicio").value(DEFAULT_HORA_INICIO))
            .andExpect(jsonPath("$.horaFin").value(DEFAULT_HORA_FIN))
            .andExpect(jsonPath("$.duracionCitaMinutos").value(DEFAULT_DURACION_CITA_MINUTOS))
            .andExpect(jsonPath("$.consultorio").value(DEFAULT_CONSULTORIO))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO));
    }

    @Test
    @Transactional
    void getNonExistingHorarioMedico() throws Exception {
        // Get the horarioMedico
        restHorarioMedicoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingHorarioMedico() throws Exception {
        // Initialize the database
        insertedHorarioMedico = horarioMedicoRepository.saveAndFlush(horarioMedico);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the horarioMedico
        HorarioMedico updatedHorarioMedico = horarioMedicoRepository.findById(horarioMedico.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedHorarioMedico are not directly saved in db
        em.detach(updatedHorarioMedico);
        updatedHorarioMedico
            .diaSemana(UPDATED_DIA_SEMANA)
            .horaInicio(UPDATED_HORA_INICIO)
            .horaFin(UPDATED_HORA_FIN)
            .duracionCitaMinutos(UPDATED_DURACION_CITA_MINUTOS)
            .consultorio(UPDATED_CONSULTORIO)
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(updatedHorarioMedico);

        restHorarioMedicoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, horarioMedicoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(horarioMedicoDTO))
            )
            .andExpect(status().isOk());

        // Validate the HorarioMedico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedHorarioMedicoToMatchAllProperties(updatedHorarioMedico);
    }

    @Test
    @Transactional
    void putNonExistingHorarioMedico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        horarioMedico.setId(longCount.incrementAndGet());

        // Create the HorarioMedico
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHorarioMedicoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, horarioMedicoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(horarioMedicoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HorarioMedico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchHorarioMedico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        horarioMedico.setId(longCount.incrementAndGet());

        // Create the HorarioMedico
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHorarioMedicoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(horarioMedicoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HorarioMedico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamHorarioMedico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        horarioMedico.setId(longCount.incrementAndGet());

        // Create the HorarioMedico
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHorarioMedicoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(horarioMedicoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HorarioMedico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateHorarioMedicoWithPatch() throws Exception {
        // Initialize the database
        insertedHorarioMedico = horarioMedicoRepository.saveAndFlush(horarioMedico);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the horarioMedico using partial update
        HorarioMedico partialUpdatedHorarioMedico = new HorarioMedico();
        partialUpdatedHorarioMedico.setId(horarioMedico.getId());

        partialUpdatedHorarioMedico
            .horaFin(UPDATED_HORA_FIN)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restHorarioMedicoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHorarioMedico.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHorarioMedico))
            )
            .andExpect(status().isOk());

        // Validate the HorarioMedico in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHorarioMedicoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedHorarioMedico, horarioMedico),
            getPersistedHorarioMedico(horarioMedico)
        );
    }

    @Test
    @Transactional
    void fullUpdateHorarioMedicoWithPatch() throws Exception {
        // Initialize the database
        insertedHorarioMedico = horarioMedicoRepository.saveAndFlush(horarioMedico);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the horarioMedico using partial update
        HorarioMedico partialUpdatedHorarioMedico = new HorarioMedico();
        partialUpdatedHorarioMedico.setId(horarioMedico.getId());

        partialUpdatedHorarioMedico
            .diaSemana(UPDATED_DIA_SEMANA)
            .horaInicio(UPDATED_HORA_INICIO)
            .horaFin(UPDATED_HORA_FIN)
            .duracionCitaMinutos(UPDATED_DURACION_CITA_MINUTOS)
            .consultorio(UPDATED_CONSULTORIO)
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restHorarioMedicoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHorarioMedico.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHorarioMedico))
            )
            .andExpect(status().isOk());

        // Validate the HorarioMedico in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHorarioMedicoUpdatableFieldsEquals(partialUpdatedHorarioMedico, getPersistedHorarioMedico(partialUpdatedHorarioMedico));
    }

    @Test
    @Transactional
    void patchNonExistingHorarioMedico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        horarioMedico.setId(longCount.incrementAndGet());

        // Create the HorarioMedico
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHorarioMedicoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, horarioMedicoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(horarioMedicoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HorarioMedico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchHorarioMedico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        horarioMedico.setId(longCount.incrementAndGet());

        // Create the HorarioMedico
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHorarioMedicoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(horarioMedicoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HorarioMedico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamHorarioMedico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        horarioMedico.setId(longCount.incrementAndGet());

        // Create the HorarioMedico
        HorarioMedicoDTO horarioMedicoDTO = horarioMedicoMapper.toDto(horarioMedico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHorarioMedicoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(horarioMedicoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HorarioMedico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteHorarioMedico() throws Exception {
        // Initialize the database
        insertedHorarioMedico = horarioMedicoRepository.saveAndFlush(horarioMedico);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the horarioMedico
        restHorarioMedicoMockMvc
            .perform(delete(ENTITY_API_URL_ID, horarioMedico.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return horarioMedicoRepository.count();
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

    protected HorarioMedico getPersistedHorarioMedico(HorarioMedico horarioMedico) {
        return horarioMedicoRepository.findById(horarioMedico.getId()).orElseThrow();
    }

    protected void assertPersistedHorarioMedicoToMatchAllProperties(HorarioMedico expectedHorarioMedico) {
        assertHorarioMedicoAllPropertiesEquals(expectedHorarioMedico, getPersistedHorarioMedico(expectedHorarioMedico));
    }

    protected void assertPersistedHorarioMedicoToMatchUpdatableProperties(HorarioMedico expectedHorarioMedico) {
        assertHorarioMedicoAllUpdatablePropertiesEquals(expectedHorarioMedico, getPersistedHorarioMedico(expectedHorarioMedico));
    }
}
