package pe.jesusdelnorte.citasync.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static pe.jesusdelnorte.citasync.domain.MedicoEspecialidadAsserts.*;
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
import pe.jesusdelnorte.citasync.domain.Especialidad;
import pe.jesusdelnorte.citasync.domain.Medico;
import pe.jesusdelnorte.citasync.domain.MedicoEspecialidad;
import pe.jesusdelnorte.citasync.repository.MedicoEspecialidadRepository;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.service.MedicoEspecialidadService;
import pe.jesusdelnorte.citasync.service.dto.MedicoEspecialidadDTO;
import pe.jesusdelnorte.citasync.service.mapper.MedicoEspecialidadMapper;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link MedicoEspecialidadResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser(authorities = AuthoritiesConstants.ADMIN)
class MedicoEspecialidadResourceIT {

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

    private static final String ENTITY_API_URL = "/api/admin/medico-especialidads";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MedicoEspecialidadRepository medicoEspecialidadRepository;

    @Mock
    private MedicoEspecialidadRepository medicoEspecialidadRepositoryMock;

    @Autowired
    private MedicoEspecialidadMapper medicoEspecialidadMapper;

    @Mock
    private MedicoEspecialidadService medicoEspecialidadServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMedicoEspecialidadMockMvc;

    private MedicoEspecialidad medicoEspecialidad;

    private MedicoEspecialidad insertedMedicoEspecialidad;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MedicoEspecialidad createEntity(EntityManager em) {
        MedicoEspecialidad medicoEspecialidad = new MedicoEspecialidad()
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
        medicoEspecialidad.setMedico(medico);
        // Add required entity
        Especialidad especialidad;
        if (TestUtil.findAll(em, Especialidad.class).isEmpty()) {
            especialidad = EspecialidadResourceIT.createEntity();
            em.persist(especialidad);
            em.flush();
        } else {
            especialidad = TestUtil.findAll(em, Especialidad.class).getFirst();
        }
        medicoEspecialidad.setEspecialidad(especialidad);
        return medicoEspecialidad;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MedicoEspecialidad createUpdatedEntity(EntityManager em) {
        MedicoEspecialidad updatedMedicoEspecialidad = new MedicoEspecialidad()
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
        updatedMedicoEspecialidad.setMedico(medico);
        // Add required entity
        Especialidad especialidad;
        if (TestUtil.findAll(em, Especialidad.class).isEmpty()) {
            especialidad = EspecialidadResourceIT.createUpdatedEntity();
            em.persist(especialidad);
            em.flush();
        } else {
            especialidad = TestUtil.findAll(em, Especialidad.class).getFirst();
        }
        updatedMedicoEspecialidad.setEspecialidad(especialidad);
        return updatedMedicoEspecialidad;
    }

    @BeforeEach
    void initTest() {
        medicoEspecialidad = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMedicoEspecialidad != null) {
            medicoEspecialidadRepository.delete(insertedMedicoEspecialidad);
            insertedMedicoEspecialidad = null;
        }
    }

    @Test
    @Transactional
    void createMedicoEspecialidad() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MedicoEspecialidad
        MedicoEspecialidadDTO medicoEspecialidadDTO = medicoEspecialidadMapper.toDto(medicoEspecialidad);
        var returnedMedicoEspecialidadDTO = om.readValue(
            restMedicoEspecialidadMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(medicoEspecialidadDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MedicoEspecialidadDTO.class
        );

        // Validate the MedicoEspecialidad in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMedicoEspecialidad = medicoEspecialidadMapper.toEntity(returnedMedicoEspecialidadDTO);
        assertMedicoEspecialidadUpdatableFieldsEquals(
            returnedMedicoEspecialidad,
            getPersistedMedicoEspecialidad(returnedMedicoEspecialidad)
        );

        insertedMedicoEspecialidad = returnedMedicoEspecialidad;
    }

