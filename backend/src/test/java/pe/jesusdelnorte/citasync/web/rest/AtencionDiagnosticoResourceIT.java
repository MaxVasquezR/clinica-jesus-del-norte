package pe.jesusdelnorte.citasync.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static pe.jesusdelnorte.citasync.domain.AtencionDiagnosticoAsserts.*;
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
import pe.jesusdelnorte.citasync.domain.AtencionDiagnostico;
import pe.jesusdelnorte.citasync.domain.AtencionMedica;
import pe.jesusdelnorte.citasync.domain.Cie10;
import pe.jesusdelnorte.citasync.repository.AtencionDiagnosticoRepository;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.service.AtencionDiagnosticoService;
import pe.jesusdelnorte.citasync.service.dto.AtencionDiagnosticoDTO;
import pe.jesusdelnorte.citasync.service.mapper.AtencionDiagnosticoMapper;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link AtencionDiagnosticoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser(authorities = AuthoritiesConstants.ADMIN)
class AtencionDiagnosticoResourceIT {

    private static final Boolean DEFAULT_PRINCIPAL = false;
    private static final Boolean UPDATED_PRINCIPAL = true;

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

    private static final String ENTITY_API_URL = "/api/admin/atencion-diagnosticos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AtencionDiagnosticoRepository atencionDiagnosticoRepository;

    @Mock
    private AtencionDiagnosticoRepository atencionDiagnosticoRepositoryMock;

    @Autowired
    private AtencionDiagnosticoMapper atencionDiagnosticoMapper;

    @Mock
    private AtencionDiagnosticoService atencionDiagnosticoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAtencionDiagnosticoMockMvc;

    private AtencionDiagnostico atencionDiagnostico;

    private AtencionDiagnostico insertedAtencionDiagnostico;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AtencionDiagnostico createEntity(EntityManager em) {
        AtencionDiagnostico atencionDiagnostico = new AtencionDiagnostico()
            .principal(DEFAULT_PRINCIPAL)
            .observacion(DEFAULT_OBSERVACION)
            .fechaCreacion(DEFAULT_FECHA_CREACION)
            .usuarioCreacion(DEFAULT_USUARIO_CREACION)
            .fechaActualizacion(DEFAULT_FECHA_ACTUALIZACION)
            .usuarioActualizacion(DEFAULT_USUARIO_ACTUALIZACION);
        // Add required entity
        Cie10 cie10;
        if (TestUtil.findAll(em, Cie10.class).isEmpty()) {
            cie10 = Cie10ResourceIT.createEntity();
            em.persist(cie10);
            em.flush();
        } else {
            cie10 = TestUtil.findAll(em, Cie10.class).getFirst();
        }
        atencionDiagnostico.setCie10(cie10);
        // Add required entity
        AtencionMedica atencionMedica;
        if (TestUtil.findAll(em, AtencionMedica.class).isEmpty()) {
            atencionMedica = AtencionMedicaResourceIT.createEntity(em);
            em.persist(atencionMedica);
            em.flush();
        } else {
            atencionMedica = TestUtil.findAll(em, AtencionMedica.class).getFirst();
        }
        atencionDiagnostico.setAtencion(atencionMedica);
        return atencionDiagnostico;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AtencionDiagnostico createUpdatedEntity(EntityManager em) {
        AtencionDiagnostico updatedAtencionDiagnostico = new AtencionDiagnostico()
            .principal(UPDATED_PRINCIPAL)
            .observacion(UPDATED_OBSERVACION)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        // Add required entity
        Cie10 cie10;
        if (TestUtil.findAll(em, Cie10.class).isEmpty()) {
            cie10 = Cie10ResourceIT.createUpdatedEntity();
            em.persist(cie10);
            em.flush();
        } else {
            cie10 = TestUtil.findAll(em, Cie10.class).getFirst();
        }
        updatedAtencionDiagnostico.setCie10(cie10);
        // Add required entity
        AtencionMedica atencionMedica;
        if (TestUtil.findAll(em, AtencionMedica.class).isEmpty()) {
            atencionMedica = AtencionMedicaResourceIT.createUpdatedEntity(em);
            em.persist(atencionMedica);
            em.flush();
        } else {
            atencionMedica = TestUtil.findAll(em, AtencionMedica.class).getFirst();
        }
        updatedAtencionDiagnostico.setAtencion(atencionMedica);
        return updatedAtencionDiagnostico;
    }

    @BeforeEach
    void initTest() {
        atencionDiagnostico = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedAtencionDiagnostico != null) {
            atencionDiagnosticoRepository.delete(insertedAtencionDiagnostico);
            insertedAtencionDiagnostico = null;
        }
    }

