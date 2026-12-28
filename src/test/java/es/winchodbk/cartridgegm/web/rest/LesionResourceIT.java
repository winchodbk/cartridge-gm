package es.winchodbk.cartridgegm.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import es.winchodbk.cartridgegm.IntegrationTest;
import es.winchodbk.cartridgegm.domain.Lesion;
import es.winchodbk.cartridgegm.repository.LesionRepository;
import es.winchodbk.cartridgegm.service.dto.LesionDTO;
import es.winchodbk.cartridgegm.service.mapper.LesionMapper;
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
 * Integration tests for the {@link LesionResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class LesionResourceIT {

    private static final String DEFAULT_CODIGO = "AAAAAAAAAA";
    private static final String UPDATED_CODIGO = "BBBBBBBBBB";

    private static final String DEFAULT_NOMBRE_ES = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_ES = "BBBBBBBBBB";

    private static final String DEFAULT_NOMBRE_EN = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_EN = "BBBBBBBBBB";

    private static final Double DEFAULT_PROBABILIDAD = 0D;
    private static final Double UPDATED_PROBABILIDAD = 1D;
    private static final Double SMALLER_PROBABILIDAD = 0D - 1D;

    private static final Integer DEFAULT_DURACION_MIN_JORNADAS = 1;
    private static final Integer UPDATED_DURACION_MIN_JORNADAS = 2;
    private static final Integer SMALLER_DURACION_MIN_JORNADAS = 1 - 1;

    private static final Integer DEFAULT_DURACION_MAX_JORNADAS = 1;
    private static final Integer UPDATED_DURACION_MAX_JORNADAS = 2;
    private static final Integer SMALLER_DURACION_MAX_JORNADAS = 1 - 1;

    private static final Integer DEFAULT_PENALIZACION_RATING = 0;
    private static final Integer UPDATED_PENALIZACION_RATING = 1;
    private static final Integer SMALLER_PENALIZACION_RATING = 0 - 1;

    private static final Boolean DEFAULT_ACTIVO = false;
    private static final Boolean UPDATED_ACTIVO = true;

    private static final String ENTITY_API_URL = "/api/lesions";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private LesionRepository lesionRepository;

    @Autowired
    private LesionMapper lesionMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restLesionMockMvc;

    private Lesion lesion;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Lesion createEntity(EntityManager em) {
        Lesion lesion = new Lesion()
            .codigo(DEFAULT_CODIGO)
            .nombreEs(DEFAULT_NOMBRE_ES)
            .nombreEn(DEFAULT_NOMBRE_EN)
            .probabilidad(DEFAULT_PROBABILIDAD)
            .duracionMinJornadas(DEFAULT_DURACION_MIN_JORNADAS)
            .duracionMaxJornadas(DEFAULT_DURACION_MAX_JORNADAS)
            .penalizacionRating(DEFAULT_PENALIZACION_RATING)
            .activo(DEFAULT_ACTIVO);
        return lesion;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Lesion createUpdatedEntity(EntityManager em) {
        Lesion lesion = new Lesion()
            .codigo(UPDATED_CODIGO)
            .nombreEs(UPDATED_NOMBRE_ES)
            .nombreEn(UPDATED_NOMBRE_EN)
            .probabilidad(UPDATED_PROBABILIDAD)
            .duracionMinJornadas(UPDATED_DURACION_MIN_JORNADAS)
            .duracionMaxJornadas(UPDATED_DURACION_MAX_JORNADAS)
            .penalizacionRating(UPDATED_PENALIZACION_RATING)
            .activo(UPDATED_ACTIVO);
        return lesion;
    }

    @BeforeEach
    public void initTest() {
        lesion = createEntity(em);
    }

    @Test
    @Transactional
    void createLesion() throws Exception {
        int databaseSizeBeforeCreate = lesionRepository.findAll().size();
        // Create the Lesion
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);
        restLesionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(lesionDTO)))
            .andExpect(status().isCreated());

        // Validate the Lesion in the database
        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeCreate + 1);
        Lesion testLesion = lesionList.get(lesionList.size() - 1);
        assertThat(testLesion.getCodigo()).isEqualTo(DEFAULT_CODIGO);
        assertThat(testLesion.getNombreEs()).isEqualTo(DEFAULT_NOMBRE_ES);
        assertThat(testLesion.getNombreEn()).isEqualTo(DEFAULT_NOMBRE_EN);
        assertThat(testLesion.getProbabilidad()).isEqualTo(DEFAULT_PROBABILIDAD);
        assertThat(testLesion.getDuracionMinJornadas()).isEqualTo(DEFAULT_DURACION_MIN_JORNADAS);
        assertThat(testLesion.getDuracionMaxJornadas()).isEqualTo(DEFAULT_DURACION_MAX_JORNADAS);
        assertThat(testLesion.getPenalizacionRating()).isEqualTo(DEFAULT_PENALIZACION_RATING);
        assertThat(testLesion.getActivo()).isEqualTo(DEFAULT_ACTIVO);
    }

    @Test
    @Transactional
    void createLesionWithExistingId() throws Exception {
        // Create the Lesion with an existing ID
        lesion.setId(1L);
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        int databaseSizeBeforeCreate = lesionRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restLesionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(lesionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Lesion in the database
        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodigoIsRequired() throws Exception {
        int databaseSizeBeforeTest = lesionRepository.findAll().size();
        // set the field null
        lesion.setCodigo(null);

        // Create the Lesion, which fails.
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        restLesionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(lesionDTO)))
            .andExpect(status().isBadRequest());

        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNombreEsIsRequired() throws Exception {
        int databaseSizeBeforeTest = lesionRepository.findAll().size();
        // set the field null
        lesion.setNombreEs(null);

        // Create the Lesion, which fails.
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        restLesionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(lesionDTO)))
            .andExpect(status().isBadRequest());

        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNombreEnIsRequired() throws Exception {
        int databaseSizeBeforeTest = lesionRepository.findAll().size();
        // set the field null
        lesion.setNombreEn(null);

        // Create the Lesion, which fails.
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        restLesionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(lesionDTO)))
            .andExpect(status().isBadRequest());

        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkProbabilidadIsRequired() throws Exception {
        int databaseSizeBeforeTest = lesionRepository.findAll().size();
        // set the field null
        lesion.setProbabilidad(null);

        // Create the Lesion, which fails.
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        restLesionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(lesionDTO)))
            .andExpect(status().isBadRequest());

        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDuracionMinJornadasIsRequired() throws Exception {
        int databaseSizeBeforeTest = lesionRepository.findAll().size();
        // set the field null
        lesion.setDuracionMinJornadas(null);

        // Create the Lesion, which fails.
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        restLesionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(lesionDTO)))
            .andExpect(status().isBadRequest());

        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDuracionMaxJornadasIsRequired() throws Exception {
        int databaseSizeBeforeTest = lesionRepository.findAll().size();
        // set the field null
        lesion.setDuracionMaxJornadas(null);

        // Create the Lesion, which fails.
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        restLesionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(lesionDTO)))
            .andExpect(status().isBadRequest());

        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPenalizacionRatingIsRequired() throws Exception {
        int databaseSizeBeforeTest = lesionRepository.findAll().size();
        // set the field null
        lesion.setPenalizacionRating(null);

        // Create the Lesion, which fails.
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        restLesionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(lesionDTO)))
            .andExpect(status().isBadRequest());

        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllLesions() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList
        restLesionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(lesion.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigo").value(hasItem(DEFAULT_CODIGO)))
            .andExpect(jsonPath("$.[*].nombreEs").value(hasItem(DEFAULT_NOMBRE_ES)))
            .andExpect(jsonPath("$.[*].nombreEn").value(hasItem(DEFAULT_NOMBRE_EN)))
            .andExpect(jsonPath("$.[*].probabilidad").value(hasItem(DEFAULT_PROBABILIDAD.doubleValue())))
            .andExpect(jsonPath("$.[*].duracionMinJornadas").value(hasItem(DEFAULT_DURACION_MIN_JORNADAS)))
            .andExpect(jsonPath("$.[*].duracionMaxJornadas").value(hasItem(DEFAULT_DURACION_MAX_JORNADAS)))
            .andExpect(jsonPath("$.[*].penalizacionRating").value(hasItem(DEFAULT_PENALIZACION_RATING)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO.booleanValue())));
    }

    @Test
    @Transactional
    void getLesion() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get the lesion
        restLesionMockMvc
            .perform(get(ENTITY_API_URL_ID, lesion.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(lesion.getId().intValue()))
            .andExpect(jsonPath("$.codigo").value(DEFAULT_CODIGO))
            .andExpect(jsonPath("$.nombreEs").value(DEFAULT_NOMBRE_ES))
            .andExpect(jsonPath("$.nombreEn").value(DEFAULT_NOMBRE_EN))
            .andExpect(jsonPath("$.probabilidad").value(DEFAULT_PROBABILIDAD.doubleValue()))
            .andExpect(jsonPath("$.duracionMinJornadas").value(DEFAULT_DURACION_MIN_JORNADAS))
            .andExpect(jsonPath("$.duracionMaxJornadas").value(DEFAULT_DURACION_MAX_JORNADAS))
            .andExpect(jsonPath("$.penalizacionRating").value(DEFAULT_PENALIZACION_RATING))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO.booleanValue()));
    }

    @Test
    @Transactional
    void getLesionsByIdFiltering() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        Long id = lesion.getId();

        defaultLesionShouldBeFound("id.equals=" + id);
        defaultLesionShouldNotBeFound("id.notEquals=" + id);

        defaultLesionShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultLesionShouldNotBeFound("id.greaterThan=" + id);

        defaultLesionShouldBeFound("id.lessThanOrEqual=" + id);
        defaultLesionShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllLesionsByCodigoIsEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where codigo equals to DEFAULT_CODIGO
        defaultLesionShouldBeFound("codigo.equals=" + DEFAULT_CODIGO);

        // Get all the lesionList where codigo equals to UPDATED_CODIGO
        defaultLesionShouldNotBeFound("codigo.equals=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllLesionsByCodigoIsInShouldWork() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where codigo in DEFAULT_CODIGO or UPDATED_CODIGO
        defaultLesionShouldBeFound("codigo.in=" + DEFAULT_CODIGO + "," + UPDATED_CODIGO);

        // Get all the lesionList where codigo equals to UPDATED_CODIGO
        defaultLesionShouldNotBeFound("codigo.in=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllLesionsByCodigoIsNullOrNotNull() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where codigo is not null
        defaultLesionShouldBeFound("codigo.specified=true");

        // Get all the lesionList where codigo is null
        defaultLesionShouldNotBeFound("codigo.specified=false");
    }

    @Test
    @Transactional
    void getAllLesionsByCodigoContainsSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where codigo contains DEFAULT_CODIGO
        defaultLesionShouldBeFound("codigo.contains=" + DEFAULT_CODIGO);

        // Get all the lesionList where codigo contains UPDATED_CODIGO
        defaultLesionShouldNotBeFound("codigo.contains=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllLesionsByCodigoNotContainsSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where codigo does not contain DEFAULT_CODIGO
        defaultLesionShouldNotBeFound("codigo.doesNotContain=" + DEFAULT_CODIGO);

        // Get all the lesionList where codigo does not contain UPDATED_CODIGO
        defaultLesionShouldBeFound("codigo.doesNotContain=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllLesionsByNombreEsIsEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where nombreEs equals to DEFAULT_NOMBRE_ES
        defaultLesionShouldBeFound("nombreEs.equals=" + DEFAULT_NOMBRE_ES);

        // Get all the lesionList where nombreEs equals to UPDATED_NOMBRE_ES
        defaultLesionShouldNotBeFound("nombreEs.equals=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllLesionsByNombreEsIsInShouldWork() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where nombreEs in DEFAULT_NOMBRE_ES or UPDATED_NOMBRE_ES
        defaultLesionShouldBeFound("nombreEs.in=" + DEFAULT_NOMBRE_ES + "," + UPDATED_NOMBRE_ES);

        // Get all the lesionList where nombreEs equals to UPDATED_NOMBRE_ES
        defaultLesionShouldNotBeFound("nombreEs.in=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllLesionsByNombreEsIsNullOrNotNull() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where nombreEs is not null
        defaultLesionShouldBeFound("nombreEs.specified=true");

        // Get all the lesionList where nombreEs is null
        defaultLesionShouldNotBeFound("nombreEs.specified=false");
    }

    @Test
    @Transactional
    void getAllLesionsByNombreEsContainsSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where nombreEs contains DEFAULT_NOMBRE_ES
        defaultLesionShouldBeFound("nombreEs.contains=" + DEFAULT_NOMBRE_ES);

        // Get all the lesionList where nombreEs contains UPDATED_NOMBRE_ES
        defaultLesionShouldNotBeFound("nombreEs.contains=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllLesionsByNombreEsNotContainsSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where nombreEs does not contain DEFAULT_NOMBRE_ES
        defaultLesionShouldNotBeFound("nombreEs.doesNotContain=" + DEFAULT_NOMBRE_ES);

        // Get all the lesionList where nombreEs does not contain UPDATED_NOMBRE_ES
        defaultLesionShouldBeFound("nombreEs.doesNotContain=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllLesionsByNombreEnIsEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where nombreEn equals to DEFAULT_NOMBRE_EN
        defaultLesionShouldBeFound("nombreEn.equals=" + DEFAULT_NOMBRE_EN);

        // Get all the lesionList where nombreEn equals to UPDATED_NOMBRE_EN
        defaultLesionShouldNotBeFound("nombreEn.equals=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllLesionsByNombreEnIsInShouldWork() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where nombreEn in DEFAULT_NOMBRE_EN or UPDATED_NOMBRE_EN
        defaultLesionShouldBeFound("nombreEn.in=" + DEFAULT_NOMBRE_EN + "," + UPDATED_NOMBRE_EN);

        // Get all the lesionList where nombreEn equals to UPDATED_NOMBRE_EN
        defaultLesionShouldNotBeFound("nombreEn.in=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllLesionsByNombreEnIsNullOrNotNull() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where nombreEn is not null
        defaultLesionShouldBeFound("nombreEn.specified=true");

        // Get all the lesionList where nombreEn is null
        defaultLesionShouldNotBeFound("nombreEn.specified=false");
    }

    @Test
    @Transactional
    void getAllLesionsByNombreEnContainsSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where nombreEn contains DEFAULT_NOMBRE_EN
        defaultLesionShouldBeFound("nombreEn.contains=" + DEFAULT_NOMBRE_EN);

        // Get all the lesionList where nombreEn contains UPDATED_NOMBRE_EN
        defaultLesionShouldNotBeFound("nombreEn.contains=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllLesionsByNombreEnNotContainsSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where nombreEn does not contain DEFAULT_NOMBRE_EN
        defaultLesionShouldNotBeFound("nombreEn.doesNotContain=" + DEFAULT_NOMBRE_EN);

        // Get all the lesionList where nombreEn does not contain UPDATED_NOMBRE_EN
        defaultLesionShouldBeFound("nombreEn.doesNotContain=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllLesionsByProbabilidadIsEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where probabilidad equals to DEFAULT_PROBABILIDAD
        defaultLesionShouldBeFound("probabilidad.equals=" + DEFAULT_PROBABILIDAD);

        // Get all the lesionList where probabilidad equals to UPDATED_PROBABILIDAD
        defaultLesionShouldNotBeFound("probabilidad.equals=" + UPDATED_PROBABILIDAD);
    }

    @Test
    @Transactional
    void getAllLesionsByProbabilidadIsInShouldWork() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where probabilidad in DEFAULT_PROBABILIDAD or UPDATED_PROBABILIDAD
        defaultLesionShouldBeFound("probabilidad.in=" + DEFAULT_PROBABILIDAD + "," + UPDATED_PROBABILIDAD);

        // Get all the lesionList where probabilidad equals to UPDATED_PROBABILIDAD
        defaultLesionShouldNotBeFound("probabilidad.in=" + UPDATED_PROBABILIDAD);
    }

    @Test
    @Transactional
    void getAllLesionsByProbabilidadIsNullOrNotNull() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where probabilidad is not null
        defaultLesionShouldBeFound("probabilidad.specified=true");

        // Get all the lesionList where probabilidad is null
        defaultLesionShouldNotBeFound("probabilidad.specified=false");
    }

    @Test
    @Transactional
    void getAllLesionsByProbabilidadIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where probabilidad is greater than or equal to DEFAULT_PROBABILIDAD
        defaultLesionShouldBeFound("probabilidad.greaterThanOrEqual=" + DEFAULT_PROBABILIDAD);

        // Get all the lesionList where probabilidad is greater than or equal to (DEFAULT_PROBABILIDAD + 1)
        defaultLesionShouldNotBeFound("probabilidad.greaterThanOrEqual=" + (DEFAULT_PROBABILIDAD + 1));
    }

    @Test
    @Transactional
    void getAllLesionsByProbabilidadIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where probabilidad is less than or equal to DEFAULT_PROBABILIDAD
        defaultLesionShouldBeFound("probabilidad.lessThanOrEqual=" + DEFAULT_PROBABILIDAD);

        // Get all the lesionList where probabilidad is less than or equal to SMALLER_PROBABILIDAD
        defaultLesionShouldNotBeFound("probabilidad.lessThanOrEqual=" + SMALLER_PROBABILIDAD);
    }

    @Test
    @Transactional
    void getAllLesionsByProbabilidadIsLessThanSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where probabilidad is less than DEFAULT_PROBABILIDAD
        defaultLesionShouldNotBeFound("probabilidad.lessThan=" + DEFAULT_PROBABILIDAD);

        // Get all the lesionList where probabilidad is less than (DEFAULT_PROBABILIDAD + 1)
        defaultLesionShouldBeFound("probabilidad.lessThan=" + (DEFAULT_PROBABILIDAD + 1));
    }

    @Test
    @Transactional
    void getAllLesionsByProbabilidadIsGreaterThanSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where probabilidad is greater than DEFAULT_PROBABILIDAD
        defaultLesionShouldNotBeFound("probabilidad.greaterThan=" + DEFAULT_PROBABILIDAD);

        // Get all the lesionList where probabilidad is greater than SMALLER_PROBABILIDAD
        defaultLesionShouldBeFound("probabilidad.greaterThan=" + SMALLER_PROBABILIDAD);
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMinJornadasIsEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMinJornadas equals to DEFAULT_DURACION_MIN_JORNADAS
        defaultLesionShouldBeFound("duracionMinJornadas.equals=" + DEFAULT_DURACION_MIN_JORNADAS);

        // Get all the lesionList where duracionMinJornadas equals to UPDATED_DURACION_MIN_JORNADAS
        defaultLesionShouldNotBeFound("duracionMinJornadas.equals=" + UPDATED_DURACION_MIN_JORNADAS);
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMinJornadasIsInShouldWork() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMinJornadas in DEFAULT_DURACION_MIN_JORNADAS or UPDATED_DURACION_MIN_JORNADAS
        defaultLesionShouldBeFound("duracionMinJornadas.in=" + DEFAULT_DURACION_MIN_JORNADAS + "," + UPDATED_DURACION_MIN_JORNADAS);

        // Get all the lesionList where duracionMinJornadas equals to UPDATED_DURACION_MIN_JORNADAS
        defaultLesionShouldNotBeFound("duracionMinJornadas.in=" + UPDATED_DURACION_MIN_JORNADAS);
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMinJornadasIsNullOrNotNull() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMinJornadas is not null
        defaultLesionShouldBeFound("duracionMinJornadas.specified=true");

        // Get all the lesionList where duracionMinJornadas is null
        defaultLesionShouldNotBeFound("duracionMinJornadas.specified=false");
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMinJornadasIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMinJornadas is greater than or equal to DEFAULT_DURACION_MIN_JORNADAS
        defaultLesionShouldBeFound("duracionMinJornadas.greaterThanOrEqual=" + DEFAULT_DURACION_MIN_JORNADAS);

        // Get all the lesionList where duracionMinJornadas is greater than or equal to (DEFAULT_DURACION_MIN_JORNADAS + 1)
        defaultLesionShouldNotBeFound("duracionMinJornadas.greaterThanOrEqual=" + (DEFAULT_DURACION_MIN_JORNADAS + 1));
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMinJornadasIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMinJornadas is less than or equal to DEFAULT_DURACION_MIN_JORNADAS
        defaultLesionShouldBeFound("duracionMinJornadas.lessThanOrEqual=" + DEFAULT_DURACION_MIN_JORNADAS);

        // Get all the lesionList where duracionMinJornadas is less than or equal to SMALLER_DURACION_MIN_JORNADAS
        defaultLesionShouldNotBeFound("duracionMinJornadas.lessThanOrEqual=" + SMALLER_DURACION_MIN_JORNADAS);
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMinJornadasIsLessThanSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMinJornadas is less than DEFAULT_DURACION_MIN_JORNADAS
        defaultLesionShouldNotBeFound("duracionMinJornadas.lessThan=" + DEFAULT_DURACION_MIN_JORNADAS);

        // Get all the lesionList where duracionMinJornadas is less than (DEFAULT_DURACION_MIN_JORNADAS + 1)
        defaultLesionShouldBeFound("duracionMinJornadas.lessThan=" + (DEFAULT_DURACION_MIN_JORNADAS + 1));
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMinJornadasIsGreaterThanSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMinJornadas is greater than DEFAULT_DURACION_MIN_JORNADAS
        defaultLesionShouldNotBeFound("duracionMinJornadas.greaterThan=" + DEFAULT_DURACION_MIN_JORNADAS);

        // Get all the lesionList where duracionMinJornadas is greater than SMALLER_DURACION_MIN_JORNADAS
        defaultLesionShouldBeFound("duracionMinJornadas.greaterThan=" + SMALLER_DURACION_MIN_JORNADAS);
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMaxJornadasIsEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMaxJornadas equals to DEFAULT_DURACION_MAX_JORNADAS
        defaultLesionShouldBeFound("duracionMaxJornadas.equals=" + DEFAULT_DURACION_MAX_JORNADAS);

        // Get all the lesionList where duracionMaxJornadas equals to UPDATED_DURACION_MAX_JORNADAS
        defaultLesionShouldNotBeFound("duracionMaxJornadas.equals=" + UPDATED_DURACION_MAX_JORNADAS);
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMaxJornadasIsInShouldWork() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMaxJornadas in DEFAULT_DURACION_MAX_JORNADAS or UPDATED_DURACION_MAX_JORNADAS
        defaultLesionShouldBeFound("duracionMaxJornadas.in=" + DEFAULT_DURACION_MAX_JORNADAS + "," + UPDATED_DURACION_MAX_JORNADAS);

        // Get all the lesionList where duracionMaxJornadas equals to UPDATED_DURACION_MAX_JORNADAS
        defaultLesionShouldNotBeFound("duracionMaxJornadas.in=" + UPDATED_DURACION_MAX_JORNADAS);
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMaxJornadasIsNullOrNotNull() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMaxJornadas is not null
        defaultLesionShouldBeFound("duracionMaxJornadas.specified=true");

        // Get all the lesionList where duracionMaxJornadas is null
        defaultLesionShouldNotBeFound("duracionMaxJornadas.specified=false");
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMaxJornadasIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMaxJornadas is greater than or equal to DEFAULT_DURACION_MAX_JORNADAS
        defaultLesionShouldBeFound("duracionMaxJornadas.greaterThanOrEqual=" + DEFAULT_DURACION_MAX_JORNADAS);

        // Get all the lesionList where duracionMaxJornadas is greater than or equal to (DEFAULT_DURACION_MAX_JORNADAS + 1)
        defaultLesionShouldNotBeFound("duracionMaxJornadas.greaterThanOrEqual=" + (DEFAULT_DURACION_MAX_JORNADAS + 1));
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMaxJornadasIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMaxJornadas is less than or equal to DEFAULT_DURACION_MAX_JORNADAS
        defaultLesionShouldBeFound("duracionMaxJornadas.lessThanOrEqual=" + DEFAULT_DURACION_MAX_JORNADAS);

        // Get all the lesionList where duracionMaxJornadas is less than or equal to SMALLER_DURACION_MAX_JORNADAS
        defaultLesionShouldNotBeFound("duracionMaxJornadas.lessThanOrEqual=" + SMALLER_DURACION_MAX_JORNADAS);
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMaxJornadasIsLessThanSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMaxJornadas is less than DEFAULT_DURACION_MAX_JORNADAS
        defaultLesionShouldNotBeFound("duracionMaxJornadas.lessThan=" + DEFAULT_DURACION_MAX_JORNADAS);

        // Get all the lesionList where duracionMaxJornadas is less than (DEFAULT_DURACION_MAX_JORNADAS + 1)
        defaultLesionShouldBeFound("duracionMaxJornadas.lessThan=" + (DEFAULT_DURACION_MAX_JORNADAS + 1));
    }

    @Test
    @Transactional
    void getAllLesionsByDuracionMaxJornadasIsGreaterThanSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where duracionMaxJornadas is greater than DEFAULT_DURACION_MAX_JORNADAS
        defaultLesionShouldNotBeFound("duracionMaxJornadas.greaterThan=" + DEFAULT_DURACION_MAX_JORNADAS);

        // Get all the lesionList where duracionMaxJornadas is greater than SMALLER_DURACION_MAX_JORNADAS
        defaultLesionShouldBeFound("duracionMaxJornadas.greaterThan=" + SMALLER_DURACION_MAX_JORNADAS);
    }

    @Test
    @Transactional
    void getAllLesionsByPenalizacionRatingIsEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where penalizacionRating equals to DEFAULT_PENALIZACION_RATING
        defaultLesionShouldBeFound("penalizacionRating.equals=" + DEFAULT_PENALIZACION_RATING);

        // Get all the lesionList where penalizacionRating equals to UPDATED_PENALIZACION_RATING
        defaultLesionShouldNotBeFound("penalizacionRating.equals=" + UPDATED_PENALIZACION_RATING);
    }

    @Test
    @Transactional
    void getAllLesionsByPenalizacionRatingIsInShouldWork() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where penalizacionRating in DEFAULT_PENALIZACION_RATING or UPDATED_PENALIZACION_RATING
        defaultLesionShouldBeFound("penalizacionRating.in=" + DEFAULT_PENALIZACION_RATING + "," + UPDATED_PENALIZACION_RATING);

        // Get all the lesionList where penalizacionRating equals to UPDATED_PENALIZACION_RATING
        defaultLesionShouldNotBeFound("penalizacionRating.in=" + UPDATED_PENALIZACION_RATING);
    }

    @Test
    @Transactional
    void getAllLesionsByPenalizacionRatingIsNullOrNotNull() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where penalizacionRating is not null
        defaultLesionShouldBeFound("penalizacionRating.specified=true");

        // Get all the lesionList where penalizacionRating is null
        defaultLesionShouldNotBeFound("penalizacionRating.specified=false");
    }

    @Test
    @Transactional
    void getAllLesionsByPenalizacionRatingIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where penalizacionRating is greater than or equal to DEFAULT_PENALIZACION_RATING
        defaultLesionShouldBeFound("penalizacionRating.greaterThanOrEqual=" + DEFAULT_PENALIZACION_RATING);

        // Get all the lesionList where penalizacionRating is greater than or equal to (DEFAULT_PENALIZACION_RATING + 1)
        defaultLesionShouldNotBeFound("penalizacionRating.greaterThanOrEqual=" + (DEFAULT_PENALIZACION_RATING + 1));
    }

    @Test
    @Transactional
    void getAllLesionsByPenalizacionRatingIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where penalizacionRating is less than or equal to DEFAULT_PENALIZACION_RATING
        defaultLesionShouldBeFound("penalizacionRating.lessThanOrEqual=" + DEFAULT_PENALIZACION_RATING);

        // Get all the lesionList where penalizacionRating is less than or equal to SMALLER_PENALIZACION_RATING
        defaultLesionShouldNotBeFound("penalizacionRating.lessThanOrEqual=" + SMALLER_PENALIZACION_RATING);
    }

    @Test
    @Transactional
    void getAllLesionsByPenalizacionRatingIsLessThanSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where penalizacionRating is less than DEFAULT_PENALIZACION_RATING
        defaultLesionShouldNotBeFound("penalizacionRating.lessThan=" + DEFAULT_PENALIZACION_RATING);

        // Get all the lesionList where penalizacionRating is less than (DEFAULT_PENALIZACION_RATING + 1)
        defaultLesionShouldBeFound("penalizacionRating.lessThan=" + (DEFAULT_PENALIZACION_RATING + 1));
    }

    @Test
    @Transactional
    void getAllLesionsByPenalizacionRatingIsGreaterThanSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where penalizacionRating is greater than DEFAULT_PENALIZACION_RATING
        defaultLesionShouldNotBeFound("penalizacionRating.greaterThan=" + DEFAULT_PENALIZACION_RATING);

        // Get all the lesionList where penalizacionRating is greater than SMALLER_PENALIZACION_RATING
        defaultLesionShouldBeFound("penalizacionRating.greaterThan=" + SMALLER_PENALIZACION_RATING);
    }

    @Test
    @Transactional
    void getAllLesionsByActivoIsEqualToSomething() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where activo equals to DEFAULT_ACTIVO
        defaultLesionShouldBeFound("activo.equals=" + DEFAULT_ACTIVO);

        // Get all the lesionList where activo equals to UPDATED_ACTIVO
        defaultLesionShouldNotBeFound("activo.equals=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllLesionsByActivoIsInShouldWork() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where activo in DEFAULT_ACTIVO or UPDATED_ACTIVO
        defaultLesionShouldBeFound("activo.in=" + DEFAULT_ACTIVO + "," + UPDATED_ACTIVO);

        // Get all the lesionList where activo equals to UPDATED_ACTIVO
        defaultLesionShouldNotBeFound("activo.in=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllLesionsByActivoIsNullOrNotNull() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        // Get all the lesionList where activo is not null
        defaultLesionShouldBeFound("activo.specified=true");

        // Get all the lesionList where activo is null
        defaultLesionShouldNotBeFound("activo.specified=false");
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultLesionShouldBeFound(String filter) throws Exception {
        restLesionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(lesion.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigo").value(hasItem(DEFAULT_CODIGO)))
            .andExpect(jsonPath("$.[*].nombreEs").value(hasItem(DEFAULT_NOMBRE_ES)))
            .andExpect(jsonPath("$.[*].nombreEn").value(hasItem(DEFAULT_NOMBRE_EN)))
            .andExpect(jsonPath("$.[*].probabilidad").value(hasItem(DEFAULT_PROBABILIDAD.doubleValue())))
            .andExpect(jsonPath("$.[*].duracionMinJornadas").value(hasItem(DEFAULT_DURACION_MIN_JORNADAS)))
            .andExpect(jsonPath("$.[*].duracionMaxJornadas").value(hasItem(DEFAULT_DURACION_MAX_JORNADAS)))
            .andExpect(jsonPath("$.[*].penalizacionRating").value(hasItem(DEFAULT_PENALIZACION_RATING)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO.booleanValue())));

        // Check, that the count call also returns 1
        restLesionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultLesionShouldNotBeFound(String filter) throws Exception {
        restLesionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restLesionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingLesion() throws Exception {
        // Get the lesion
        restLesionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingLesion() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        int databaseSizeBeforeUpdate = lesionRepository.findAll().size();

        // Update the lesion
        Lesion updatedLesion = lesionRepository.findById(lesion.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedLesion are not directly saved in db
        em.detach(updatedLesion);
        updatedLesion
            .codigo(UPDATED_CODIGO)
            .nombreEs(UPDATED_NOMBRE_ES)
            .nombreEn(UPDATED_NOMBRE_EN)
            .probabilidad(UPDATED_PROBABILIDAD)
            .duracionMinJornadas(UPDATED_DURACION_MIN_JORNADAS)
            .duracionMaxJornadas(UPDATED_DURACION_MAX_JORNADAS)
            .penalizacionRating(UPDATED_PENALIZACION_RATING)
            .activo(UPDATED_ACTIVO);
        LesionDTO lesionDTO = lesionMapper.toDto(updatedLesion);

        restLesionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lesionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(lesionDTO))
            )
            .andExpect(status().isOk());

        // Validate the Lesion in the database
        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeUpdate);
        Lesion testLesion = lesionList.get(lesionList.size() - 1);
        assertThat(testLesion.getCodigo()).isEqualTo(UPDATED_CODIGO);
        assertThat(testLesion.getNombreEs()).isEqualTo(UPDATED_NOMBRE_ES);
        assertThat(testLesion.getNombreEn()).isEqualTo(UPDATED_NOMBRE_EN);
        assertThat(testLesion.getProbabilidad()).isEqualTo(UPDATED_PROBABILIDAD);
        assertThat(testLesion.getDuracionMinJornadas()).isEqualTo(UPDATED_DURACION_MIN_JORNADAS);
        assertThat(testLesion.getDuracionMaxJornadas()).isEqualTo(UPDATED_DURACION_MAX_JORNADAS);
        assertThat(testLesion.getPenalizacionRating()).isEqualTo(UPDATED_PENALIZACION_RATING);
        assertThat(testLesion.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void putNonExistingLesion() throws Exception {
        int databaseSizeBeforeUpdate = lesionRepository.findAll().size();
        lesion.setId(longCount.incrementAndGet());

        // Create the Lesion
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLesionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lesionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(lesionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Lesion in the database
        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchLesion() throws Exception {
        int databaseSizeBeforeUpdate = lesionRepository.findAll().size();
        lesion.setId(longCount.incrementAndGet());

        // Create the Lesion
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLesionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(lesionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Lesion in the database
        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamLesion() throws Exception {
        int databaseSizeBeforeUpdate = lesionRepository.findAll().size();
        lesion.setId(longCount.incrementAndGet());

        // Create the Lesion
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLesionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(lesionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Lesion in the database
        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateLesionWithPatch() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        int databaseSizeBeforeUpdate = lesionRepository.findAll().size();

        // Update the lesion using partial update
        Lesion partialUpdatedLesion = new Lesion();
        partialUpdatedLesion.setId(lesion.getId());

        partialUpdatedLesion
            .codigo(UPDATED_CODIGO)
            .nombreEn(UPDATED_NOMBRE_EN)
            .duracionMinJornadas(UPDATED_DURACION_MIN_JORNADAS)
            .duracionMaxJornadas(UPDATED_DURACION_MAX_JORNADAS)
            .penalizacionRating(UPDATED_PENALIZACION_RATING);

        restLesionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLesion.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedLesion))
            )
            .andExpect(status().isOk());

        // Validate the Lesion in the database
        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeUpdate);
        Lesion testLesion = lesionList.get(lesionList.size() - 1);
        assertThat(testLesion.getCodigo()).isEqualTo(UPDATED_CODIGO);
        assertThat(testLesion.getNombreEs()).isEqualTo(DEFAULT_NOMBRE_ES);
        assertThat(testLesion.getNombreEn()).isEqualTo(UPDATED_NOMBRE_EN);
        assertThat(testLesion.getProbabilidad()).isEqualTo(DEFAULT_PROBABILIDAD);
        assertThat(testLesion.getDuracionMinJornadas()).isEqualTo(UPDATED_DURACION_MIN_JORNADAS);
        assertThat(testLesion.getDuracionMaxJornadas()).isEqualTo(UPDATED_DURACION_MAX_JORNADAS);
        assertThat(testLesion.getPenalizacionRating()).isEqualTo(UPDATED_PENALIZACION_RATING);
        assertThat(testLesion.getActivo()).isEqualTo(DEFAULT_ACTIVO);
    }

    @Test
    @Transactional
    void fullUpdateLesionWithPatch() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        int databaseSizeBeforeUpdate = lesionRepository.findAll().size();

        // Update the lesion using partial update
        Lesion partialUpdatedLesion = new Lesion();
        partialUpdatedLesion.setId(lesion.getId());

        partialUpdatedLesion
            .codigo(UPDATED_CODIGO)
            .nombreEs(UPDATED_NOMBRE_ES)
            .nombreEn(UPDATED_NOMBRE_EN)
            .probabilidad(UPDATED_PROBABILIDAD)
            .duracionMinJornadas(UPDATED_DURACION_MIN_JORNADAS)
            .duracionMaxJornadas(UPDATED_DURACION_MAX_JORNADAS)
            .penalizacionRating(UPDATED_PENALIZACION_RATING)
            .activo(UPDATED_ACTIVO);

        restLesionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLesion.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedLesion))
            )
            .andExpect(status().isOk());

        // Validate the Lesion in the database
        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeUpdate);
        Lesion testLesion = lesionList.get(lesionList.size() - 1);
        assertThat(testLesion.getCodigo()).isEqualTo(UPDATED_CODIGO);
        assertThat(testLesion.getNombreEs()).isEqualTo(UPDATED_NOMBRE_ES);
        assertThat(testLesion.getNombreEn()).isEqualTo(UPDATED_NOMBRE_EN);
        assertThat(testLesion.getProbabilidad()).isEqualTo(UPDATED_PROBABILIDAD);
        assertThat(testLesion.getDuracionMinJornadas()).isEqualTo(UPDATED_DURACION_MIN_JORNADAS);
        assertThat(testLesion.getDuracionMaxJornadas()).isEqualTo(UPDATED_DURACION_MAX_JORNADAS);
        assertThat(testLesion.getPenalizacionRating()).isEqualTo(UPDATED_PENALIZACION_RATING);
        assertThat(testLesion.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void patchNonExistingLesion() throws Exception {
        int databaseSizeBeforeUpdate = lesionRepository.findAll().size();
        lesion.setId(longCount.incrementAndGet());

        // Create the Lesion
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLesionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, lesionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(lesionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Lesion in the database
        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchLesion() throws Exception {
        int databaseSizeBeforeUpdate = lesionRepository.findAll().size();
        lesion.setId(longCount.incrementAndGet());

        // Create the Lesion
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLesionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(lesionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Lesion in the database
        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamLesion() throws Exception {
        int databaseSizeBeforeUpdate = lesionRepository.findAll().size();
        lesion.setId(longCount.incrementAndGet());

        // Create the Lesion
        LesionDTO lesionDTO = lesionMapper.toDto(lesion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLesionMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(lesionDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Lesion in the database
        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteLesion() throws Exception {
        // Initialize the database
        lesionRepository.saveAndFlush(lesion);

        int databaseSizeBeforeDelete = lesionRepository.findAll().size();

        // Delete the lesion
        restLesionMockMvc
            .perform(delete(ENTITY_API_URL_ID, lesion.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<Lesion> lesionList = lesionRepository.findAll();
        assertThat(lesionList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