    @Test
    @Transactional
    void createMedicoEspecialidadWithExistingId() throws Exception {
        // Create the MedicoEspecialidad with an existing ID
        medicoEspecialidad.setId(1L);
        MedicoEspecialidadDTO medicoEspecialidadDTO = medicoEspecialidadMapper.toDto(medicoEspecialidad);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMedicoEspecialidadMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(medicoEspecialidadDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MedicoEspecialidad in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkActivoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        medicoEspecialidad.setActivo(null);

        // Create the MedicoEspecialidad, which fails.
        MedicoEspecialidadDTO medicoEspecialidadDTO = medicoEspecialidadMapper.toDto(medicoEspecialidad);

        restMedicoEspecialidadMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(medicoEspecialidadDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMedicoEspecialidads() throws Exception {
        // Initialize the database
        insertedMedicoEspecialidad = medicoEspecialidadRepository.saveAndFlush(medicoEspecialidad);

        // Get all the medicoEspecialidadList
        restMedicoEspecialidadMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(medicoEspecialidad.getId().intValue())))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMedicoEspecialidadsWithEagerRelationshipsIsEnabled() throws Exception {
        when(medicoEspecialidadServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMedicoEspecialidadMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(medicoEspecialidadServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMedicoEspecialidadsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(medicoEspecialidadServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMedicoEspecialidadMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(medicoEspecialidadRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMedicoEspecialidad() throws Exception {
        // Initialize the database
        insertedMedicoEspecialidad = medicoEspecialidadRepository.saveAndFlush(medicoEspecialidad);

        // Get the medicoEspecialidad
        restMedicoEspecialidadMockMvc
            .perform(get(ENTITY_API_URL_ID, medicoEspecialidad.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(medicoEspecialidad.getId().intValue()))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO));
    }

    @Test
    @Transactional
    void getNonExistingMedicoEspecialidad() throws Exception {
        // Get the medicoEspecialidad
        restMedicoEspecialidadMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMedicoEspecialidad() throws Exception {
        // Initialize the database
        insertedMedicoEspecialidad = medicoEspecialidadRepository.saveAndFlush(medicoEspecialidad);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the medicoEspecialidad
        MedicoEspecialidad updatedMedicoEspecialidad = medicoEspecialidadRepository.findById(medicoEspecialidad.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMedicoEspecialidad are not directly saved in db
        em.detach(updatedMedicoEspecialidad);
        updatedMedicoEspecialidad
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        MedicoEspecialidadDTO medicoEspecialidadDTO = medicoEspecialidadMapper.toDto(updatedMedicoEspecialidad);

        restMedicoEspecialidadMockMvc
            .perform(
                put(ENTITY_API_URL_ID, medicoEspecialidadDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(medicoEspecialidadDTO))
            )
            .andExpect(status().isOk());

        // Validate the MedicoEspecialidad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMedicoEspecialidadToMatchAllProperties(updatedMedicoEspecialidad);
    }

    @Test
    @Transactional
    void putNonExistingMedicoEspecialidad() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        medicoEspecialidad.setId(longCount.incrementAndGet());

        // Create the MedicoEspecialidad
        MedicoEspecialidadDTO medicoEspecialidadDTO = medicoEspecialidadMapper.toDto(medicoEspecialidad);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMedicoEspecialidadMockMvc
            .perform(
                put(ENTITY_API_URL_ID, medicoEspecialidadDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(medicoEspecialidadDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MedicoEspecialidad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMedicoEspecialidad() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        medicoEspecialidad.setId(longCount.incrementAndGet());

        // Create the MedicoEspecialidad
        MedicoEspecialidadDTO medicoEspecialidadDTO = medicoEspecialidadMapper.toDto(medicoEspecialidad);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMedicoEspecialidadMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(medicoEspecialidadDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MedicoEspecialidad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMedicoEspecialidad() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        medicoEspecialidad.setId(longCount.incrementAndGet());

        // Create the MedicoEspecialidad
        MedicoEspecialidadDTO medicoEspecialidadDTO = medicoEspecialidadMapper.toDto(medicoEspecialidad);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMedicoEspecialidadMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(medicoEspecialidadDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MedicoEspecialidad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMedicoEspecialidadWithPatch() throws Exception {
        // Initialize the database
        insertedMedicoEspecialidad = medicoEspecialidadRepository.saveAndFlush(medicoEspecialidad);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the medicoEspecialidad using partial update
        MedicoEspecialidad partialUpdatedMedicoEspecialidad = new MedicoEspecialidad();
        partialUpdatedMedicoEspecialidad.setId(medicoEspecialidad.getId());

        partialUpdatedMedicoEspecialidad
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restMedicoEspecialidadMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMedicoEspecialidad.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMedicoEspecialidad))
            )
            .andExpect(status().isOk());

        // Validate the MedicoEspecialidad in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMedicoEspecialidadUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMedicoEspecialidad, medicoEspecialidad),
            getPersistedMedicoEspecialidad(medicoEspecialidad)
        );
    }

    @Test
    @Transactional
    void fullUpdateMedicoEspecialidadWithPatch() throws Exception {
        // Initialize the database
        insertedMedicoEspecialidad = medicoEspecialidadRepository.saveAndFlush(medicoEspecialidad);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the medicoEspecialidad using partial update
        MedicoEspecialidad partialUpdatedMedicoEspecialidad = new MedicoEspecialidad();
        partialUpdatedMedicoEspecialidad.setId(medicoEspecialidad.getId());

        partialUpdatedMedicoEspecialidad
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restMedicoEspecialidadMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMedicoEspecialidad.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMedicoEspecialidad))
            )
            .andExpect(status().isOk());

        // Validate the MedicoEspecialidad in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMedicoEspecialidadUpdatableFieldsEquals(
            partialUpdatedMedicoEspecialidad,
            getPersistedMedicoEspecialidad(partialUpdatedMedicoEspecialidad)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMedicoEspecialidad() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        medicoEspecialidad.setId(longCount.incrementAndGet());

        // Create the MedicoEspecialidad
        MedicoEspecialidadDTO medicoEspecialidadDTO = medicoEspecialidadMapper.toDto(medicoEspecialidad);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMedicoEspecialidadMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, medicoEspecialidadDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(medicoEspecialidadDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MedicoEspecialidad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMedicoEspecialidad() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        medicoEspecialidad.setId(longCount.incrementAndGet());

        // Create the MedicoEspecialidad
        MedicoEspecialidadDTO medicoEspecialidadDTO = medicoEspecialidadMapper.toDto(medicoEspecialidad);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMedicoEspecialidadMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(medicoEspecialidadDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MedicoEspecialidad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMedicoEspecialidad() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        medicoEspecialidad.setId(longCount.incrementAndGet());

        // Create the MedicoEspecialidad
        MedicoEspecialidadDTO medicoEspecialidadDTO = medicoEspecialidadMapper.toDto(medicoEspecialidad);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMedicoEspecialidadMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(medicoEspecialidadDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MedicoEspecialidad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMedicoEspecialidad() throws Exception {
        // Initialize the database
        insertedMedicoEspecialidad = medicoEspecialidadRepository.saveAndFlush(medicoEspecialidad);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the medicoEspecialidad
        restMedicoEspecialidadMockMvc
            .perform(delete(ENTITY_API_URL_ID, medicoEspecialidad.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return medicoEspecialidadRepository.count();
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

    protected MedicoEspecialidad getPersistedMedicoEspecialidad(MedicoEspecialidad medicoEspecialidad) {
        return medicoEspecialidadRepository.findById(medicoEspecialidad.getId()).orElseThrow();
    }

    protected void assertPersistedMedicoEspecialidadToMatchAllProperties(MedicoEspecialidad expectedMedicoEspecialidad) {
        assertMedicoEspecialidadAllPropertiesEquals(expectedMedicoEspecialidad, getPersistedMedicoEspecialidad(expectedMedicoEspecialidad));
    }

    protected void assertPersistedMedicoEspecialidadToMatchUpdatableProperties(MedicoEspecialidad expectedMedicoEspecialidad) {
        assertMedicoEspecialidadAllUpdatablePropertiesEquals(
            expectedMedicoEspecialidad,
            getPersistedMedicoEspecialidad(expectedMedicoEspecialidad)
        );
    }
}
