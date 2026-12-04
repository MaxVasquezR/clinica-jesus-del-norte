package pe.jesusdelnorte.citasync.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static pe.jesusdelnorte.citasync.domain.RolAsserts.*;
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
import pe.jesusdelnorte.citasync.domain.Rol;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;
import pe.jesusdelnorte.citasync.repository.RolRepository;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.service.dto.RolDTO;
import pe.jesusdelnorte.citasync.service.mapper.RolMapper;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link RolResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser(authorities = AuthoritiesConstants.ADMIN)
class RolResourceIT {

    private static final TipoRol DEFAULT_NOMBRE = TipoRol.ADMINISTRADOR;
    private static final TipoRol UPDATED_NOMBRE = TipoRol.RECEPCIONISTA;

    private static final String DEFAULT_DESCRIPCION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPCION = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/admin/rols";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private RolMapper rolMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRolMockMvc;

    private Rol rol;

    private Rol insertedRol;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Rol createEntity() {
        return new Rol()
            .nombre(DEFAULT_NOMBRE)
            .descripcion(DEFAULT_DESCRIPCION)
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
    public static Rol createUpdatedEntity() {
        return new Rol()
            .nombre(UPDATED_NOMBRE)
            .descripcion(UPDATED_DESCRIPCION)
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
    }

    @BeforeEach
    void initTest() {
        rol = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedRol != null) {
            rolRepository.delete(insertedRol);
            insertedRol = null;
        }
    }

    @Test
    @Transactional
    void createRol() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Rol
        RolDTO rolDTO = rolMapper.toDto(rol);
        var returnedRolDTO = om.readValue(
            restRolMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rolDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            RolDTO.class
        );

        // Validate the Rol in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedRol = rolMapper.toEntity(returnedRolDTO);
        assertRolUpdatableFieldsEquals(returnedRol, getPersistedRol(returnedRol));

        insertedRol = returnedRol;
    }

    @Test
    @Transactional
    void createRolWithExistingId() throws Exception {
        // Create the Rol with an existing ID
        rol.setId(1L);
        RolDTO rolDTO = rolMapper.toDto(rol);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRolMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rolDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Rol in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rol.setNombre(null);

        // Create the Rol, which fails.
        RolDTO rolDTO = rolMapper.toDto(rol);

        restRolMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rolDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActivoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rol.setActivo(null);

        // Create the Rol, which fails.
        RolDTO rolDTO = rolMapper.toDto(rol);

        restRolMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rolDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRols() throws Exception {
        // Initialize the database
        insertedRol = rolRepository.saveAndFlush(rol);

        // Get all the rolList
        restRolMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(rol.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(TestUtil.jsonEnum(DEFAULT_NOMBRE))))
            .andExpect(jsonPath("$.[*].descripcion").value(hasItem(DEFAULT_DESCRIPCION)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO)));
    }

    @Test
    @Transactional
    void getRol() throws Exception {
        // Initialize the database
        insertedRol = rolRepository.saveAndFlush(rol);

        // Get the rol
        restRolMockMvc
            .perform(get(ENTITY_API_URL_ID, rol.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(rol.getId().intValue()))
            .andExpect(jsonPath("$.nombre").value(TestUtil.jsonEnum(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.descripcion").value(DEFAULT_DESCRIPCION))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO));
    }

    @Test
    @Transactional
    void getNonExistingRol() throws Exception {
        // Get the rol
        restRolMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRol() throws Exception {
        // Initialize the database
        insertedRol = rolRepository.saveAndFlush(rol);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rol
        Rol updatedRol = rolRepository.findById(rol.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedRol are not directly saved in db
        em.detach(updatedRol);
        updatedRol
            .nombre(UPDATED_NOMBRE)
            .descripcion(UPDATED_DESCRIPCION)
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);
        RolDTO rolDTO = rolMapper.toDto(updatedRol);

        restRolMockMvc
            .perform(put(ENTITY_API_URL_ID, rolDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rolDTO)))
            .andExpect(status().isOk());

        // Validate the Rol in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedRolToMatchAllProperties(updatedRol);
    }

    @Test
    @Transactional
    void putNonExistingRol() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rol.setId(longCount.incrementAndGet());

        // Create the Rol
        RolDTO rolDTO = rolMapper.toDto(rol);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRolMockMvc
            .perform(put(ENTITY_API_URL_ID, rolDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rolDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Rol in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRol() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rol.setId(longCount.incrementAndGet());

        // Create the Rol
        RolDTO rolDTO = rolMapper.toDto(rol);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRolMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rolDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Rol in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRol() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rol.setId(longCount.incrementAndGet());

        // Create the Rol
        RolDTO rolDTO = rolMapper.toDto(rol);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRolMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rolDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Rol in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRolWithPatch() throws Exception {
        // Initialize the database
        insertedRol = rolRepository.saveAndFlush(rol);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rol using partial update
        Rol partialUpdatedRol = new Rol();
        partialUpdatedRol.setId(rol.getId());

        partialUpdatedRol.nombre(UPDATED_NOMBRE).activo(UPDATED_ACTIVO).fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restRolMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRol.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRol))
            )
            .andExpect(status().isOk());

        // Validate the Rol in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRolUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedRol, rol), getPersistedRol(rol));
    }

    @Test
    @Transactional
    void fullUpdateRolWithPatch() throws Exception {
        // Initialize the database
        insertedRol = rolRepository.saveAndFlush(rol);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rol using partial update
        Rol partialUpdatedRol = new Rol();
        partialUpdatedRol.setId(rol.getId());

        partialUpdatedRol
            .nombre(UPDATED_NOMBRE)
            .descripcion(UPDATED_DESCRIPCION)
            .activo(UPDATED_ACTIVO)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .usuarioCreacion(UPDATED_USUARIO_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION)
            .usuarioActualizacion(UPDATED_USUARIO_ACTUALIZACION);

        restRolMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRol.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRol))
            )
            .andExpect(status().isOk());

        // Validate the Rol in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRolUpdatableFieldsEquals(partialUpdatedRol, getPersistedRol(partialUpdatedRol));
    }

    @Test
    @Transactional
    void patchNonExistingRol() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rol.setId(longCount.incrementAndGet());

        // Create the Rol
        RolDTO rolDTO = rolMapper.toDto(rol);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRolMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, rolDTO.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(rolDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Rol in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRol() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rol.setId(longCount.incrementAndGet());

        // Create the Rol
        RolDTO rolDTO = rolMapper.toDto(rol);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRolMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(rolDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Rol in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRol() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rol.setId(longCount.incrementAndGet());

        // Create the Rol
        RolDTO rolDTO = rolMapper.toDto(rol);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRolMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(rolDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Rol in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRol() throws Exception {
        // Initialize the database
        insertedRol = rolRepository.saveAndFlush(rol);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the rol
        restRolMockMvc.perform(delete(ENTITY_API_URL_ID, rol.getId()).accept(MediaType.APPLICATION_JSON)).andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return rolRepository.count();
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

    protected Rol getPersistedRol(Rol rol) {
        return rolRepository.findById(rol.getId()).orElseThrow();
    }

    protected void assertPersistedRolToMatchAllProperties(Rol expectedRol) {
        assertRolAllPropertiesEquals(expectedRol, getPersistedRol(expectedRol));
    }

    protected void assertPersistedRolToMatchUpdatableProperties(Rol expectedRol) {
        assertRolAllUpdatablePropertiesEquals(expectedRol, getPersistedRol(expectedRol));
    }
}
