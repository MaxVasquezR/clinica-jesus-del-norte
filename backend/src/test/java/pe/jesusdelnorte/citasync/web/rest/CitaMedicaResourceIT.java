package pe.jesusdelnorte.citasync.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static pe.jesusdelnorte.citasync.domain.CitaMedicaAsserts.*;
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
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.IntegrationTest;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.domain.Especialidad;
import pe.jesusdelnorte.citasync.domain.Medico;
import pe.jesusdelnorte.citasync.domain.Paciente;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;
import pe.jesusdelnorte.citasync.repository.CitaMedicaRepository;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.service.CitaMedicaService;
import pe.jesusdelnorte.citasync.service.dto.CitaMedicaDTO;
import pe.jesusdelnorte.citasync.service.mapper.CitaMedicaMapper;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link CitaMedicaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser(authorities = AuthoritiesConstants.ADMIN)
class CitaMedicaResourceIT {

    private static final String DEFAULT_CODIGO_CITA = "CJN-1341-9486";
    private static final String UPDATED_CODIGO_CITA = "CJN-8129-6414";

    private static final Instant DEFAULT_FECHA_HORA_CITA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_HORA_CITA = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_MOTIVO_CONSULTA = "AAAAAAAAAA";
    private static final String UPDATED_MOTIVO_CONSULTA = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_PRECIO_CONSULTA = new BigDecimal(0);
    private static final BigDecimal UPDATED_PRECIO_CONSULTA = new BigDecimal(1);
    private static final BigDecimal SMALLER_PRECIO_CONSULTA = new BigDecimal(0 - 1);

    private static final EstadoCita DEFAULT_ESTADO = EstadoCita.SOLICITADA;
    private static final EstadoCita UPDATED_ESTADO = EstadoCita.CONFIRMADA;

    private static final Instant DEFAULT_FECHA_HORA_LLEGADA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_HORA_LLEGADA = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_OBSERVACION_CANCELACION = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVACION_CANCELACION = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_CREACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_CREACION = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_ACTUALIZACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_ACTUALIZACION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/admin/cita-medicas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CitaMedicaRepository citaMedicaRepository;

    @Mock
    private CitaMedicaRepository citaMedicaRepositoryMock;

    @Autowired
    private CitaMedicaMapper citaMedicaMapper;

    @Mock
    private CitaMedicaService citaMedicaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCitaMedicaMockMvc;

    private CitaMedica citaMedica;

