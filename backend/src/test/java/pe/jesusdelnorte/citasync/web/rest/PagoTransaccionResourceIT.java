package pe.jesusdelnorte.citasync.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static pe.jesusdelnorte.citasync.domain.PagoTransaccionAsserts.*;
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
import pe.jesusdelnorte.citasync.domain.PagoTransaccion;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoPago;
import pe.jesusdelnorte.citasync.domain.enumeration.MetodoPago;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoComprobante;
import pe.jesusdelnorte.citasync.repository.PagoTransaccionRepository;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.service.PagoTransaccionService;
import pe.jesusdelnorte.citasync.service.dto.PagoTransaccionDTO;
import pe.jesusdelnorte.citasync.service.mapper.PagoTransaccionMapper;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link PagoTransaccionResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser(authorities = AuthoritiesConstants.ADMIN)
class PagoTransaccionResourceIT {

    private static final String DEFAULT_CODIGO_TRANSACCION = "TXN-73367776-85419";
    private static final String UPDATED_CODIGO_TRANSACCION = "TXN-02004911-23891";

    private static final BigDecimal DEFAULT_MONTO_TOTAL = new BigDecimal(1);
    private static final BigDecimal UPDATED_MONTO_TOTAL = new BigDecimal(2);

    private static final MetodoPago DEFAULT_METODO_PAGO = MetodoPago.YAPE;
    private static final MetodoPago UPDATED_METODO_PAGO = MetodoPago.PLIN;

    private static final EstadoPago DEFAULT_ESTADO_PAGO = EstadoPago.PAGADO;
    private static final EstadoPago UPDATED_ESTADO_PAGO = EstadoPago.ANULADO;

    private static final String DEFAULT_NUMERO_OPERACION = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO_OPERACION = "BBBBBBBBBB";

    private static final TipoComprobante DEFAULT_TIPO_COMPROBANTE = TipoComprobante.BOLETA;
    private static final TipoComprobante UPDATED_TIPO_COMPROBANTE = TipoComprobante.FACTURA;

    private static final String DEFAULT_NUMERO_COMPROBANTE = "F234-75135723";
    private static final String UPDATED_NUMERO_COMPROBANTE = "B798-551823";

    private static final String DEFAULT_RUC_CLIENTE = "10401662627";
    private static final String UPDATED_RUC_CLIENTE = "17107512162";

    private static final String DEFAULT_RAZON_SOCIAL_CLIENTE = "AAAAAAAAAA";
    private static final String UPDATED_RAZON_SOCIAL_CLIENTE = "BBBBBBBBBB";

    private static final String DEFAULT_MOTIVO_ANULACION = "AAAAAAAAAA";
    private static final String UPDATED_MOTIVO_ANULACION = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_HORA_PAGO = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_HORA_PAGO = Instant.ofEpochMilli(1701899113661L);

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_CREACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_CREACION = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.ofEpochMilli(1701899113661L);

    private static final String DEFAULT_USUARIO_ACTUALIZACION = "AAAAAAAAAA";
    private static final String UPDATED_USUARIO_ACTUALIZACION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/admin/pago-transaccions";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PagoTransaccionRepository pagoTransaccionRepository;

    @Mock
    private PagoTransaccionRepository pagoTransaccionRepositoryMock;

    @Autowired
    private PagoTransaccionMapper pagoTransaccionMapper;

    @Mock
    private PagoTransaccionService pagoTransaccionServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPagoTransaccionMockMvc;

    private PagoTransaccion pagoTransaccion;

    private PagoTransaccion insertedPagoTransaccion;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PagoTransaccion createEntity(EntityManager em) {
        PagoTransaccion pagoTransaccion = new PagoTransaccion()
            .codigoTransaccion(DEFAULT_CODIGO_TRANSACCION)
            .montoTotal(DEFAULT_MONTO_TOTAL)
            .metodoPago(DEFAULT_METODO_PAGO)
            .estadoPago(DEFAULT_ESTADO_PAGO)
            .numeroOperacion(DEFAULT_NUMERO_OPERACION)
            .tipoComprobante(DEFAULT_TIPO_COMPROBANTE)
            .numeroComprobante(DEFAULT_NUMERO_COMPROBANTE)
            .rucCliente(DEFAULT_RUC_CLIENTE)
            .razonSocialCliente(DEFAULT_RAZON_SOCIAL_CLIENTE)
            .motivoAnulacion(DEFAULT_MOTIVO_ANULACION)
            .fechaHoraPago(DEFAULT_FECHA_HORA_PAGO)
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
        pagoTransaccion.setCita(citaMedica);
        return pagoTransaccion;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PagoTransaccion createUpdatedEntity(EntityManager em) {
        PagoTransaccion updatedPagoTransaccion = new PagoTransaccion()
            .codigoTransaccion(UPDATED_CODIGO_TRANSACCION)
            .montoTotal(UPDATED_MONTO_TOTAL)
            .metodoPago(UPDATED_METODO_PAGO)
            .estadoPago(UPDATED_ESTADO_PAGO)
            .numeroOperacion(UPDATED_NUMERO_OPERACION)
            .tipoComprobante(UPDATED_TIPO_COMPROBANTE)
            .numeroComprobante(UPDATED_NUMERO_COMPROBANTE)
            .rucCliente(UPDATED_RUC_CLIENTE)
            .razonSocialCliente(UPDATED_RAZON_SOCIAL_CLIENTE)
            .motivoAnulacion(UPDATED_MOTIVO_ANULACION)
            .fechaHoraPago(UPDATED_FECHA_HORA_PAGO)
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
        updatedPagoTransaccion.setCita(citaMedica);
        return updatedPagoTransaccion;
    }

    @BeforeEach
    void initTest() {
        pagoTransaccion = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedPagoTransaccion != null) {
            pagoTransaccionRepository.delete(insertedPagoTransaccion);
            insertedPagoTransaccion = null;
        }
    }

