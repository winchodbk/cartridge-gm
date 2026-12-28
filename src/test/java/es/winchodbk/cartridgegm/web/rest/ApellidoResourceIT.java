package es.winchodbk.cartridgegm.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import es.winchodbk.cartridgegm.IntegrationTest;
import es.winchodbk.cartridgegm.domain.Apellido;
import es.winchodbk.cartridgegm.repository.ApellidoRepository;
import es.winchodbk.cartridgegm.service.dto.ApellidoDTO;
import es.winchodbk.cartridgegm.service.mapper.ApellidoMapper;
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
 * Integration tests for the {@link ApellidoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ApellidoResourceIT {

    private static final String DEFAULT_VALOR = "AAAAAAAAAA";
    private static final String UPDATED_VALOR = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ACTIVO = false;
    private static final Boolean UPDATED_ACTIVO = true;

    private static final String ENTITY_API_URL = "/api/apellidos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ApellidoRepository apellidoRepository;

    @Autowired
    private ApellidoMapper apellidoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restApellidoMockMvc;

    private Apellido apellido;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Apellido createEntity(EntityManager em) {
        Apellido apellido = new Apellido().valor(DEFAULT_VALOR).activo(DEFAULT_ACTIVO);
        return apellido;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Apellido createUpdatedEntity(EntityManager em) {
        Apellido apellido = new Apellido().valor(UPDATED_VALOR).activo(UPDATED_ACTIVO);
        return apellido;
    }

    @BeforeEach
    public void initTest() {
        apellido = createEntity(em);
    }

    @Test
    @Transactional
    void createApellido() throws Exception {
        int databaseSizeBeforeCreate = apellidoRepository.findAll().size();
        // Create the Apellido
        ApellidoDTO apellidoDTO = apellidoMapper.toDto(apellido);
        restApellidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(apellidoDTO)))
            .andExpect(status().isCreated());

        // Validate the Apellido in the database
        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeCreate + 1);
        Apellido testApellido = apellidoList.get(apellidoList.size() - 1);
        assertThat(testApellido.getValor()).isEqualTo(DEFAULT_VALOR);
        assertThat(testApellido.getActivo()).isEqualTo(DEFAULT_ACTIVO);
    }

    @Test
    @Transactional
    void createApellidoWithExistingId() throws Exception {
        // Create the Apellido with an existing ID
        apellido.setId(1L);
        ApellidoDTO apellidoDTO = apellidoMapper.toDto(apellido);

        int databaseSizeBeforeCreate = apellidoRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restApellidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(apellidoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Apellido in the database
        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkValorIsRequired() throws Exception {
        int databaseSizeBeforeTest = apellidoRepository.findAll().size();
        // set the field null
        apellido.setValor(null);

        // Create the Apellido, which fails.
        ApellidoDTO apellidoDTO = apellidoMapper.toDto(apellido);

        restApellidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(apellidoDTO)))
            .andExpect(status().isBadRequest());

        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllApellidos() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        // Get all the apellidoList
        restApellidoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(apellido.getId().intValue())))
            .andExpect(jsonPath("$.[*].valor").value(hasItem(DEFAULT_VALOR)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO.booleanValue())));
    }

    @Test
    @Transactional
    void getApellido() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        // Get the apellido
        restApellidoMockMvc
            .perform(get(ENTITY_API_URL_ID, apellido.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(apellido.getId().intValue()))
            .andExpect(jsonPath("$.valor").value(DEFAULT_VALOR))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO.booleanValue()));
    }

    @Test
    @Transactional
    void getApellidosByIdFiltering() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        Long id = apellido.getId();

        defaultApellidoShouldBeFound("id.equals=" + id);
        defaultApellidoShouldNotBeFound("id.notEquals=" + id);

        defaultApellidoShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultApellidoShouldNotBeFound("id.greaterThan=" + id);

        defaultApellidoShouldBeFound("id.lessThanOrEqual=" + id);
        defaultApellidoShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllApellidosByValorIsEqualToSomething() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        // Get all the apellidoList where valor equals to DEFAULT_VALOR
        defaultApellidoShouldBeFound("valor.equals=" + DEFAULT_VALOR);

        // Get all the apellidoList where valor equals to UPDATED_VALOR
        defaultApellidoShouldNotBeFound("valor.equals=" + UPDATED_VALOR);
    }

    @Test
    @Transactional
    void getAllApellidosByValorIsInShouldWork() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        // Get all the apellidoList where valor in DEFAULT_VALOR or UPDATED_VALOR
        defaultApellidoShouldBeFound("valor.in=" + DEFAULT_VALOR + "," + UPDATED_VALOR);

        // Get all the apellidoList where valor equals to UPDATED_VALOR
        defaultApellidoShouldNotBeFound("valor.in=" + UPDATED_VALOR);
    }

    @Test
    @Transactional
    void getAllApellidosByValorIsNullOrNotNull() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        // Get all the apellidoList where valor is not null
        defaultApellidoShouldBeFound("valor.specified=true");

        // Get all the apellidoList where valor is null
        defaultApellidoShouldNotBeFound("valor.specified=false");
    }

    @Test
    @Transactional
    void getAllApellidosByValorContainsSomething() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        // Get all the apellidoList where valor contains DEFAULT_VALOR
        defaultApellidoShouldBeFound("valor.contains=" + DEFAULT_VALOR);

        // Get all the apellidoList where valor contains UPDATED_VALOR
        defaultApellidoShouldNotBeFound("valor.contains=" + UPDATED_VALOR);
    }

    @Test
    @Transactional
    void getAllApellidosByValorNotContainsSomething() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        // Get all the apellidoList where valor does not contain DEFAULT_VALOR
        defaultApellidoShouldNotBeFound("valor.doesNotContain=" + DEFAULT_VALOR);

        // Get all the apellidoList where valor does not contain UPDATED_VALOR
        defaultApellidoShouldBeFound("valor.doesNotContain=" + UPDATED_VALOR);
    }

    @Test
    @Transactional
    void getAllApellidosByActivoIsEqualToSomething() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        // Get all the apellidoList where activo equals to DEFAULT_ACTIVO
        defaultApellidoShouldBeFound("activo.equals=" + DEFAULT_ACTIVO);

        // Get all the apellidoList where activo equals to UPDATED_ACTIVO
        defaultApellidoShouldNotBeFound("activo.equals=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllApellidosByActivoIsInShouldWork() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        // Get all the apellidoList where activo in DEFAULT_ACTIVO or UPDATED_ACTIVO
        defaultApellidoShouldBeFound("activo.in=" + DEFAULT_ACTIVO + "," + UPDATED_ACTIVO);

        // Get all the apellidoList where activo equals to UPDATED_ACTIVO
        defaultApellidoShouldNotBeFound("activo.in=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllApellidosByActivoIsNullOrNotNull() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        // Get all the apellidoList where activo is not null
        defaultApellidoShouldBeFound("activo.specified=true");

        // Get all the apellidoList where activo is null
        defaultApellidoShouldNotBeFound("activo.specified=false");
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultApellidoShouldBeFound(String filter) throws Exception {
        restApellidoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(apellido.getId().intValue())))
            .andExpect(jsonPath("$.[*].valor").value(hasItem(DEFAULT_VALOR)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO.booleanValue())));

        // Check, that the count call also returns 1
        restApellidoMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultApellidoShouldNotBeFound(String filter) throws Exception {
        restApellidoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restApellidoMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingApellido() throws Exception {
        // Get the apellido
        restApellidoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingApellido() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        int databaseSizeBeforeUpdate = apellidoRepository.findAll().size();

        // Update the apellido
        Apellido updatedApellido = apellidoRepository.findById(apellido.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedApellido are not directly saved in db
        em.detach(updatedApellido);
        updatedApellido.valor(UPDATED_VALOR).activo(UPDATED_ACTIVO);
        ApellidoDTO apellidoDTO = apellidoMapper.toDto(updatedApellido);

        restApellidoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, apellidoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(apellidoDTO))
            )
            .andExpect(status().isOk());

        // Validate the Apellido in the database
        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeUpdate);
        Apellido testApellido = apellidoList.get(apellidoList.size() - 1);
        assertThat(testApellido.getValor()).isEqualTo(UPDATED_VALOR);
        assertThat(testApellido.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void putNonExistingApellido() throws Exception {
        int databaseSizeBeforeUpdate = apellidoRepository.findAll().size();
        apellido.setId(longCount.incrementAndGet());

        // Create the Apellido
        ApellidoDTO apellidoDTO = apellidoMapper.toDto(apellido);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restApellidoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, apellidoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(apellidoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Apellido in the database
        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchApellido() throws Exception {
        int databaseSizeBeforeUpdate = apellidoRepository.findAll().size();
        apellido.setId(longCount.incrementAndGet());

        // Create the Apellido
        ApellidoDTO apellidoDTO = apellidoMapper.toDto(apellido);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restApellidoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(apellidoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Apellido in the database
        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamApellido() throws Exception {
        int databaseSizeBeforeUpdate = apellidoRepository.findAll().size();
        apellido.setId(longCount.incrementAndGet());

        // Create the Apellido
        ApellidoDTO apellidoDTO = apellidoMapper.toDto(apellido);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restApellidoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(apellidoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Apellido in the database
        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateApellidoWithPatch() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        int databaseSizeBeforeUpdate = apellidoRepository.findAll().size();

        // Update the apellido using partial update
        Apellido partialUpdatedApellido = new Apellido();
        partialUpdatedApellido.setId(apellido.getId());

        partialUpdatedApellido.valor(UPDATED_VALOR).activo(UPDATED_ACTIVO);

        restApellidoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedApellido.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedApellido))
            )
            .andExpect(status().isOk());

        // Validate the Apellido in the database
        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeUpdate);
        Apellido testApellido = apellidoList.get(apellidoList.size() - 1);
        assertThat(testApellido.getValor()).isEqualTo(UPDATED_VALOR);
        assertThat(testApellido.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void fullUpdateApellidoWithPatch() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        int databaseSizeBeforeUpdate = apellidoRepository.findAll().size();

        // Update the apellido using partial update
        Apellido partialUpdatedApellido = new Apellido();
        partialUpdatedApellido.setId(apellido.getId());

        partialUpdatedApellido.valor(UPDATED_VALOR).activo(UPDATED_ACTIVO);

        restApellidoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedApellido.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedApellido))
            )
            .andExpect(status().isOk());

        // Validate the Apellido in the database
        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeUpdate);
        Apellido testApellido = apellidoList.get(apellidoList.size() - 1);
        assertThat(testApellido.getValor()).isEqualTo(UPDATED_VALOR);
        assertThat(testApellido.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void patchNonExistingApellido() throws Exception {
        int databaseSizeBeforeUpdate = apellidoRepository.findAll().size();
        apellido.setId(longCount.incrementAndGet());

        // Create the Apellido
        ApellidoDTO apellidoDTO = apellidoMapper.toDto(apellido);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restApellidoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, apellidoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(apellidoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Apellido in the database
        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchApellido() throws Exception {
        int databaseSizeBeforeUpdate = apellidoRepository.findAll().size();
        apellido.setId(longCount.incrementAndGet());

        // Create the Apellido
        ApellidoDTO apellidoDTO = apellidoMapper.toDto(apellido);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restApellidoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(apellidoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Apellido in the database
        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamApellido() throws Exception {
        int databaseSizeBeforeUpdate = apellidoRepository.findAll().size();
        apellido.setId(longCount.incrementAndGet());

        // Create the Apellido
        ApellidoDTO apellidoDTO = apellidoMapper.toDto(apellido);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restApellidoMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(apellidoDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Apellido in the database
        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteApellido() throws Exception {
        // Initialize the database
        apellidoRepository.saveAndFlush(apellido);

        int databaseSizeBeforeDelete = apellidoRepository.findAll().size();

        // Delete the apellido
        restApellidoMockMvc
            .perform(delete(ENTITY_API_URL_ID, apellido.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<Apellido> apellidoList = apellidoRepository.findAll();
        assertThat(apellidoList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