    private CitaMedica insertedCitaMedica;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CitaMedica createEntity(EntityManager em) {
        CitaMedica citaMedica = new CitaMedica()
            .codigoCita(DEFAULT_CODIGO_CITA)
            .fechaHoraCita(DEFAULT_FECHA_HORA_CITA)
            .motivoConsulta(DEFAULT_MOTIVO_CONSULTA)
            .precioConsulta(DEFAULT_PRECIO_CONSULTA)
            .estado(DEFAULT_ESTADO)
            .fechaHoraLlegada(DEFAULT_FECHA_HORA_LLEGADA)
            .observacionCancelacion(DEFAULT_OBSERVACION_CANCELACION)
            .fechaCreacion(DEFAULT_FECHA_CREACION)
            .usuarioCreacion(DEFAULT_USUARIO_CREACION)
            .fechaActualizacion(DEFAULT_FECHA_ACTUALIZACION)
            .usuarioActualizacion(DEFAULT_USUARIO_ACTUALIZACION);
        // Add required entity
        Paciente paciente;
        if (TestUtil.findAll(em, Paciente.class).isEmpty()) {
            paciente = PacienteResourceIT.createEntity(em);
            em.persist(paciente);
            em.flush();
        } else {
            paciente = TestUtil.findAll(em, Paciente.class).getFirst();
        }
        citaMedica.setPaciente(paciente);
        // Add required entity
        Medico medico;
        if (TestUtil.findAll(em, Medico.class).isEmpty()) {
            medico = MedicoResourceIT.createEntity(em);
            em.persist(medico);
            em.flush();
        } else {
            medico = TestUtil.findAll(em, Medico.class).getFirst();
        }
        citaMedica.setMedico(medico);
        // Add required entity
        Especialidad especialidad;
        if (TestUtil.findAll(em, Especialidad.class).isEmpty()) {
            especialidad = EspecialidadResourceIT.createEntity();
            em.persist(especialidad);
            em.flush();
        } else {
            especialidad = TestUtil.findAll(em, Especialidad.class).getFirst();
        }
        citaMedica.setEspecialidad(especialidad);
        return citaMedica;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CitaMedica createUpdatedEntity(EntityManager em) {
        CitaMedica updatedCitaMedica = new CitaMedica()
            .codigoCita(UPDATED_CODIGO_CITA)
            .fechaHoraCita(UPDATED_FECHA_HORA_CITA)
            .motivoConsulta(UPDATED_MOTIVO_CONSULTA)
            .precioConsulta(UPDATED_PRECIO_CONSULTA)
            .estado(UPDATED_ESTADO)
            .fechaHoraLlegada(UPDATED_FECHA_HORA_LLEGADA)
            .observacionCancelacion(UPDATED_OBSERVACION_CANCELACION)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        // Add required entity
        Paciente paciente;
        if (TestUtil.findAll(em, Paciente.class).isEmpty()) {
            paciente = PacienteResourceIT.createUpdatedEntity(em);
            em.persist(paciente);
            em.flush();
        } else {
            paciente = TestUtil.findAll(em, Paciente.class).getFirst();
        }
        updatedCitaMedica.setPaciente(paciente);
        // Add required entity
        Medico medico;
        if (TestUtil.findAll(em, Medico.class).isEmpty()) {
            medico = MedicoResourceIT.createUpdatedEntity(em);
            em.persist(medico);
            em.flush();
        } else {
            medico = TestUtil.findAll(em, Medico.class).getFirst();
        }
        updatedCitaMedica.setMedico(medico);
        // Add required entity
        Especialidad especialidad;
        if (TestUtil.findAll(em, Especialidad.class).isEmpty()) {
            especialidad = EspecialidadResourceIT.createUpdatedEntity();
            em.persist(especialidad);
            em.flush();
        } else {
            especialidad = TestUtil.findAll(em, Especialidad.class).getFirst();
        }
        updatedCitaMedica.setEspecialidad(especialidad);
        return updatedCitaMedica;
    }

    @BeforeEach
    void initTest() {
        citaMedica = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedCitaMedica != null) {
            citaMedicaRepository.delete(insertedCitaMedica);
            insertedCitaMedica = null;
        }
    }