    @Test
    @Transactional
    void createPagoTransaccion() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the PagoTransaccion
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);
        var returnedPagoTransaccionDTO = om.readValue(
            restPagoTransaccionMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pagoTransaccionDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PagoTransaccionDTO.class
        );

        // Validate the PagoTransaccion in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPagoTransaccion = pagoTransaccionMapper.toEntity(returnedPagoTransaccionDTO);
        assertPagoTransaccionUpdatableFieldsEquals(returnedPagoTransaccion, getPersistedPagoTransaccion(returnedPagoTransaccion));

        insertedPagoTransaccion = returnedPagoTransaccion;
    }

    @Test
    @Transactional
    void createPagoTransaccionWithExistingId() throws Exception {
        // Create the PagoTransaccion with an existing ID
        pagoTransaccion.setId(1L);
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPagoTransaccionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pagoTransaccionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PagoTransaccion in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodigoTransaccionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pagoTransaccion.setCodigoTransaccion(null);

        // Create the PagoTransaccion, which fails.
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        restPagoTransaccionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pagoTransaccionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMontoTotalIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pagoTransaccion.setMontoTotal(null);

        // Create the PagoTransaccion, which fails.
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        restPagoTransaccionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pagoTransaccionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMetodoPagoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pagoTransaccion.setMetodoPago(null);

        // Create the PagoTransaccion, which fails.
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        restPagoTransaccionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pagoTransaccionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoPagoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pagoTransaccion.setEstadoPago(null);

        // Create the PagoTransaccion, which fails.
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        restPagoTransaccionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pagoTransaccionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTipoComprobanteIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pagoTransaccion.setTipoComprobante(null);

        // Create the PagoTransaccion, which fails.
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        restPagoTransaccionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pagoTransaccionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNumeroComprobanteIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pagoTransaccion.setNumeroComprobante(null);

        // Create the PagoTransaccion, which fails.
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        restPagoTransaccionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pagoTransaccionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaHoraPagoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pagoTransaccion.setFechaHoraPago(null);

        // Create the PagoTransaccion, which fails.
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        restPagoTransaccionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pagoTransaccionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllPagoTransaccions() throws Exception {
        // Initialize the database
        insertedPagoTransaccion = pagoTransaccionRepository.saveAndFlush(pagoTransaccion);

        // Get all the pagoTransaccionList
        restPagoTransaccionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(pagoTransaccion.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigoTransaccion").value(hasItem(DEFAULT_CODIGO_TRANSACCION)))
            .andExpect(jsonPath("$.[*].montoTotal").value(hasItem(sameNumber(DEFAULT_MONTO_TOTAL))))
            .andExpect(jsonPath("$.[*].metodoPago").value(hasItem(TestUtil.jsonEnum(DEFAULT_METODO_PAGO))))
            .andExpect(jsonPath("$.[*].estadoPago").value(hasItem(TestUtil.jsonEnum(DEFAULT_ESTADO_PAGO))))
            .andExpect(jsonPath("$.[*].numeroOperacion").value(hasItem(DEFAULT_NUMERO_OPERACION)))
            .andExpect(jsonPath("$.[*].tipoComprobante").value(hasItem(TestUtil.jsonEnum(DEFAULT_TIPO_COMPROBANTE))))
            .andExpect(jsonPath("$.[*].numeroComprobante").value(hasItem(DEFAULT_NUMERO_COMPROBANTE)))
            .andExpect(jsonPath("$.[*].rucCliente").value(hasItem(DEFAULT_RUC_CLIENTE)))
            .andExpect(jsonPath("$.[*].razonSocialCliente").value(hasItem(DEFAULT_RAZON_SOCIAL_CLIENTE)))
            .andExpect(jsonPath("$.[*].motivoAnulacion").value(hasItem(DEFAULT_MOTIVO_ANULACION)))
            .andExpect(jsonPath("$.[*].fechaHoraPago").value(hasItem(DEFAULT_FECHA_HORA_PAGO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPagoTransaccionsWithEagerRelationshipsIsEnabled() throws Exception {
        when(pagoTransaccionServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restPagoTransaccionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(pagoTransaccionServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPagoTransaccionsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(pagoTransaccionServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restPagoTransaccionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(pagoTransaccionRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getPagoTransaccion() throws Exception {
        // Initialize the database
        insertedPagoTransaccion = pagoTransaccionRepository.saveAndFlush(pagoTransaccion);

        // Get the pagoTransaccion
        restPagoTransaccionMockMvc
            .perform(get(ENTITY_API_URL_ID, pagoTransaccion.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(pagoTransaccion.getId().intValue()))
            .andExpect(jsonPath("$.codigoTransaccion").value(DEFAULT_CODIGO_TRANSACCION))
            .andExpect(jsonPath("$.montoTotal").value(sameNumber(DEFAULT_MONTO_TOTAL)))
            .andExpect(jsonPath("$.metodoPago").value(TestUtil.jsonEnum(DEFAULT_METODO_PAGO)))
            .andExpect(jsonPath("$.estadoPago").value(TestUtil.jsonEnum(DEFAULT_ESTADO_PAGO)))
            .andExpect(jsonPath("$.numeroOperacion").value(DEFAULT_NUMERO_OPERACION))
            .andExpect(jsonPath("$.tipoComprobante").value(TestUtil.jsonEnum(DEFAULT_TIPO_COMPROBANTE)))
            .andExpect(jsonPath("$.numeroComprobante").value(DEFAULT_NUMERO_COMPROBANTE))
            .andExpect(jsonPath("$.rucCliente").value(DEFAULT_RUC_CLIENTE))
            .andExpect(jsonPath("$.razonSocialCliente").value(DEFAULT_RAZON_SOCIAL_CLIENTE))
            .andExpect(jsonPath("$.motivoAnulacion").value(DEFAULT_MOTIVO_ANULACION))
            .andExpect(jsonPath("$.fechaHoraPago").value(DEFAULT_FECHA_HORA_PAGO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingPagoTransaccion() throws Exception {
        // Get the pagoTransaccion
        restPagoTransaccionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPagoTransaccion() throws Exception {
        // Initialize the database
        insertedPagoTransaccion = pagoTransaccionRepository.saveAndFlush(pagoTransaccion);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the pagoTransaccion
        PagoTransaccion updatedPagoTransaccion = pagoTransaccionRepository.findById(pagoTransaccion.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPagoTransaccion are not directly saved in db
        em.detach(updatedPagoTransaccion);
        updatedPagoTransaccion
            .codigoTransaccion(UPDATED_CODIGO_TRANSACCION)
            .montoTotal(UPDATED_MONTO_TOTAL)
            .metodoPago(UPDATED_METODO_PAGO)
            .estadoPago(UPDATED_ESTADO_PAGO)
            .numeroOperacion(UPDATED_NUMERO_OPERACION)
            .tipoComprobante(UPDATED_TIPO_COMPROBANTE)
            .numeroComprobante(UPDATED_NUMERO_COMPROBANTE)
            .rucCliente(UPDATED_RUC_CLIENTE)
            .razonSocialCliente(UPDATED_RAZON_SOCIAL_CLIENTE)
            .motivoAnulacion(UPDATED_MOTIVO_ANULACION)
            .fechaHoraPago(UPDATED_FECHA_HORA_PAGO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(updatedPagoTransaccion);

        restPagoTransaccionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, pagoTransaccionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(pagoTransaccionDTO))
            )
            .andExpect(status().isOk());

        // Validate the PagoTransaccion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPagoTransaccionToMatchAllProperties(updatedPagoTransaccion);
    }

    @Test
    @Transactional
    void putNonExistingPagoTransaccion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pagoTransaccion.setId(longCount.incrementAndGet());

        // Create the PagoTransaccion
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPagoTransaccionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, pagoTransaccionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(pagoTransaccionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PagoTransaccion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPagoTransaccion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pagoTransaccion.setId(longCount.incrementAndGet());

        // Create the PagoTransaccion
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPagoTransaccionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(pagoTransaccionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PagoTransaccion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPagoTransaccion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pagoTransaccion.setId(longCount.incrementAndGet());

        // Create the PagoTransaccion
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPagoTransaccionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pagoTransaccionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PagoTransaccion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePagoTransaccionWithPatch() throws Exception {
        // Initialize the database
        insertedPagoTransaccion = pagoTransaccionRepository.saveAndFlush(pagoTransaccion);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the pagoTransaccion using partial update
        PagoTransaccion partialUpdatedPagoTransaccion = new PagoTransaccion();
        partialUpdatedPagoTransaccion.setId(pagoTransaccion.getId());

        partialUpdatedPagoTransaccion
            .codigoTransaccion(UPDATED_CODIGO_TRANSACCION)
            .metodoPago(UPDATED_METODO_PAGO)
            .numeroOperacion(UPDATED_NUMERO_OPERACION)
            .tipoComprobante(UPDATED_TIPO_COMPROBANTE)
            .numeroComprobante(UPDATED_NUMERO_COMPROBANTE)
            .rucCliente(UPDATED_RUC_CLIENTE)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restPagoTransaccionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPagoTransaccion.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPagoTransaccion))
            )
            .andExpect(status().isOk());

        // Validate the PagoTransaccion in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPagoTransaccionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedPagoTransaccion, pagoTransaccion),
            getPersistedPagoTransaccion(pagoTransaccion)
        );
    }

    @Test
    @Transactional
    void fullUpdatePagoTransaccionWithPatch() throws Exception {
        // Initialize the database
        insertedPagoTransaccion = pagoTransaccionRepository.saveAndFlush(pagoTransaccion);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the pagoTransaccion using partial update
        PagoTransaccion partialUpdatedPagoTransaccion = new PagoTransaccion();
        partialUpdatedPagoTransaccion.setId(pagoTransaccion.getId());

        partialUpdatedPagoTransaccion
            .codigoTransaccion(UPDATED_CODIGO_TRANSACCION)
            .montoTotal(UPDATED_MONTO_TOTAL)
            .metodoPago(UPDATED_METODO_PAGO)
            .estadoPago(UPDATED_ESTADO_PAGO)
            .numeroOperacion(UPDATED_NUMERO_OPERACION)
            .tipoComprobante(UPDATED_TIPO_COMPROBANTE)
            .numeroComprobante(UPDATED_NUMERO_COMPROBANTE)
            .rucCliente(UPDATED_RUC_CLIENTE)
            .razonSocialCliente(UPDATED_RAZON_SOCIAL_CLIENTE)
            .motivoAnulacion(UPDATED_MOTIVO_ANULACION)
            .fechaHoraPago(UPDATED_FECHA_HORA_PAGO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restPagoTransaccionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPagoTransaccion.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPagoTransaccion))
            )
            .andExpect(status().isOk());

        // Validate the PagoTransaccion in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPagoTransaccionUpdatableFieldsEquals(
            partialUpdatedPagoTransaccion,
            getPersistedPagoTransaccion(partialUpdatedPagoTransaccion)
        );
    }

    @Test
    @Transactional
    void patchNonExistingPagoTransaccion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pagoTransaccion.setId(longCount.incrementAndGet());

        // Create the PagoTransaccion
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPagoTransaccionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, pagoTransaccionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(pagoTransaccionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PagoTransaccion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPagoTransaccion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pagoTransaccion.setId(longCount.incrementAndGet());

        // Create the PagoTransaccion
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPagoTransaccionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(pagoTransaccionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PagoTransaccion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPagoTransaccion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pagoTransaccion.setId(longCount.incrementAndGet());

        // Create the PagoTransaccion
        PagoTransaccionDTO pagoTransaccionDTO = pagoTransaccionMapper.toDto(pagoTransaccion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPagoTransaccionMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(pagoTransaccionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PagoTransaccion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePagoTransaccion() throws Exception {
        // Initialize the database
        insertedPagoTransaccion = pagoTransaccionRepository.saveAndFlush(pagoTransaccion);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the pagoTransaccion
        restPagoTransaccionMockMvc
            .perform(delete(ENTITY_API_URL_ID, pagoTransaccion.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return pagoTransaccionRepository.count();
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

    protected PagoTransaccion getPersistedPagoTransaccion(PagoTransaccion pagoTransaccion) {
        return pagoTransaccionRepository.findById(pagoTransaccion.getId()).orElseThrow();
    }

    protected void assertPersistedPagoTransaccionToMatchAllProperties(PagoTransaccion expectedPagoTransaccion) {
        assertPagoTransaccionAllPropertiesEquals(expectedPagoTransaccion, getPersistedPagoTransaccion(expectedPagoTransaccion));
    }

    protected void assertPersistedPagoTransaccionToMatchUpdatableProperties(PagoTransaccion expectedPagoTransaccion) {
        assertPagoTransaccionAllUpdatablePropertiesEquals(expectedPagoTransaccion, getPersistedPagoTransaccion(expectedPagoTransaccion));
    }
}
