package es.winchodbk.cartridgegm.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import es.winchodbk.cartridgegm.IntegrationTest;
import es.winchodbk.cartridgegm.domain.ApodoEquipo;
import es.winchodbk.cartridgegm.repository.ApodoEquipoRepository;
import es.winchodbk.cartridgegm.service.dto.ApodoEquipoDTO;
import es.winchodbk.cartridgegm.service.mapper.ApodoEquipoMapper;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link ApodoEquipoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ApodoEquipoResourceIT {

    private static final String DEFAULT_NOMBRE = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ACTIVO = false;
    private static final Boolean UPDATED_ACTIVO = true;

    private static final String ENTITY_API_URL = "/api/apodo-equipos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ApodoEquipoRepository apodoEquipoRepository;

    @Autowired
    private ApodoEquipoMapper apodoEquipoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restApodoEquipoMockMvc;

    private ApodoEquipo apodoEquipo;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ApodoEquipo createEntity(EntityManager em) {
        ApodoEquipo apodoEquipo = new ApodoEquipo().nombre(DEFAULT_NOMBRE).activo(DEFAULT_ACTIVO);
        return apodoEquipo;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ApodoEquipo createUpdatedEntity(EntityManager em) {
        ApodoEquipo apodoEquipo = new ApodoEquipo().nombre(UPDATED_NOMBRE).activo(UPDATED_ACTIVO);
        return apodoEquipo;
    }

    @BeforeEach
    public void initTest() {
        apodoEquipo = createEntity(em);
    }

    @Test
    @Transactional
    void createApodoEquipo() throws Exception {
        int databaseSizeBeforeCreate = apodoEquipoRepository.findAll().size();
        // Create the ApodoEquipo
        ApodoEquipoDTO apodoEquipoDTO = apodoEquipoMapper.toDto(apodoEquipo);
        restApodoEquipoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(apodoEquipoDTO))
            )
            .andExpect(status().isCreated());

        // Validate the ApodoEquipo in the database
        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeCreate + 1);
        ApodoEquipo testApodoEquipo = apodoEquipoList.get(apodoEquipoList.size() - 1);
        assertThat(testApodoEquipo.getNombre()).isEqualTo(DEFAULT_NOMBRE);
        assertThat(testApodoEquipo.getActivo()).isEqualTo(DEFAULT_ACTIVO);
    }

    @Test
    @Transactional
    void createApodoEquipoWithExistingId() throws Exception {
        // Create the ApodoEquipo with an existing ID
        apodoEquipo.setId(1L);
        ApodoEquipoDTO apodoEquipoDTO = apodoEquipoMapper.toDto(apodoEquipo);

        int databaseSizeBeforeCreate = apodoEquipoRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restApodoEquipoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(apodoEquipoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ApodoEquipo in the database
        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        int databaseSizeBeforeTest = apodoEquipoRepository.findAll().size();
        // set the field null
        apodoEquipo.setNombre(null);

        // Create the ApodoEquipo, which fails.
        ApodoEquipoDTO apodoEquipoDTO = apodoEquipoMapper.toDto(apodoEquipo);

        restApodoEquipoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(apodoEquipoDTO))
            )
            .andExpect(status().isBadRequest());

        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllApodoEquipos() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        // Get all the apodoEquipoList
        restApodoEquipoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(apodoEquipo.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO.booleanValue())));
    }

    @Test
    @Transactional
    void getApodoEquipo() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        // Get the apodoEquipo
        restApodoEquipoMockMvc
            .perform(get(ENTITY_API_URL_ID, apodoEquipo.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(apodoEquipo.getId().intValue()))
            .andExpect(jsonPath("$.nombre").value(DEFAULT_NOMBRE))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO.booleanValue()));
    }

    @Test
    @Transactional
    void getApodoEquiposByIdFiltering() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        Long id = apodoEquipo.getId();

        defaultApodoEquipoShouldBeFound("id.equals=" + id);
        defaultApodoEquipoShouldNotBeFound("id.notEquals=" + id);

        defaultApodoEquipoShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultApodoEquipoShouldNotBeFound("id.greaterThan=" + id);

        defaultApodoEquipoShouldBeFound("id.lessThanOrEqual=" + id);
        defaultApodoEquipoShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllApodoEquiposByNombreIsEqualToSomething() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        // Get all the apodoEquipoList where nombre equals to DEFAULT_NOMBRE
        defaultApodoEquipoShouldBeFound("nombre.equals=" + DEFAULT_NOMBRE);

        // Get all the apodoEquipoList where nombre equals to UPDATED_NOMBRE
        defaultApodoEquipoShouldNotBeFound("nombre.equals=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllApodoEquiposByNombreIsInShouldWork() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        // Get all the apodoEquipoList where nombre in DEFAULT_NOMBRE or UPDATED_NOMBRE
        defaultApodoEquipoShouldBeFound("nombre.in=" + DEFAULT_NOMBRE + "," + UPDATED_NOMBRE);

        // Get all the apodoEquipoList where nombre equals to UPDATED_NOMBRE
        defaultApodoEquipoShouldNotBeFound("nombre.in=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllApodoEquiposByNombreIsNullOrNotNull() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        // Get all the apodoEquipoList where nombre is not null
        defaultApodoEquipoShouldBeFound("nombre.specified=true");

        // Get all the apodoEquipoList where nombre is null
        defaultApodoEquipoShouldNotBeFound("nombre.specified=false");
    }

    @Test
    @Transactional
    void getAllApodoEquiposByNombreContainsSomething() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        // Get all the apodoEquipoList where nombre contains DEFAULT_NOMBRE
        defaultApodoEquipoShouldBeFound("nombre.contains=" + DEFAULT_NOMBRE);

        // Get all the apodoEquipoList where nombre contains UPDATED_NOMBRE
        defaultApodoEquipoShouldNotBeFound("nombre.contains=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllApodoEquiposByNombreNotContainsSomething() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        // Get all the apodoEquipoList where nombre does not contain DEFAULT_NOMBRE
        defaultApodoEquipoShouldNotBeFound("nombre.doesNotContain=" + DEFAULT_NOMBRE);

        // Get all the apodoEquipoList where nombre does not contain UPDATED_NOMBRE
        defaultApodoEquipoShouldBeFound("nombre.doesNotContain=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllApodoEquiposByActivoIsEqualToSomething() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        // Get all the apodoEquipoList where activo equals to DEFAULT_ACTIVO
        defaultApodoEquipoShouldBeFound("activo.equals=" + DEFAULT_ACTIVO);

        // Get all the apodoEquipoList where activo equals to UPDATED_ACTIVO
        defaultApodoEquipoShouldNotBeFound("activo.equals=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllApodoEquiposByActivoIsInShouldWork() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        // Get all the apodoEquipoList where activo in DEFAULT_ACTIVO or UPDATED_ACTIVO
        defaultApodoEquipoShouldBeFound("activo.in=" + DEFAULT_ACTIVO + "," + UPDATED_ACTIVO);

        // Get all the apodoEquipoList where activo equals to UPDATED_ACTIVO
        defaultApodoEquipoShouldNotBeFound("activo.in=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllApodoEquiposByActivoIsNullOrNotNull() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        // Get all the apodoEquipoList where activo is not null
        defaultApodoEquipoShouldBeFound("activo.specified=true");

        // Get all the apodoEquipoList where activo is null
        defaultApodoEquipoShouldNotBeFound("activo.specified=false");
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultApodoEquipoShouldBeFound(String filter) throws Exception {
        restApodoEquipoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(apodoEquipo.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO.booleanValue())));

        // Check, that the count call also returns 1
        restApodoEquipoMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultApodoEquipoShouldNotBeFound(String filter) throws Exception {
        restApodoEquipoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restApodoEquipoMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingApodoEquipo() throws Exception {
        // Get the apodoEquipo
        restApodoEquipoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingApodoEquipo() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        int databaseSizeBeforeUpdate = apodoEquipoRepository.findAll().size();

        // Update the apodoEquipo
        ApodoEquipo updatedApodoEquipo = apodoEquipoRepository.findById(apodoEquipo.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedApodoEquipo are not directly saved in db
        em.detach(updatedApodoEquipo);
        updatedApodoEquipo.nombre(UPDATED_NOMBRE).activo(UPDATED_ACTIVO);
        ApodoEquipoDTO apodoEquipoDTO = apodoEquipoMapper.toDto(updatedApodoEquipo);

        restApodoEquipoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, apodoEquipoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(apodoEquipoDTO))
            )
            .andExpect(status().isOk());

        // Validate the ApodoEquipo in the database
        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeUpdate);
        ApodoEquipo testApodoEquipo = apodoEquipoList.get(apodoEquipoList.size() - 1);
        assertThat(testApodoEquipo.getNombre()).isEqualTo(UPDATED_NOMBRE);
        assertThat(testApodoEquipo.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void putNonExistingApodoEquipo() throws Exception {
        int databaseSizeBeforeUpdate = apodoEquipoRepository.findAll().size();
        apodoEquipo.setId(longCount.incrementAndGet());

        // Create the ApodoEquipo
        ApodoEquipoDTO apodoEquipoDTO = apodoEquipoMapper.toDto(apodoEquipo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restApodoEquipoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, apodoEquipoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(apodoEquipoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ApodoEquipo in the database
        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchApodoEquipo() throws Exception {
        int databaseSizeBeforeUpdate = apodoEquipoRepository.findAll().size();
        apodoEquipo.setId(longCount.incrementAndGet());

        // Create the ApodoEquipo
        ApodoEquipoDTO apodoEquipoDTO = apodoEquipoMapper.toDto(apodoEquipo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restApodoEquipoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(apodoEquipoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ApodoEquipo in the database
        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamApodoEquipo() throws Exception {
        int databaseSizeBeforeUpdate = apodoEquipoRepository.findAll().size();
        apodoEquipo.setId(longCount.incrementAndGet());

        // Create the ApodoEquipo
        ApodoEquipoDTO apodoEquipoDTO = apodoEquipoMapper.toDto(apodoEquipo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restApodoEquipoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(apodoEquipoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ApodoEquipo in the database
        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateApodoEquipoWithPatch() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        int databaseSizeBeforeUpdate = apodoEquipoRepository.findAll().size();

        // Update the apodoEquipo using partial update
        ApodoEquipo partialUpdatedApodoEquipo = new ApodoEquipo();
        partialUpdatedApodoEquipo.setId(apodoEquipo.getId());

        partialUpdatedApodoEquipo.nombre(UPDATED_NOMBRE);

        restApodoEquipoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedApodoEquipo.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedApodoEquipo))
            )
            .andExpect(status().isOk());

        // Validate the ApodoEquipo in the database
        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeUpdate);
        ApodoEquipo testApodoEquipo = apodoEquipoList.get(apodoEquipoList.size() - 1);
        assertThat(testApodoEquipo.getNombre()).isEqualTo(UPDATED_NOMBRE);
        assertThat(testApodoEquipo.getActivo()).isEqualTo(DEFAULT_ACTIVO);
    }

    @Test
    @Transactional
    void fullUpdateApodoEquipoWithPatch() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        int databaseSizeBeforeUpdate = apodoEquipoRepository.findAll().size();

        // Update the apodoEquipo using partial update
        ApodoEquipo partialUpdatedApodoEquipo = new ApodoEquipo();
        partialUpdatedApodoEquipo.setId(apodoEquipo.getId());

        partialUpdatedApodoEquipo.nombre(UPDATED_NOMBRE).activo(UPDATED_ACTIVO);

        restApodoEquipoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedApodoEquipo.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedApodoEquipo))
            )
            .andExpect(status().isOk());

        // Validate the ApodoEquipo in the database
        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeUpdate);
        ApodoEquipo testApodoEquipo = apodoEquipoList.get(apodoEquipoList.size() - 1);
        assertThat(testApodoEquipo.getNombre()).isEqualTo(UPDATED_NOMBRE);
        assertThat(testApodoEquipo.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void patchNonExistingApodoEquipo() throws Exception {
        int databaseSizeBeforeUpdate = apodoEquipoRepository.findAll().size();
        apodoEquipo.setId(longCount.incrementAndGet());

        // Create the ApodoEquipo
        ApodoEquipoDTO apodoEquipoDTO = apodoEquipoMapper.toDto(apodoEquipo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restApodoEquipoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, apodoEquipoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(apodoEquipoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ApodoEquipo in the database
        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchApodoEquipo() throws Exception {
        int databaseSizeBeforeUpdate = apodoEquipoRepository.findAll().size();
        apodoEquipo.setId(longCount.incrementAndGet());

        // Create the ApodoEquipo
        ApodoEquipoDTO apodoEquipoDTO = apodoEquipoMapper.toDto(apodoEquipo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restApodoEquipoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(apodoEquipoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ApodoEquipo in the database
        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamApodoEquipo() throws Exception {
        int databaseSizeBeforeUpdate = apodoEquipoRepository.findAll().size();
        apodoEquipo.setId(longCount.incrementAndGet());

        // Create the ApodoEquipo
        ApodoEquipoDTO apodoEquipoDTO = apodoEquipoMapper.toDto(apodoEquipo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restApodoEquipoMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(apodoEquipoDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ApodoEquipo in the database
        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteApodoEquipo() throws Exception {
        // Initialize the database
        apodoEquipoRepository.saveAndFlush(apodoEquipo);

        int databaseSizeBeforeDelete = apodoEquipoRepository.findAll().size();

        // Delete the apodoEquipo
        restApodoEquipoMockMvc
            .perform(delete(ENTITY_API_URL_ID, apodoEquipo.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<ApodoEquipo> apodoEquipoList = apodoEquipoRepository.findAll();
        assertThat(apodoEquipoList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
