package es.winchodbk.cartridgegm.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import es.winchodbk.cartridgegm.IntegrationTest;
import es.winchodbk.cartridgegm.domain.Ciudad;
import es.winchodbk.cartridgegm.domain.enumeration.Conferencia;
import es.winchodbk.cartridgegm.repository.CiudadRepository;
import es.winchodbk.cartridgegm.service.dto.CiudadDTO;
import es.winchodbk.cartridgegm.service.mapper.CiudadMapper;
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
 * Integration tests for the {@link CiudadResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class CiudadResourceIT {

    private static final String DEFAULT_NOMBRE = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE = "BBBBBBBBBB";

    private static final String DEFAULT_ABREVIATURA = "AAAAA";
    private static final String UPDATED_ABREVIATURA = "BBBBB";

    private static final Conferencia DEFAULT_CONFERENCIA = Conferencia.ESTE;
    private static final Conferencia UPDATED_CONFERENCIA = Conferencia.OESTE;

    private static final Boolean DEFAULT_ACTIVA = false;
    private static final Boolean UPDATED_ACTIVA = true;

    private static final String ENTITY_API_URL = "/api/ciudads";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private CiudadRepository ciudadRepository;

    @Autowired
    private CiudadMapper ciudadMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCiudadMockMvc;

    private Ciudad ciudad;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Ciudad createEntity(EntityManager em) {
        Ciudad ciudad = new Ciudad()
            .nombre(DEFAULT_NOMBRE)
            .abreviatura(DEFAULT_ABREVIATURA)
            .conferencia(DEFAULT_CONFERENCIA)
            .activa(DEFAULT_ACTIVA);
        return ciudad;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Ciudad createUpdatedEntity(EntityManager em) {
        Ciudad ciudad = new Ciudad()
            .nombre(UPDATED_NOMBRE)
            .abreviatura(UPDATED_ABREVIATURA)
            .conferencia(UPDATED_CONFERENCIA)
            .activa(UPDATED_ACTIVA);
        return ciudad;
    }

    @BeforeEach
    public void initTest() {
        ciudad = createEntity(em);
    }

    @Test
    @Transactional
    void createCiudad() throws Exception {
        int databaseSizeBeforeCreate = ciudadRepository.findAll().size();
        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);
        restCiudadMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(ciudadDTO)))
            .andExpect(status().isCreated());

        // Validate the Ciudad in the database
        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeCreate + 1);
        Ciudad testCiudad = ciudadList.get(ciudadList.size() - 1);
        assertThat(testCiudad.getNombre()).isEqualTo(DEFAULT_NOMBRE);
        assertThat(testCiudad.getAbreviatura()).isEqualTo(DEFAULT_ABREVIATURA);
        assertThat(testCiudad.getConferencia()).isEqualTo(DEFAULT_CONFERENCIA);
        assertThat(testCiudad.getActiva()).isEqualTo(DEFAULT_ACTIVA);
    }

    @Test
    @Transactional
    void createCiudadWithExistingId() throws Exception {
        // Create the Ciudad with an existing ID
        ciudad.setId(1L);
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        int databaseSizeBeforeCreate = ciudadRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCiudadMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(ciudadDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Ciudad in the database
        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        int databaseSizeBeforeTest = ciudadRepository.findAll().size();
        // set the field null
        ciudad.setNombre(null);

        // Create the Ciudad, which fails.
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        restCiudadMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(ciudadDTO)))
            .andExpect(status().isBadRequest());

        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAbreviaturaIsRequired() throws Exception {
        int databaseSizeBeforeTest = ciudadRepository.findAll().size();
        // set the field null
        ciudad.setAbreviatura(null);

        // Create the Ciudad, which fails.
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        restCiudadMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(ciudadDTO)))
            .andExpect(status().isBadRequest());

        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkConferenciaIsRequired() throws Exception {
        int databaseSizeBeforeTest = ciudadRepository.findAll().size();
        // set the field null
        ciudad.setConferencia(null);

        // Create the Ciudad, which fails.
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        restCiudadMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(ciudadDTO)))
            .andExpect(status().isBadRequest());

        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCiudads() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList
        restCiudadMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ciudad.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].abreviatura").value(hasItem(DEFAULT_ABREVIATURA)))
            .andExpect(jsonPath("$.[*].conferencia").value(hasItem(DEFAULT_CONFERENCIA.toString())))
            .andExpect(jsonPath("$.[*].activa").value(hasItem(DEFAULT_ACTIVA.booleanValue())));
    }

    @Test
    @Transactional
    void getCiudad() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get the ciudad
        restCiudadMockMvc
            .perform(get(ENTITY_API_URL_ID, ciudad.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(ciudad.getId().intValue()))
            .andExpect(jsonPath("$.nombre").value(DEFAULT_NOMBRE))
            .andExpect(jsonPath("$.abreviatura").value(DEFAULT_ABREVIATURA))
            .andExpect(jsonPath("$.conferencia").value(DEFAULT_CONFERENCIA.toString()))
            .andExpect(jsonPath("$.activa").value(DEFAULT_ACTIVA.booleanValue()));
    }

    @Test
    @Transactional
    void getCiudadsByIdFiltering() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        Long id = ciudad.getId();

        defaultCiudadShouldBeFound("id.equals=" + id);
        defaultCiudadShouldNotBeFound("id.notEquals=" + id);

        defaultCiudadShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultCiudadShouldNotBeFound("id.greaterThan=" + id);

        defaultCiudadShouldBeFound("id.lessThanOrEqual=" + id);
        defaultCiudadShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllCiudadsByNombreIsEqualToSomething() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where nombre equals to DEFAULT_NOMBRE
        defaultCiudadShouldBeFound("nombre.equals=" + DEFAULT_NOMBRE);

        // Get all the ciudadList where nombre equals to UPDATED_NOMBRE
        defaultCiudadShouldNotBeFound("nombre.equals=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllCiudadsByNombreIsInShouldWork() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where nombre in DEFAULT_NOMBRE or UPDATED_NOMBRE
        defaultCiudadShouldBeFound("nombre.in=" + DEFAULT_NOMBRE + "," + UPDATED_NOMBRE);

        // Get all the ciudadList where nombre equals to UPDATED_NOMBRE
        defaultCiudadShouldNotBeFound("nombre.in=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllCiudadsByNombreIsNullOrNotNull() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where nombre is not null
        defaultCiudadShouldBeFound("nombre.specified=true");

        // Get all the ciudadList where nombre is null
        defaultCiudadShouldNotBeFound("nombre.specified=false");
    }

    @Test
    @Transactional
    void getAllCiudadsByNombreContainsSomething() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where nombre contains DEFAULT_NOMBRE
        defaultCiudadShouldBeFound("nombre.contains=" + DEFAULT_NOMBRE);

        // Get all the ciudadList where nombre contains UPDATED_NOMBRE
        defaultCiudadShouldNotBeFound("nombre.contains=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllCiudadsByNombreNotContainsSomething() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where nombre does not contain DEFAULT_NOMBRE
        defaultCiudadShouldNotBeFound("nombre.doesNotContain=" + DEFAULT_NOMBRE);

        // Get all the ciudadList where nombre does not contain UPDATED_NOMBRE
        defaultCiudadShouldBeFound("nombre.doesNotContain=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllCiudadsByAbreviaturaIsEqualToSomething() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where abreviatura equals to DEFAULT_ABREVIATURA
        defaultCiudadShouldBeFound("abreviatura.equals=" + DEFAULT_ABREVIATURA);

        // Get all the ciudadList where abreviatura equals to UPDATED_ABREVIATURA
        defaultCiudadShouldNotBeFound("abreviatura.equals=" + UPDATED_ABREVIATURA);
    }

    @Test
    @Transactional
    void getAllCiudadsByAbreviaturaIsInShouldWork() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where abreviatura in DEFAULT_ABREVIATURA or UPDATED_ABREVIATURA
        defaultCiudadShouldBeFound("abreviatura.in=" + DEFAULT_ABREVIATURA + "," + UPDATED_ABREVIATURA);

        // Get all the ciudadList where abreviatura equals to UPDATED_ABREVIATURA
        defaultCiudadShouldNotBeFound("abreviatura.in=" + UPDATED_ABREVIATURA);
    }

    @Test
    @Transactional
    void getAllCiudadsByAbreviaturaIsNullOrNotNull() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where abreviatura is not null
        defaultCiudadShouldBeFound("abreviatura.specified=true");

        // Get all the ciudadList where abreviatura is null
        defaultCiudadShouldNotBeFound("abreviatura.specified=false");
    }

    @Test
    @Transactional
    void getAllCiudadsByAbreviaturaContainsSomething() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where abreviatura contains DEFAULT_ABREVIATURA
        defaultCiudadShouldBeFound("abreviatura.contains=" + DEFAULT_ABREVIATURA);

        // Get all the ciudadList where abreviatura contains UPDATED_ABREVIATURA
        defaultCiudadShouldNotBeFound("abreviatura.contains=" + UPDATED_ABREVIATURA);
    }

    @Test
    @Transactional
    void getAllCiudadsByAbreviaturaNotContainsSomething() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where abreviatura does not contain DEFAULT_ABREVIATURA
        defaultCiudadShouldNotBeFound("abreviatura.doesNotContain=" + DEFAULT_ABREVIATURA);

        // Get all the ciudadList where abreviatura does not contain UPDATED_ABREVIATURA
        defaultCiudadShouldBeFound("abreviatura.doesNotContain=" + UPDATED_ABREVIATURA);
    }

    @Test
    @Transactional
    void getAllCiudadsByConferenciaIsEqualToSomething() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where conferencia equals to DEFAULT_CONFERENCIA
        defaultCiudadShouldBeFound("conferencia.equals=" + DEFAULT_CONFERENCIA);

        // Get all the ciudadList where conferencia equals to UPDATED_CONFERENCIA
        defaultCiudadShouldNotBeFound("conferencia.equals=" + UPDATED_CONFERENCIA);
    }

    @Test
    @Transactional
    void getAllCiudadsByConferenciaIsInShouldWork() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where conferencia in DEFAULT_CONFERENCIA or UPDATED_CONFERENCIA
        defaultCiudadShouldBeFound("conferencia.in=" + DEFAULT_CONFERENCIA + "," + UPDATED_CONFERENCIA);

        // Get all the ciudadList where conferencia equals to UPDATED_CONFERENCIA
        defaultCiudadShouldNotBeFound("conferencia.in=" + UPDATED_CONFERENCIA);
    }

    @Test
    @Transactional
    void getAllCiudadsByConferenciaIsNullOrNotNull() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where conferencia is not null
        defaultCiudadShouldBeFound("conferencia.specified=true");

        // Get all the ciudadList where conferencia is null
        defaultCiudadShouldNotBeFound("conferencia.specified=false");
    }

    @Test
    @Transactional
    void getAllCiudadsByActivaIsEqualToSomething() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where activa equals to DEFAULT_ACTIVA
        defaultCiudadShouldBeFound("activa.equals=" + DEFAULT_ACTIVA);

        // Get all the ciudadList where activa equals to UPDATED_ACTIVA
        defaultCiudadShouldNotBeFound("activa.equals=" + UPDATED_ACTIVA);
    }

    @Test
    @Transactional
    void getAllCiudadsByActivaIsInShouldWork() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where activa in DEFAULT_ACTIVA or UPDATED_ACTIVA
        defaultCiudadShouldBeFound("activa.in=" + DEFAULT_ACTIVA + "," + UPDATED_ACTIVA);

        // Get all the ciudadList where activa equals to UPDATED_ACTIVA
        defaultCiudadShouldNotBeFound("activa.in=" + UPDATED_ACTIVA);
    }

    @Test
    @Transactional
    void getAllCiudadsByActivaIsNullOrNotNull() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList where activa is not null
        defaultCiudadShouldBeFound("activa.specified=true");

        // Get all the ciudadList where activa is null
        defaultCiudadShouldNotBeFound("activa.specified=false");
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultCiudadShouldBeFound(String filter) throws Exception {
        restCiudadMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ciudad.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].abreviatura").value(hasItem(DEFAULT_ABREVIATURA)))
            .andExpect(jsonPath("$.[*].conferencia").value(hasItem(DEFAULT_CONFERENCIA.toString())))
            .andExpect(jsonPath("$.[*].activa").value(hasItem(DEFAULT_ACTIVA.booleanValue())));

        // Check, that the count call also returns 1
        restCiudadMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultCiudadShouldNotBeFound(String filter) throws Exception {
        restCiudadMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restCiudadMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingCiudad() throws Exception {
        // Get the ciudad
        restCiudadMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCiudad() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        int databaseSizeBeforeUpdate = ciudadRepository.findAll().size();

        // Update the ciudad
        Ciudad updatedCiudad = ciudadRepository.findById(ciudad.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCiudad are not directly saved in db
        em.detach(updatedCiudad);
        updatedCiudad.nombre(UPDATED_NOMBRE).abreviatura(UPDATED_ABREVIATURA).conferencia(UPDATED_CONFERENCIA).activa(UPDATED_ACTIVA);
        CiudadDTO ciudadDTO = ciudadMapper.toDto(updatedCiudad);

        restCiudadMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ciudadDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(ciudadDTO))
            )
            .andExpect(status().isOk());

        // Validate the Ciudad in the database
        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeUpdate);
        Ciudad testCiudad = ciudadList.get(ciudadList.size() - 1);
        assertThat(testCiudad.getNombre()).isEqualTo(UPDATED_NOMBRE);
        assertThat(testCiudad.getAbreviatura()).isEqualTo(UPDATED_ABREVIATURA);
        assertThat(testCiudad.getConferencia()).isEqualTo(UPDATED_CONFERENCIA);
        assertThat(testCiudad.getActiva()).isEqualTo(UPDATED_ACTIVA);
    }

    @Test
    @Transactional
    void putNonExistingCiudad() throws Exception {
        int databaseSizeBeforeUpdate = ciudadRepository.findAll().size();
        ciudad.setId(longCount.incrementAndGet());

        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCiudadMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ciudadDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(ciudadDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Ciudad in the database
        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCiudad() throws Exception {
        int databaseSizeBeforeUpdate = ciudadRepository.findAll().size();
        ciudad.setId(longCount.incrementAndGet());

        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCiudadMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(ciudadDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Ciudad in the database
        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCiudad() throws Exception {
        int databaseSizeBeforeUpdate = ciudadRepository.findAll().size();
        ciudad.setId(longCount.incrementAndGet());

        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCiudadMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(ciudadDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Ciudad in the database
        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCiudadWithPatch() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        int databaseSizeBeforeUpdate = ciudadRepository.findAll().size();

        // Update the ciudad using partial update
        Ciudad partialUpdatedCiudad = new Ciudad();
        partialUpdatedCiudad.setId(ciudad.getId());

        partialUpdatedCiudad.nombre(UPDATED_NOMBRE).abreviatura(UPDATED_ABREVIATURA).activa(UPDATED_ACTIVA);

        restCiudadMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCiudad.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedCiudad))
            )
            .andExpect(status().isOk());

        // Validate the Ciudad in the database
        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeUpdate);
        Ciudad testCiudad = ciudadList.get(ciudadList.size() - 1);
        assertThat(testCiudad.getNombre()).isEqualTo(UPDATED_NOMBRE);
        assertThat(testCiudad.getAbreviatura()).isEqualTo(UPDATED_ABREVIATURA);
        assertThat(testCiudad.getConferencia()).isEqualTo(DEFAULT_CONFERENCIA);
        assertThat(testCiudad.getActiva()).isEqualTo(UPDATED_ACTIVA);
    }

    @Test
    @Transactional
    void fullUpdateCiudadWithPatch() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        int databaseSizeBeforeUpdate = ciudadRepository.findAll().size();

        // Update the ciudad using partial update
        Ciudad partialUpdatedCiudad = new Ciudad();
        partialUpdatedCiudad.setId(ciudad.getId());

        partialUpdatedCiudad
            .nombre(UPDATED_NOMBRE)
            .abreviatura(UPDATED_ABREVIATURA)
            .conferencia(UPDATED_CONFERENCIA)
            .activa(UPDATED_ACTIVA);

        restCiudadMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCiudad.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedCiudad))
            )
            .andExpect(status().isOk());

        // Validate the Ciudad in the database
        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeUpdate);
        Ciudad testCiudad = ciudadList.get(ciudadList.size() - 1);
        assertThat(testCiudad.getNombre()).isEqualTo(UPDATED_NOMBRE);
        assertThat(testCiudad.getAbreviatura()).isEqualTo(UPDATED_ABREVIATURA);
        assertThat(testCiudad.getConferencia()).isEqualTo(UPDATED_CONFERENCIA);
        assertThat(testCiudad.getActiva()).isEqualTo(UPDATED_ACTIVA);
    }

    @Test
    @Transactional
    void patchNonExistingCiudad() throws Exception {
        int databaseSizeBeforeUpdate = ciudadRepository.findAll().size();
        ciudad.setId(longCount.incrementAndGet());

        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCiudadMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, ciudadDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(ciudadDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Ciudad in the database
        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCiudad() throws Exception {
        int databaseSizeBeforeUpdate = ciudadRepository.findAll().size();
        ciudad.setId(longCount.incrementAndGet());

        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCiudadMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(ciudadDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Ciudad in the database
        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCiudad() throws Exception {
        int databaseSizeBeforeUpdate = ciudadRepository.findAll().size();
        ciudad.setId(longCount.incrementAndGet());

        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCiudadMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(ciudadDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Ciudad in the database
        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCiudad() throws Exception {
        // Initialize the database
        ciudadRepository.saveAndFlush(ciudad);

        int databaseSizeBeforeDelete = ciudadRepository.findAll().size();

        // Delete the ciudad
        restCiudadMockMvc
            .perform(delete(ENTITY_API_URL_ID, ciudad.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<Ciudad> ciudadList = ciudadRepository.findAll();
        assertThat(ciudadList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