    @Test
    @Transactional
    void createCitaMedica() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);
        var returnedCitaMedicaDTO = om.readValue(
            restCitaMedicaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CitaMedicaDTO.class
        );

        // Validate the CitaMedica in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCitaMedica = citaMedicaMapper.toEntity(returnedCitaMedicaDTO);
        assertCitaMedicaUpdatableFieldsEquals(returnedCitaMedica, getPersistedCitaMedica(returnedCitaMedica));

        insertedCitaMedica = returnedCitaMedica;
    }

    @Test
    @Transactional
    void createCitaMedicaWithExistingId() throws Exception {
        // Create the CitaMedica with an existing ID
        citaMedica.setId(1L);
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCitaMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodigoCitaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        citaMedica.setCodigoCita(null);

        // Create the CitaMedica, which fails.
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        restCitaMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaHoraCitaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        citaMedica.setFechaHoraCita(null);

        // Create the CitaMedica, which fails.
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        restCitaMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPrecioConsultaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        citaMedica.setPrecioConsulta(null);

        // Create the CitaMedica, which fails.
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        restCitaMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        citaMedica.setEstado(null);

        // Create the CitaMedica, which fails.
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        restCitaMedicaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCitaMedicas() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList
        restCitaMedicaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(citaMedica.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigoCita").value(hasItem(DEFAULT_CODIGO_CITA)))
            .andExpect(jsonPath("$.[*].fechaHoraCita").value(hasItem(DEFAULT_FECHA_HORA_CITA.toString())))
            .andExpect(jsonPath("$.[*].motivoConsulta").value(hasItem(DEFAULT_MOTIVO_CONSULTA)))
            .andExpect(jsonPath("$.[*].precioConsulta").value(hasItem(sameNumber(DEFAULT_PRECIO_CONSULTA))))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(TestUtil.jsonEnum(DEFAULT_ESTADO))))
            .andExpect(jsonPath("$.[*].fechaHoraLlegada").value(hasItem(DEFAULT_FECHA_HORA_LLEGADA.toString())))
            .andExpect(jsonPath("$.[*].observacionCancelacion").value(hasItem(DEFAULT_OBSERVACION_CANCELACION)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCitaMedicasWithEagerRelationshipsIsEnabled() throws Exception {
        when(citaMedicaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCitaMedicaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(citaMedicaServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCitaMedicasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(citaMedicaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCitaMedicaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(citaMedicaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getCitaMedica() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get the citaMedica
        restCitaMedicaMockMvc
            .perform(get(ENTITY_API_URL_ID, citaMedica.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(citaMedica.getId().intValue()))
            .andExpect(jsonPath("$.codigoCita").value(DEFAULT_CODIGO_CITA))
            .andExpect(jsonPath("$.fechaHoraCita").value(DEFAULT_FECHA_HORA_CITA.toString()))
            .andExpect(jsonPath("$.motivoConsulta").value(DEFAULT_MOTIVO_CONSULTA))
            .andExpect(jsonPath("$.precioConsulta").value(sameNumber(DEFAULT_PRECIO_CONSULTA)))
            .andExpect(jsonPath("$.estado").value(TestUtil.jsonEnum(DEFAULT_ESTADO)))
            .andExpect(jsonPath("$.fechaHoraLlegada").value(DEFAULT_FECHA_HORA_LLEGADA.toString()))
            .andExpect(jsonPath("$.observacionCancelacion").value(DEFAULT_OBSERVACION_CANCELACION));
    }

    @Test
    @Transactional
    void getCitaMedicasByIdFiltering() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        Long id = citaMedica.getId();

        defaultCitaMedicaFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultCitaMedicaFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultCitaMedicaFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllCitaMedicasByCodigoCitaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where codigoCita equals to
        defaultCitaMedicaFiltering("codigoCita.equals=" + DEFAULT_CODIGO_CITA, "codigoCita.equals=" + UPDATED_CODIGO_CITA);
    }

    @Test
    @Transactional
    void getAllCitaMedicasByCodigoCitaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where codigoCita in
        defaultCitaMedicaFiltering(
            "codigoCita.in=" + DEFAULT_CODIGO_CITA + "," + UPDATED_CODIGO_CITA,
            "codigoCita.in=" + UPDATED_CODIGO_CITA
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByCodigoCitaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where codigoCita is not null
        defaultCitaMedicaFiltering("codigoCita.specified=true", "codigoCita.specified=false");
    }

    @Test
    @Transactional
    void getAllCitaMedicasByCodigoCitaContainsSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where codigoCita contains
        defaultCitaMedicaFiltering("codigoCita.contains=" + DEFAULT_CODIGO_CITA, "codigoCita.contains=" + UPDATED_CODIGO_CITA);
    }

    @Test
    @Transactional
    void getAllCitaMedicasByCodigoCitaNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where codigoCita does not contain
        defaultCitaMedicaFiltering("codigoCita.doesNotContain=" + UPDATED_CODIGO_CITA, "codigoCita.doesNotContain=" + DEFAULT_CODIGO_CITA);
    }

    @Test
    @Transactional
    void getAllCitaMedicasByFechaHoraCitaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where fechaHoraCita equals to
        defaultCitaMedicaFiltering("fechaHoraCita.equals=" + DEFAULT_FECHA_HORA_CITA, "fechaHoraCita.equals=" + UPDATED_FECHA_HORA_CITA);
    }

    @Test
    @Transactional
    void getAllCitaMedicasByFechaHoraCitaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where fechaHoraCita in
        defaultCitaMedicaFiltering(
            "fechaHoraCita.in=" + DEFAULT_FECHA_HORA_CITA + "," + UPDATED_FECHA_HORA_CITA,
            "fechaHoraCita.in=" + UPDATED_FECHA_HORA_CITA
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByFechaHoraCitaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where fechaHoraCita is not null
        defaultCitaMedicaFiltering("fechaHoraCita.specified=true", "fechaHoraCita.specified=false");
    }

    @Test
    @Transactional
    void getAllCitaMedicasByMotivoConsultaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where motivoConsulta equals to
        defaultCitaMedicaFiltering("motivoConsulta.equals=" + DEFAULT_MOTIVO_CONSULTA, "motivoConsulta.equals=" + UPDATED_MOTIVO_CONSULTA);
    }

    @Test
    @Transactional
    void getAllCitaMedicasByMotivoConsultaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where motivoConsulta in
        defaultCitaMedicaFiltering(
            "motivoConsulta.in=" + DEFAULT_MOTIVO_CONSULTA + "," + UPDATED_MOTIVO_CONSULTA,
            "motivoConsulta.in=" + UPDATED_MOTIVO_CONSULTA
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByMotivoConsultaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where motivoConsulta is not null
        defaultCitaMedicaFiltering("motivoConsulta.specified=true", "motivoConsulta.specified=false");
    }

    @Test
    @Transactional
    void getAllCitaMedicasByMotivoConsultaContainsSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where motivoConsulta contains
        defaultCitaMedicaFiltering(
            "motivoConsulta.contains=" + DEFAULT_MOTIVO_CONSULTA,
            "motivoConsulta.contains=" + UPDATED_MOTIVO_CONSULTA
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByMotivoConsultaNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where motivoConsulta does not contain
        defaultCitaMedicaFiltering(
            "motivoConsulta.doesNotContain=" + UPDATED_MOTIVO_CONSULTA,
            "motivoConsulta.doesNotContain=" + DEFAULT_MOTIVO_CONSULTA
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByPrecioConsultaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where precioConsulta equals to
        defaultCitaMedicaFiltering("precioConsulta.equals=" + DEFAULT_PRECIO_CONSULTA, "precioConsulta.equals=" + UPDATED_PRECIO_CONSULTA);
    }

    @Test
    @Transactional
    void getAllCitaMedicasByPrecioConsultaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where precioConsulta in
        defaultCitaMedicaFiltering(
            "precioConsulta.in=" + DEFAULT_PRECIO_CONSULTA + "," + UPDATED_PRECIO_CONSULTA,
            "precioConsulta.in=" + UPDATED_PRECIO_CONSULTA
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByPrecioConsultaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where precioConsulta is not null
        defaultCitaMedicaFiltering("precioConsulta.specified=true", "precioConsulta.specified=false");
    }

    @Test
    @Transactional
    void getAllCitaMedicasByPrecioConsultaIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where precioConsulta is greater than or equal to
        defaultCitaMedicaFiltering(
            "precioConsulta.greaterThanOrEqual=" + DEFAULT_PRECIO_CONSULTA,
            "precioConsulta.greaterThanOrEqual=" + DEFAULT_PRECIO_CONSULTA.add(BigDecimal.ONE)
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByPrecioConsultaIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where precioConsulta is less than or equal to
        defaultCitaMedicaFiltering(
            "precioConsulta.lessThanOrEqual=" + DEFAULT_PRECIO_CONSULTA,
            "precioConsulta.lessThanOrEqual=" + SMALLER_PRECIO_CONSULTA
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByPrecioConsultaIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where precioConsulta is less than
        defaultCitaMedicaFiltering(
            "precioConsulta.lessThan=" + DEFAULT_PRECIO_CONSULTA.add(BigDecimal.ONE),
            "precioConsulta.lessThan=" + DEFAULT_PRECIO_CONSULTA
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByPrecioConsultaIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where precioConsulta is greater than
        defaultCitaMedicaFiltering(
            "precioConsulta.greaterThan=" + SMALLER_PRECIO_CONSULTA,
            "precioConsulta.greaterThan=" + DEFAULT_PRECIO_CONSULTA
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByEstadoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where estado equals to
        defaultCitaMedicaFiltering("estado.equals=" + DEFAULT_ESTADO, "estado.equals=" + UPDATED_ESTADO);
    }

    @Test
    @Transactional
    void getAllCitaMedicasByEstadoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where estado in
        defaultCitaMedicaFiltering("estado.in=" + DEFAULT_ESTADO + "," + UPDATED_ESTADO, "estado.in=" + UPDATED_ESTADO);
    }

    @Test
    @Transactional
    void getAllCitaMedicasByEstadoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where estado is not null
        defaultCitaMedicaFiltering("estado.specified=true", "estado.specified=false");
    }

    @Test
    @Transactional
    void getAllCitaMedicasByFechaHoraLlegadaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where fechaHoraLlegada equals to
        defaultCitaMedicaFiltering(
            "fechaHoraLlegada.equals=" + DEFAULT_FECHA_HORA_LLEGADA,
            "fechaHoraLlegada.equals=" + UPDATED_FECHA_HORA_LLEGADA
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByFechaHoraLlegadaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where fechaHoraLlegada in
        defaultCitaMedicaFiltering(
            "fechaHoraLlegada.in=" + DEFAULT_FECHA_HORA_LLEGADA + "," + UPDATED_FECHA_HORA_LLEGADA,
            "fechaHoraLlegada.in=" + UPDATED_FECHA_HORA_LLEGADA
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByFechaHoraLlegadaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where fechaHoraLlegada is not null
        defaultCitaMedicaFiltering("fechaHoraLlegada.specified=true", "fechaHoraLlegada.specified=false");
    }

    @Test
    @Transactional
    void getAllCitaMedicasByObservacionCancelacionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where observacionCancelacion equals to
        defaultCitaMedicaFiltering(
            "observacionCancelacion.equals=" + DEFAULT_OBSERVACION_CANCELACION,
            "observacionCancelacion.equals=" + UPDATED_OBSERVACION_CANCELACION
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByObservacionCancelacionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where observacionCancelacion in
        defaultCitaMedicaFiltering(
            "observacionCancelacion.in=" + DEFAULT_OBSERVACION_CANCELACION + "," + UPDATED_OBSERVACION_CANCELACION,
            "observacionCancelacion.in=" + UPDATED_OBSERVACION_CANCELACION
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByObservacionCancelacionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where observacionCancelacion is not null
        defaultCitaMedicaFiltering("observacionCancelacion.specified=true", "observacionCancelacion.specified=false");
    }

    @Test
    @Transactional
    void getAllCitaMedicasByObservacionCancelacionContainsSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where observacionCancelacion contains
        defaultCitaMedicaFiltering(
            "observacionCancelacion.contains=" + DEFAULT_OBSERVACION_CANCELACION,
            "observacionCancelacion.contains=" + UPDATED_OBSERVACION_CANCELACION
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByObservacionCancelacionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        // Get all the citaMedicaList where observacionCancelacion does not contain
        defaultCitaMedicaFiltering(
            "observacionCancelacion.doesNotContain=" + UPDATED_OBSERVACION_CANCELACION,
            "observacionCancelacion.doesNotContain=" + DEFAULT_OBSERVACION_CANCELACION
        );
    }

    @Test
    @Transactional
    void getAllCitaMedicasByPacienteIsEqualToSomething() throws Exception {
        Paciente paciente;
        if (TestUtil.findAll(em, Paciente.class).isEmpty()) {
            citaMedicaRepository.saveAndFlush(citaMedica);
            paciente = PacienteResourceIT.createEntity(em);
        } else {
            paciente = TestUtil.findAll(em, Paciente.class).getFirst();
        }
        em.persist(paciente);
        em.flush();
        citaMedica.setPaciente(paciente);
        citaMedicaRepository.saveAndFlush(citaMedica);
        Long pacienteId = paciente.getId();
        // Get all the citaMedicaList where paciente equals to pacienteId
        defaultCitaMedicaShouldBeFound("pacienteId.equals=" + pacienteId);

        // Get all the citaMedicaList where paciente equals to (pacienteId + 1)
        defaultCitaMedicaShouldNotBeFound("pacienteId.equals=" + (pacienteId + 1));
    }

    @Test
    @Transactional
    void getAllCitaMedicasByMedicoIsEqualToSomething() throws Exception {
        Medico medico;
        if (TestUtil.findAll(em, Medico.class).isEmpty()) {
            citaMedicaRepository.saveAndFlush(citaMedica);
            medico = MedicoResourceIT.createEntity(em);
        } else {
            medico = TestUtil.findAll(em, Medico.class).getFirst();
        }
        em.persist(medico);
        em.flush();
        citaMedica.setMedico(medico);
        citaMedicaRepository.saveAndFlush(citaMedica);
        Long medicoId = medico.getId();
        // Get all the citaMedicaList where medico equals to medicoId
        defaultCitaMedicaShouldBeFound("medicoId.equals=" + medicoId);

        // Get all the citaMedicaList where medico equals to (medicoId + 1)
        defaultCitaMedicaShouldNotBeFound("medicoId.equals=" + (medicoId + 1));
    }

    @Test
    @Transactional
    void getAllCitaMedicasByEspecialidadIsEqualToSomething() throws Exception {
        Especialidad especialidad;
        if (TestUtil.findAll(em, Especialidad.class).isEmpty()) {
            citaMedicaRepository.saveAndFlush(citaMedica);
            especialidad = EspecialidadResourceIT.createEntity();
        } else {
            especialidad = TestUtil.findAll(em, Especialidad.class).getFirst();
        }
        em.persist(especialidad);
        em.flush();
        citaMedica.setEspecialidad(especialidad);
        citaMedicaRepository.saveAndFlush(citaMedica);
        Long especialidadId = especialidad.getId();
        // Get all the citaMedicaList where especialidad equals to especialidadId
        defaultCitaMedicaShouldBeFound("especialidadId.equals=" + especialidadId);

        // Get all the citaMedicaList where especialidad equals to (especialidadId + 1)
        defaultCitaMedicaShouldNotBeFound("especialidadId.equals=" + (especialidadId + 1));
    }

    private void defaultCitaMedicaFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultCitaMedicaShouldBeFound(shouldBeFound);
        defaultCitaMedicaShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultCitaMedicaShouldBeFound(String filter) throws Exception {
        restCitaMedicaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(citaMedica.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigoCita").value(hasItem(DEFAULT_CODIGO_CITA)))
            .andExpect(jsonPath("$.[*].fechaHoraCita").value(hasItem(DEFAULT_FECHA_HORA_CITA.toString())))
            .andExpect(jsonPath("$.[*].motivoConsulta").value(hasItem(DEFAULT_MOTIVO_CONSULTA)))
            .andExpect(jsonPath("$.[*].precioConsulta").value(hasItem(sameNumber(DEFAULT_PRECIO_CONSULTA))))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(TestUtil.jsonEnum(DEFAULT_ESTADO))))
            .andExpect(jsonPath("$.[*].fechaHoraLlegada").value(hasItem(DEFAULT_FECHA_HORA_LLEGADA.toString())))
            .andExpect(jsonPath("$.[*].observacionCancelacion").value(hasItem(DEFAULT_OBSERVACION_CANCELACION)));

        // Check, that the count call also returns 1
        restCitaMedicaMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultCitaMedicaShouldNotBeFound(String filter) throws Exception {
        restCitaMedicaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restCitaMedicaMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingCitaMedica() throws Exception {
        // Get the citaMedica
        restCitaMedicaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCitaMedica() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the citaMedica
        CitaMedica updatedCitaMedica = citaMedicaRepository.findById(citaMedica.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCitaMedica are not directly saved in db
        em.detach(updatedCitaMedica);
        updatedCitaMedica
            .codigoCita(UPDATED_CODIGO_CITA)
            .fechaHoraCita(UPDATED_FECHA_HORA_CITA)
            .motivoConsulta(UPDATED_MOTIVO_CONSULTA)
            .precioConsulta(UPDATED_PRECIO_CONSULTA)
            .estado(UPDATED_ESTADO)
            .fechaHoraLlegada(UPDATED_FECHA_HORA_LLEGADA)
            .observacionCancelacion(UPDATED_OBSERVACION_CANCELACION)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(updatedCitaMedica);

        restCitaMedicaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, citaMedicaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(citaMedicaDTO))
            )
            .andExpect(status().isOk());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCitaMedicaToMatchAllProperties(updatedCitaMedica);
    }

    @Test
    @Transactional
    void putNonExistingCitaMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaMedica.setId(longCount.incrementAndGet());

        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCitaMedicaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, citaMedicaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(citaMedicaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCitaMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaMedica.setId(longCount.incrementAndGet());

        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCitaMedicaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(citaMedicaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCitaMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaMedica.setId(longCount.incrementAndGet());

        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCitaMedicaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCitaMedicaWithPatch() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the citaMedica using partial update
        CitaMedica partialUpdatedCitaMedica = new CitaMedica();
        partialUpdatedCitaMedica.setId(citaMedica.getId());

        partialUpdatedCitaMedica
            .motivoConsulta(UPDATED_MOTIVO_CONSULTA)
            .precioConsulta(UPDATED_PRECIO_CONSULTA)
            .estado(UPDATED_ESTADO)
            .fechaHoraLlegada(UPDATED_FECHA_HORA_LLEGADA)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restCitaMedicaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCitaMedica.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCitaMedica))
            )
            .andExpect(status().isOk());

        // Validate the CitaMedica in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCitaMedicaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCitaMedica, citaMedica),
            getPersistedCitaMedica(citaMedica)
        );
    }

    @Test
    @Transactional
    void fullUpdateCitaMedicaWithPatch() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the citaMedica using partial update
        CitaMedica partialUpdatedCitaMedica = new CitaMedica();
        partialUpdatedCitaMedica.setId(citaMedica.getId());

        partialUpdatedCitaMedica
            .codigoCita(UPDATED_CODIGO_CITA)
            .fechaHoraCita(UPDATED_FECHA_HORA_CITA)
            .motivoConsulta(UPDATED_MOTIVO_CONSULTA)
            .precioConsulta(UPDATED_PRECIO_CONSULTA)
            .estado(UPDATED_ESTADO)
            .fechaHoraLlegada(UPDATED_FECHA_HORA_LLEGADA)
            .observacionCancelacion(UPDATED_OBSERVACION_CANCELACION)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restCitaMedicaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCitaMedica.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCitaMedica))
            )
            .andExpect(status().isOk());

        // Validate the CitaMedica in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCitaMedicaUpdatableFieldsEquals(partialUpdatedCitaMedica, getPersistedCitaMedica(partialUpdatedCitaMedica));
    }

    @Test
    @Transactional
    void patchNonExistingCitaMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaMedica.setId(longCount.incrementAndGet());

        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCitaMedicaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, citaMedicaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(citaMedicaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCitaMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaMedica.setId(longCount.incrementAndGet());

        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCitaMedicaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(citaMedicaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCitaMedica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        citaMedica.setId(longCount.incrementAndGet());

        // Create the CitaMedica
        CitaMedicaDTO citaMedicaDTO = citaMedicaMapper.toDto(citaMedica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCitaMedicaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(citaMedicaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CitaMedica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCitaMedica() throws Exception {
        // Initialize the database
        insertedCitaMedica = citaMedicaRepository.saveAndFlush(citaMedica);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the citaMedica
        restCitaMedicaMockMvc
            .perform(delete(ENTITY_API_URL_ID, citaMedica.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return citaMedicaRepository.count();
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

    protected CitaMedica getPersistedCitaMedica(CitaMedica citaMedica) {
        return citaMedicaRepository.findById(citaMedica.getId()).orElseThrow();
    }

    protected void assertPersistedCitaMedicaToMatchAllProperties(CitaMedica expectedCitaMedica) {
        assertCitaMedicaAllPropertiesEquals(expectedCitaMedica, getPersistedCitaMedica(expectedCitaMedica));
    }

    protected void assertPersistedCitaMedicaToMatchUpdatableProperties(CitaMedica expectedCitaMedica) {
        assertCitaMedicaAllUpdatablePropertiesEquals(expectedCitaMedica, getPersistedCitaMedica(expectedCitaMedica));
    }
}
