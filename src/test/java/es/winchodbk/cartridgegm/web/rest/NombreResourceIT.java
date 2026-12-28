package es.winchodbk.cartridgegm.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import es.winchodbk.cartridgegm.IntegrationTest;
import es.winchodbk.cartridgegm.domain.Nombre;
import es.winchodbk.cartridgegm.repository.NombreRepository;
import es.winchodbk.cartridgegm.service.dto.NombreDTO;
import es.winchodbk.cartridgegm.service.mapper.NombreMapper;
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
 * Integration tests for the {@link NombreResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class NombreResourceIT {

    private static final String DEFAULT_VALOR = "AAAAAAAAAA";
    private static final String UPDATED_VALOR = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ACTIVO = false;
    private static final Boolean UPDATED_ACTIVO = true;

    private static final String ENTITY_API_URL = "/api/nombres";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private NombreRepository nombreRepository;

    @Autowired
    private NombreMapper nombreMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restNombreMockMvc;

    private Nombre nombre;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Nombre createEntity(EntityManager em) {
        Nombre nombre = new Nombre().valor(DEFAULT_VALOR).activo(DEFAULT_ACTIVO);
        return nombre;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Nombre createUpdatedEntity(EntityManager em) {
        Nombre nombre = new Nombre().valor(UPDATED_VALOR).activo(UPDATED_ACTIVO);
        return nombre;
    }

    @BeforeEach
    public void initTest() {
        nombre = createEntity(em);
    }

    @Test
    @Transactional
    void createNombre() throws Exception {
        int databaseSizeBeforeCreate = nombreRepository.findAll().size();
        // Create the Nombre
        NombreDTO nombreDTO = nombreMapper.toDto(nombre);
        restNombreMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(nombreDTO)))
            .andExpect(status().isCreated());

        // Validate the Nombre in the database
        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeCreate + 1);
        Nombre testNombre = nombreList.get(nombreList.size() - 1);
        assertThat(testNombre.getValor()).isEqualTo(DEFAULT_VALOR);
        assertThat(testNombre.getActivo()).isEqualTo(DEFAULT_ACTIVO);
    }

    @Test
    @Transactional
    void createNombreWithExistingId() throws Exception {
        // Create the Nombre with an existing ID
        nombre.setId(1L);
        NombreDTO nombreDTO = nombreMapper.toDto(nombre);

        int databaseSizeBeforeCreate = nombreRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restNombreMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(nombreDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Nombre in the database
        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkValorIsRequired() throws Exception {
        int databaseSizeBeforeTest = nombreRepository.findAll().size();
        // set the field null
        nombre.setValor(null);

        // Create the Nombre, which fails.
        NombreDTO nombreDTO = nombreMapper.toDto(nombre);

        restNombreMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(nombreDTO)))
            .andExpect(status().isBadRequest());

        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllNombres() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        // Get all the nombreList
        restNombreMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(nombre.getId().intValue())))
            .andExpect(jsonPath("$.[*].valor").value(hasItem(DEFAULT_VALOR)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO.booleanValue())));
    }

    @Test
    @Transactional
    void getNombre() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        // Get the nombre
        restNombreMockMvc
            .perform(get(ENTITY_API_URL_ID, nombre.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(nombre.getId().intValue()))
            .andExpect(jsonPath("$.valor").value(DEFAULT_VALOR))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO.booleanValue()));
    }

    @Test
    @Transactional
    void getNombresByIdFiltering() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        Long id = nombre.getId();

        defaultNombreShouldBeFound("id.equals=" + id);
        defaultNombreShouldNotBeFound("id.notEquals=" + id);

        defaultNombreShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultNombreShouldNotBeFound("id.greaterThan=" + id);

        defaultNombreShouldBeFound("id.lessThanOrEqual=" + id);
        defaultNombreShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllNombresByValorIsEqualToSomething() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        // Get all the nombreList where valor equals to DEFAULT_VALOR
        defaultNombreShouldBeFound("valor.equals=" + DEFAULT_VALOR);

        // Get all the nombreList where valor equals to UPDATED_VALOR
        defaultNombreShouldNotBeFound("valor.equals=" + UPDATED_VALOR);
    }

    @Test
    @Transactional
    void getAllNombresByValorIsInShouldWork() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        // Get all the nombreList where valor in DEFAULT_VALOR or UPDATED_VALOR
        defaultNombreShouldBeFound("valor.in=" + DEFAULT_VALOR + "," + UPDATED_VALOR);

        // Get all the nombreList where valor equals to UPDATED_VALOR
        defaultNombreShouldNotBeFound("valor.in=" + UPDATED_VALOR);
    }

    @Test
    @Transactional
    void getAllNombresByValorIsNullOrNotNull() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        // Get all the nombreList where valor is not null
        defaultNombreShouldBeFound("valor.specified=true");

        // Get all the nombreList where valor is null
        defaultNombreShouldNotBeFound("valor.specified=false");
    }

    @Test
    @Transactional
    void getAllNombresByValorContainsSomething() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        // Get all the nombreList where valor contains DEFAULT_VALOR
        defaultNombreShouldBeFound("valor.contains=" + DEFAULT_VALOR);

        // Get all the nombreList where valor contains UPDATED_VALOR
        defaultNombreShouldNotBeFound("valor.contains=" + UPDATED_VALOR);
    }

    @Test
    @Transactional
    void getAllNombresByValorNotContainsSomething() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        // Get all the nombreList where valor does not contain DEFAULT_VALOR
        defaultNombreShouldNotBeFound("valor.doesNotContain=" + DEFAULT_VALOR);

        // Get all the nombreList where valor does not contain UPDATED_VALOR
        defaultNombreShouldBeFound("valor.doesNotContain=" + UPDATED_VALOR);
    }

    @Test
    @Transactional
    void getAllNombresByActivoIsEqualToSomething() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        // Get all the nombreList where activo equals to DEFAULT_ACTIVO
        defaultNombreShouldBeFound("activo.equals=" + DEFAULT_ACTIVO);

        // Get all the nombreList where activo equals to UPDATED_ACTIVO
        defaultNombreShouldNotBeFound("activo.equals=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllNombresByActivoIsInShouldWork() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        // Get all the nombreList where activo in DEFAULT_ACTIVO or UPDATED_ACTIVO
        defaultNombreShouldBeFound("activo.in=" + DEFAULT_ACTIVO + "," + UPDATED_ACTIVO);

        // Get all the nombreList where activo equals to UPDATED_ACTIVO
        defaultNombreShouldNotBeFound("activo.in=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllNombresByActivoIsNullOrNotNull() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        // Get all the nombreList where activo is not null
        defaultNombreShouldBeFound("activo.specified=true");

        // Get all the nombreList where activo is null
        defaultNombreShouldNotBeFound("activo.specified=false");
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultNombreShouldBeFound(String filter) throws Exception {
        restNombreMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(nombre.getId().intValue())))
            .andExpect(jsonPath("$.[*].valor").value(hasItem(DEFAULT_VALOR)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO.booleanValue())));

        // Check, that the count call also returns 1
        restNombreMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultNombreShouldNotBeFound(String filter) throws Exception {
        restNombreMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restNombreMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingNombre() throws Exception {
        // Get the nombre
        restNombreMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingNombre() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        int databaseSizeBeforeUpdate = nombreRepository.findAll().size();

        // Update the nombre
        Nombre updatedNombre = nombreRepository.findById(nombre.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedNombre are not directly saved in db
        em.detach(updatedNombre);
        updatedNombre.valor(UPDATED_VALOR).activo(UPDATED_ACTIVO);
        NombreDTO nombreDTO = nombreMapper.toDto(updatedNombre);

        restNombreMockMvc
            .perform(
                put(ENTITY_API_URL_ID, nombreDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(nombreDTO))
            )
            .andExpect(status().isOk());

        // Validate the Nombre in the database
        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeUpdate);
        Nombre testNombre = nombreList.get(nombreList.size() - 1);
        assertThat(testNombre.getValor()).isEqualTo(UPDATED_VALOR);
        assertThat(testNombre.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void putNonExistingNombre() throws Exception {
        int databaseSizeBeforeUpdate = nombreRepository.findAll().size();
        nombre.setId(longCount.incrementAndGet());

        // Create the Nombre
        NombreDTO nombreDTO = nombreMapper.toDto(nombre);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restNombreMockMvc
            .perform(
                put(ENTITY_API_URL_ID, nombreDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(nombreDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Nombre in the database
        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchNombre() throws Exception {
        int databaseSizeBeforeUpdate = nombreRepository.findAll().size();
        nombre.setId(longCount.incrementAndGet());

        // Create the Nombre
        NombreDTO nombreDTO = nombreMapper.toDto(nombre);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restNombreMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(nombreDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Nombre in the database
        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamNombre() throws Exception {
        int databaseSizeBeforeUpdate = nombreRepository.findAll().size();
        nombre.setId(longCount.incrementAndGet());

        // Create the Nombre
        NombreDTO nombreDTO = nombreMapper.toDto(nombre);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restNombreMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(nombreDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Nombre in the database
        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateNombreWithPatch() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        int databaseSizeBeforeUpdate = nombreRepository.findAll().size();

        // Update the nombre using partial update
        Nombre partialUpdatedNombre = new Nombre();
        partialUpdatedNombre.setId(nombre.getId());

        restNombreMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedNombre.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedNombre))
            )
            .andExpect(status().isOk());

        // Validate the Nombre in the database
        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeUpdate);
        Nombre testNombre = nombreList.get(nombreList.size() - 1);
        assertThat(testNombre.getValor()).isEqualTo(DEFAULT_VALOR);
        assertThat(testNombre.getActivo()).isEqualTo(DEFAULT_ACTIVO);
    }

    @Test
    @Transactional
    void fullUpdateNombreWithPatch() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        int databaseSizeBeforeUpdate = nombreRepository.findAll().size();

        // Update the nombre using partial update
        Nombre partialUpdatedNombre = new Nombre();
        partialUpdatedNombre.setId(nombre.getId());

        partialUpdatedNombre.valor(UPDATED_VALOR).activo(UPDATED_ACTIVO);

        restNombreMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedNombre.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedNombre))
            )
            .andExpect(status().isOk());

        // Validate the Nombre in the database
        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeUpdate);
        Nombre testNombre = nombreList.get(nombreList.size() - 1);
        assertThat(testNombre.getValor()).isEqualTo(UPDATED_VALOR);
        assertThat(testNombre.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void patchNonExistingNombre() throws Exception {
        int databaseSizeBeforeUpdate = nombreRepository.findAll().size();
        nombre.setId(longCount.incrementAndGet());

        // Create the Nombre
        NombreDTO nombreDTO = nombreMapper.toDto(nombre);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restNombreMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, nombreDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(nombreDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Nombre in the database
        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchNombre() throws Exception {
        int databaseSizeBeforeUpdate = nombreRepository.findAll().size();
        nombre.setId(longCount.incrementAndGet());

        // Create the Nombre
        NombreDTO nombreDTO = nombreMapper.toDto(nombre);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restNombreMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(nombreDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Nombre in the database
        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamNombre() throws Exception {
        int databaseSizeBeforeUpdate = nombreRepository.findAll().size();
        nombre.setId(longCount.incrementAndGet());

        // Create the Nombre
        NombreDTO nombreDTO = nombreMapper.toDto(nombre);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restNombreMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(nombreDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Nombre in the database
        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteNombre() throws Exception {
        // Initialize the database
        nombreRepository.saveAndFlush(nombre);

        int databaseSizeBeforeDelete = nombreRepository.findAll().size();

        // Delete the nombre
        restNombreMockMvc
            .perform(delete(ENTITY_API_URL_ID, nombre.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<Nombre> nombreList = nombreRepository.findAll();
        assertThat(nombreList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