    @Test
    @Transactional
    void createAtencionDiagnostico() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AtencionDiagnostico
        AtencionDiagnosticoDTO atencionDiagnosticoDTO = atencionDiagnosticoMapper.toDto(atencionDiagnostico);
        var returnedAtencionDiagnosticoDTO = om.readValue(
            restAtencionDiagnosticoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(atencionDiagnosticoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AtencionDiagnosticoDTO.class
        );

        // Validate the AtencionDiagnostico in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAtencionDiagnostico = atencionDiagnosticoMapper.toEntity(returnedAtencionDiagnosticoDTO);
        assertAtencionDiagnosticoUpdatableFieldsEquals(
            returnedAtencionDiagnostico,
            getPersistedAtencionDiagnostico(returnedAtencionDiagnostico)
        );

        insertedAtencionDiagnostico = returnedAtencionDiagnostico;
    }

    @Test
    @Transactional
    void createAtencionDiagnosticoWithExistingId() throws Exception {
        // Create the AtencionDiagnostico with an existing ID
        atencionDiagnostico.setId(1L);
        AtencionDiagnosticoDTO atencionDiagnosticoDTO = atencionDiagnosticoMapper.toDto(atencionDiagnostico);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAtencionDiagnosticoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(atencionDiagnosticoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AtencionDiagnostico in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPrincipalIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        atencionDiagnostico.setPrincipal(null);

        // Create the AtencionDiagnostico, which fails.
        AtencionDiagnosticoDTO atencionDiagnosticoDTO = atencionDiagnosticoMapper.toDto(atencionDiagnostico);

        restAtencionDiagnosticoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(atencionDiagnosticoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAtencionDiagnosticos() throws Exception {
        // Initialize the database
        insertedAtencionDiagnostico = atencionDiagnosticoRepository.saveAndFlush(atencionDiagnostico);

        // Get all the atencionDiagnosticoList
        restAtencionDiagnosticoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(atencionDiagnostico.getId().intValue())))
            .andExpect(jsonPath("$.[*].principal").value(hasItem(DEFAULT_PRINCIPAL)))
            .andExpect(jsonPath("$.[*].observacion").value(hasItem(DEFAULT_OBSERVACION)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllAtencionDiagnosticosWithEagerRelationshipsIsEnabled() throws Exception {
        when(atencionDiagnosticoServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restAtencionDiagnosticoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(atencionDiagnosticoServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllAtencionDiagnosticosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(atencionDiagnosticoServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restAtencionDiagnosticoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(atencionDiagnosticoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getAtencionDiagnostico() throws Exception {
        // Initialize the database
        insertedAtencionDiagnostico = atencionDiagnosticoRepository.saveAndFlush(atencionDiagnostico);

        // Get the atencionDiagnostico
        restAtencionDiagnosticoMockMvc
            .perform(get(ENTITY_API_URL_ID, atencionDiagnostico.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(atencionDiagnostico.getId().intValue()))
            .andExpect(jsonPath("$.principal").value(DEFAULT_PRINCIPAL))
            .andExpect(jsonPath("$.observacion").value(DEFAULT_OBSERVACION));
    }

    @Test
    @Transactional
    void getNonExistingAtencionDiagnostico() throws Exception {
        // Get the atencionDiagnostico
        restAtencionDiagnosticoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAtencionDiagnostico() throws Exception {
        // Initialize the database
        insertedAtencionDiagnostico = atencionDiagnosticoRepository.saveAndFlush(atencionDiagnostico);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the atencionDiagnostico
        AtencionDiagnostico updatedAtencionDiagnostico = atencionDiagnosticoRepository.findById(atencionDiagnostico.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAtencionDiagnostico are not directly saved in db
        em.detach(updatedAtencionDiagnostico);
        updatedAtencionDiagnostico
            .principal(UPDATED_PRINCIPAL)
            .observacion(UPDATED_OBSERVACION)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        AtencionDiagnosticoDTO atencionDiagnosticoDTO = atencionDiagnosticoMapper.toDto(updatedAtencionDiagnostico);

        restAtencionDiagnosticoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, atencionDiagnosticoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(atencionDiagnosticoDTO))
            )
            .andExpect(status().isOk());

        // Validate the AtencionDiagnostico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAtencionDiagnosticoToMatchAllProperties(updatedAtencionDiagnostico);
    }

    @Test
    @Transactional
    void putNonExistingAtencionDiagnostico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        atencionDiagnostico.setId(longCount.incrementAndGet());

        // Create the AtencionDiagnostico
        AtencionDiagnosticoDTO atencionDiagnosticoDTO = atencionDiagnosticoMapper.toDto(atencionDiagnostico);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAtencionDiagnosticoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, atencionDiagnosticoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(atencionDiagnosticoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AtencionDiagnostico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAtencionDiagnostico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        atencionDiagnostico.setId(longCount.incrementAndGet());

        // Create the AtencionDiagnostico
        AtencionDiagnosticoDTO atencionDiagnosticoDTO = atencionDiagnosticoMapper.toDto(atencionDiagnostico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAtencionDiagnosticoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(atencionDiagnosticoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AtencionDiagnostico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAtencionDiagnostico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        atencionDiagnostico.setId(longCount.incrementAndGet());

        // Create the AtencionDiagnostico
        AtencionDiagnosticoDTO atencionDiagnosticoDTO = atencionDiagnosticoMapper.toDto(atencionDiagnostico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAtencionDiagnosticoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(atencionDiagnosticoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AtencionDiagnostico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAtencionDiagnosticoWithPatch() throws Exception {
        // Initialize the database
        insertedAtencionDiagnostico = atencionDiagnosticoRepository.saveAndFlush(atencionDiagnostico);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the atencionDiagnostico using partial update
        AtencionDiagnostico partialUpdatedAtencionDiagnostico = new AtencionDiagnostico();
        partialUpdatedAtencionDiagnostico.setId(atencionDiagnostico.getId());

        partialUpdatedAtencionDiagnostico.usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restAtencionDiagnosticoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAtencionDiagnostico.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAtencionDiagnostico))
            )
            .andExpect(status().isOk());

        // Validate the AtencionDiagnostico in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAtencionDiagnosticoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAtencionDiagnostico, atencionDiagnostico),
            getPersistedAtencionDiagnostico(atencionDiagnostico)
        );
    }

    @Test
    @Transactional
    void fullUpdateAtencionDiagnosticoWithPatch() throws Exception {
        // Initialize the database
        insertedAtencionDiagnostico = atencionDiagnosticoRepository.saveAndFlush(atencionDiagnostico);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the atencionDiagnostico using partial update
        AtencionDiagnostico partialUpdatedAtencionDiagnostico = new AtencionDiagnostico();
        partialUpdatedAtencionDiagnostico.setId(atencionDiagnostico.getId());

        partialUpdatedAtencionDiagnostico
            .principal(UPDATED_PRINCIPAL)
            .observacion(UPDATED_OBSERVACION)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restAtencionDiagnosticoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAtencionDiagnostico.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAtencionDiagnostico))
            )
            .andExpect(status().isOk());

        // Validate the AtencionDiagnostico in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAtencionDiagnosticoUpdatableFieldsEquals(
            partialUpdatedAtencionDiagnostico,
            getPersistedAtencionDiagnostico(partialUpdatedAtencionDiagnostico)
        );
    }

    @Test
    @Transactional
    void patchNonExistingAtencionDiagnostico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        atencionDiagnostico.setId(longCount.incrementAndGet());

        // Create the AtencionDiagnostico
        AtencionDiagnosticoDTO atencionDiagnosticoDTO = atencionDiagnosticoMapper.toDto(atencionDiagnostico);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAtencionDiagnosticoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, atencionDiagnosticoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(atencionDiagnosticoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AtencionDiagnostico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAtencionDiagnostico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        atencionDiagnostico.setId(longCount.incrementAndGet());

        // Create the AtencionDiagnostico
        AtencionDiagnosticoDTO atencionDiagnosticoDTO = atencionDiagnosticoMapper.toDto(atencionDiagnostico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAtencionDiagnosticoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(atencionDiagnosticoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AtencionDiagnostico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAtencionDiagnostico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        atencionDiagnostico.setId(longCount.incrementAndGet());

        // Create the AtencionDiagnostico
        AtencionDiagnosticoDTO atencionDiagnosticoDTO = atencionDiagnosticoMapper.toDto(atencionDiagnostico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAtencionDiagnosticoMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(atencionDiagnosticoDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AtencionDiagnostico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAtencionDiagnostico() throws Exception {
        // Initialize the database
        insertedAtencionDiagnostico = atencionDiagnosticoRepository.saveAndFlush(atencionDiagnostico);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the atencionDiagnostico
        restAtencionDiagnosticoMockMvc
            .perform(delete(ENTITY_API_URL_ID, atencionDiagnostico.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return atencionDiagnosticoRepository.count();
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

    protected AtencionDiagnostico getPersistedAtencionDiagnostico(AtencionDiagnostico atencionDiagnostico) {
        return atencionDiagnosticoRepository.findById(atencionDiagnostico.getId()).orElseThrow();
    }

    protected void assertPersistedAtencionDiagnosticoToMatchAllProperties(AtencionDiagnostico expectedAtencionDiagnostico) {
        assertAtencionDiagnosticoAllPropertiesEquals(
            expectedAtencionDiagnostico,
            getPersistedAtencionDiagnostico(expectedAtencionDiagnostico)
        );
    }

    protected void assertPersistedAtencionDiagnosticoToMatchUpdatableProperties(AtencionDiagnostico expectedAtencionDiagnostico) {
        assertAtencionDiagnosticoAllUpdatablePropertiesEquals(
            expectedAtencionDiagnostico,
            getPersistedAtencionDiagnostico(expectedAtencionDiagnostico)
        );
    }
}
