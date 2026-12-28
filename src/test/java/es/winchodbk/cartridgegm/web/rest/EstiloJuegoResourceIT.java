package es.winchodbk.cartridgegm.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import es.winchodbk.cartridgegm.IntegrationTest;
import es.winchodbk.cartridgegm.domain.EstiloJuego;
import es.winchodbk.cartridgegm.repository.EstiloJuegoRepository;
import es.winchodbk.cartridgegm.service.dto.EstiloJuegoDTO;
import es.winchodbk.cartridgegm.service.mapper.EstiloJuegoMapper;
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
 * Integration tests for the {@link EstiloJuegoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class EstiloJuegoResourceIT {

    private static final String DEFAULT_CODIGO = "AAAAAAAAAA";
    private static final String UPDATED_CODIGO = "BBBBBBBBBB";

    private static final String DEFAULT_NOMBRE_ES = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_ES = "BBBBBBBBBB";

    private static final String DEFAULT_NOMBRE_EN = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_EN = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPCION_ES = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPCION_ES = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPCION_EN = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPCION_EN = "BBBBBBBBBB";

    private static final Double DEFAULT_RITMO = 0.5D;
    private static final Double UPDATED_RITMO = 1D;
    private static final Double SMALLER_RITMO = 0.5D - 1D;

    private static final Double DEFAULT_MULTIPLICADOR_DEFENSA = 0.5D;
    private static final Double UPDATED_MULTIPLICADOR_DEFENSA = 1D;
    private static final Double SMALLER_MULTIPLICADOR_DEFENSA = 0.5D - 1D;

    private static final Integer DEFAULT_PESO_ATAQUE_TIRO_EXT = 1;
    private static final Integer UPDATED_PESO_ATAQUE_TIRO_EXT = 2;
    private static final Integer SMALLER_PESO_ATAQUE_TIRO_EXT = 1 - 1;

    private static final Integer DEFAULT_PESO_ATAQUE_TIRO_INT = 1;
    private static final Integer UPDATED_PESO_ATAQUE_TIRO_INT = 2;
    private static final Integer SMALLER_PESO_ATAQUE_TIRO_INT = 1 - 1;

    private static final Integer DEFAULT_PESO_ATAQUE_PASE = 1;
    private static final Integer UPDATED_PESO_ATAQUE_PASE = 2;
    private static final Integer SMALLER_PESO_ATAQUE_PASE = 1 - 1;

    private static final Integer DEFAULT_PESO_ATAQUE_REBOTE = 1;
    private static final Integer UPDATED_PESO_ATAQUE_REBOTE = 2;
    private static final Integer SMALLER_PESO_ATAQUE_REBOTE = 1 - 1;

    private static final Integer DEFAULT_PESO_PUNTOS_TIRO_EXT = 1;
    private static final Integer UPDATED_PESO_PUNTOS_TIRO_EXT = 2;
    private static final Integer SMALLER_PESO_PUNTOS_TIRO_EXT = 1 - 1;

    private static final Integer DEFAULT_PESO_PUNTOS_TIRO_INT = 1;
    private static final Integer UPDATED_PESO_PUNTOS_TIRO_INT = 2;
    private static final Integer SMALLER_PESO_PUNTOS_TIRO_INT = 1 - 1;

    private static final Boolean DEFAULT_ACTIVO = false;
    private static final Boolean UPDATED_ACTIVO = true;

    private static final String ENTITY_API_URL = "/api/estilo-juegos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private EstiloJuegoRepository estiloJuegoRepository;

    @Autowired
    private EstiloJuegoMapper estiloJuegoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEstiloJuegoMockMvc;

    private EstiloJuego estiloJuego;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EstiloJuego createEntity(EntityManager em) {
        EstiloJuego estiloJuego = new EstiloJuego()
            .codigo(DEFAULT_CODIGO)
            .nombreEs(DEFAULT_NOMBRE_ES)
            .nombreEn(DEFAULT_NOMBRE_EN)
            .descripcionEs(DEFAULT_DESCRIPCION_ES)
            .descripcionEn(DEFAULT_DESCRIPCION_EN)
            .ritmo(DEFAULT_RITMO)
            .multiplicadorDefensa(DEFAULT_MULTIPLICADOR_DEFENSA)
            .pesoAtaqueTiroExt(DEFAULT_PESO_ATAQUE_TIRO_EXT)
            .pesoAtaqueTiroInt(DEFAULT_PESO_ATAQUE_TIRO_INT)
            .pesoAtaquePase(DEFAULT_PESO_ATAQUE_PASE)
            .pesoAtaqueRebote(DEFAULT_PESO_ATAQUE_REBOTE)
            .pesoPuntosTiroExt(DEFAULT_PESO_PUNTOS_TIRO_EXT)
            .pesoPuntosTiroInt(DEFAULT_PESO_PUNTOS_TIRO_INT)
            .activo(DEFAULT_ACTIVO);
        return estiloJuego;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EstiloJuego createUpdatedEntity(EntityManager em) {
        EstiloJuego estiloJuego = new EstiloJuego()
            .codigo(UPDATED_CODIGO)
            .nombreEs(UPDATED_NOMBRE_ES)
            .nombreEn(UPDATED_NOMBRE_EN)
            .descripcionEs(UPDATED_DESCRIPCION_ES)
            .descripcionEn(UPDATED_DESCRIPCION_EN)
            .ritmo(UPDATED_RITMO)
            .multiplicadorDefensa(UPDATED_MULTIPLICADOR_DEFENSA)
            .pesoAtaqueTiroExt(UPDATED_PESO_ATAQUE_TIRO_EXT)
            .pesoAtaqueTiroInt(UPDATED_PESO_ATAQUE_TIRO_INT)
            .pesoAtaquePase(UPDATED_PESO_ATAQUE_PASE)
            .pesoAtaqueRebote(UPDATED_PESO_ATAQUE_REBOTE)
            .pesoPuntosTiroExt(UPDATED_PESO_PUNTOS_TIRO_EXT)
            .pesoPuntosTiroInt(UPDATED_PESO_PUNTOS_TIRO_INT)
            .activo(UPDATED_ACTIVO);
        return estiloJuego;
    }

    @BeforeEach
    public void initTest() {
        estiloJuego = createEntity(em);
    }

    @Test
    @Transactional
    void createEstiloJuego() throws Exception {
        int databaseSizeBeforeCreate = estiloJuegoRepository.findAll().size();
        // Create the EstiloJuego
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);
        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isCreated());

        // Validate the EstiloJuego in the database
        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeCreate + 1);
        EstiloJuego testEstiloJuego = estiloJuegoList.get(estiloJuegoList.size() - 1);
        assertThat(testEstiloJuego.getCodigo()).isEqualTo(DEFAULT_CODIGO);
        assertThat(testEstiloJuego.getNombreEs()).isEqualTo(DEFAULT_NOMBRE_ES);
        assertThat(testEstiloJuego.getNombreEn()).isEqualTo(DEFAULT_NOMBRE_EN);
        assertThat(testEstiloJuego.getDescripcionEs()).isEqualTo(DEFAULT_DESCRIPCION_ES);
        assertThat(testEstiloJuego.getDescripcionEn()).isEqualTo(DEFAULT_DESCRIPCION_EN);
        assertThat(testEstiloJuego.getRitmo()).isEqualTo(DEFAULT_RITMO);
        assertThat(testEstiloJuego.getMultiplicadorDefensa()).isEqualTo(DEFAULT_MULTIPLICADOR_DEFENSA);
        assertThat(testEstiloJuego.getPesoAtaqueTiroExt()).isEqualTo(DEFAULT_PESO_ATAQUE_TIRO_EXT);
        assertThat(testEstiloJuego.getPesoAtaqueTiroInt()).isEqualTo(DEFAULT_PESO_ATAQUE_TIRO_INT);
        assertThat(testEstiloJuego.getPesoAtaquePase()).isEqualTo(DEFAULT_PESO_ATAQUE_PASE);
        assertThat(testEstiloJuego.getPesoAtaqueRebote()).isEqualTo(DEFAULT_PESO_ATAQUE_REBOTE);
        assertThat(testEstiloJuego.getPesoPuntosTiroExt()).isEqualTo(DEFAULT_PESO_PUNTOS_TIRO_EXT);
        assertThat(testEstiloJuego.getPesoPuntosTiroInt()).isEqualTo(DEFAULT_PESO_PUNTOS_TIRO_INT);
        assertThat(testEstiloJuego.getActivo()).isEqualTo(DEFAULT_ACTIVO);
    }

    @Test
    @Transactional
    void createEstiloJuegoWithExistingId() throws Exception {
        // Create the EstiloJuego with an existing ID
        estiloJuego.setId(1L);
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        int databaseSizeBeforeCreate = estiloJuegoRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EstiloJuego in the database
        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodigoIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setCodigo(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNombreEsIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setNombreEs(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNombreEnIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setNombreEn(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDescripcionEsIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setDescripcionEs(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDescripcionEnIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setDescripcionEn(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRitmoIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setRitmo(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMultiplicadorDefensaIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setMultiplicadorDefensa(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoAtaqueTiroExtIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setPesoAtaqueTiroExt(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoAtaqueTiroIntIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setPesoAtaqueTiroInt(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoAtaquePaseIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setPesoAtaquePase(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoAtaqueReboteIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setPesoAtaqueRebote(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoPuntosTiroExtIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setPesoPuntosTiroExt(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoPuntosTiroIntIsRequired() throws Exception {
        int databaseSizeBeforeTest = estiloJuegoRepository.findAll().size();
        // set the field null
        estiloJuego.setPesoPuntosTiroInt(null);

        // Create the EstiloJuego, which fails.
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllEstiloJuegos() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList
        restEstiloJuegoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(estiloJuego.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigo").value(hasItem(DEFAULT_CODIGO)))
            .andExpect(jsonPath("$.[*].nombreEs").value(hasItem(DEFAULT_NOMBRE_ES)))
            .andExpect(jsonPath("$.[*].nombreEn").value(hasItem(DEFAULT_NOMBRE_EN)))
            .andExpect(jsonPath("$.[*].descripcionEs").value(hasItem(DEFAULT_DESCRIPCION_ES)))
            .andExpect(jsonPath("$.[*].descripcionEn").value(hasItem(DEFAULT_DESCRIPCION_EN)))
            .andExpect(jsonPath("$.[*].ritmo").value(hasItem(DEFAULT_RITMO.doubleValue())))
            .andExpect(jsonPath("$.[*].multiplicadorDefensa").value(hasItem(DEFAULT_MULTIPLICADOR_DEFENSA.doubleValue())))
            .andExpect(jsonPath("$.[*].pesoAtaqueTiroExt").value(hasItem(DEFAULT_PESO_ATAQUE_TIRO_EXT)))
            .andExpect(jsonPath("$.[*].pesoAtaqueTiroInt").value(hasItem(DEFAULT_PESO_ATAQUE_TIRO_INT)))
            .andExpect(jsonPath("$.[*].pesoAtaquePase").value(hasItem(DEFAULT_PESO_ATAQUE_PASE)))
            .andExpect(jsonPath("$.[*].pesoAtaqueRebote").value(hasItem(DEFAULT_PESO_ATAQUE_REBOTE)))
            .andExpect(jsonPath("$.[*].pesoPuntosTiroExt").value(hasItem(DEFAULT_PESO_PUNTOS_TIRO_EXT)))
            .andExpect(jsonPath("$.[*].pesoPuntosTiroInt").value(hasItem(DEFAULT_PESO_PUNTOS_TIRO_INT)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO.booleanValue())));
    }

    @Test
    @Transactional
    void getEstiloJuego() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get the estiloJuego
        restEstiloJuegoMockMvc
            .perform(get(ENTITY_API_URL_ID, estiloJuego.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(estiloJuego.getId().intValue()))
            .andExpect(jsonPath("$.codigo").value(DEFAULT_CODIGO))
            .andExpect(jsonPath("$.nombreEs").value(DEFAULT_NOMBRE_ES))
            .andExpect(jsonPath("$.nombreEn").value(DEFAULT_NOMBRE_EN))
            .andExpect(jsonPath("$.descripcionEs").value(DEFAULT_DESCRIPCION_ES))
            .andExpect(jsonPath("$.descripcionEn").value(DEFAULT_DESCRIPCION_EN))
            .andExpect(jsonPath("$.ritmo").value(DEFAULT_RITMO.doubleValue()))
            .andExpect(jsonPath("$.multiplicadorDefensa").value(DEFAULT_MULTIPLICADOR_DEFENSA.doubleValue()))
            .andExpect(jsonPath("$.pesoAtaqueTiroExt").value(DEFAULT_PESO_ATAQUE_TIRO_EXT))
            .andExpect(jsonPath("$.pesoAtaqueTiroInt").value(DEFAULT_PESO_ATAQUE_TIRO_INT))
            .andExpect(jsonPath("$.pesoAtaquePase").value(DEFAULT_PESO_ATAQUE_PASE))
            .andExpect(jsonPath("$.pesoAtaqueRebote").value(DEFAULT_PESO_ATAQUE_REBOTE))
            .andExpect(jsonPath("$.pesoPuntosTiroExt").value(DEFAULT_PESO_PUNTOS_TIRO_EXT))
            .andExpect(jsonPath("$.pesoPuntosTiroInt").value(DEFAULT_PESO_PUNTOS_TIRO_INT))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO.booleanValue()));
    }

    @Test
    @Transactional
    void getEstiloJuegosByIdFiltering() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        Long id = estiloJuego.getId();

        defaultEstiloJuegoShouldBeFound("id.equals=" + id);
        defaultEstiloJuegoShouldNotBeFound("id.notEquals=" + id);

        defaultEstiloJuegoShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultEstiloJuegoShouldNotBeFound("id.greaterThan=" + id);

        defaultEstiloJuegoShouldBeFound("id.lessThanOrEqual=" + id);
        defaultEstiloJuegoShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByCodigoIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where codigo equals to DEFAULT_CODIGO
        defaultEstiloJuegoShouldBeFound("codigo.equals=" + DEFAULT_CODIGO);

        // Get all the estiloJuegoList where codigo equals to UPDATED_CODIGO
        defaultEstiloJuegoShouldNotBeFound("codigo.equals=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByCodigoIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where codigo in DEFAULT_CODIGO or UPDATED_CODIGO
        defaultEstiloJuegoShouldBeFound("codigo.in=" + DEFAULT_CODIGO + "," + UPDATED_CODIGO);

        // Get all the estiloJuegoList where codigo equals to UPDATED_CODIGO
        defaultEstiloJuegoShouldNotBeFound("codigo.in=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByCodigoIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where codigo is not null
        defaultEstiloJuegoShouldBeFound("codigo.specified=true");

        // Get all the estiloJuegoList where codigo is null
        defaultEstiloJuegoShouldNotBeFound("codigo.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByCodigoContainsSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where codigo contains DEFAULT_CODIGO
        defaultEstiloJuegoShouldBeFound("codigo.contains=" + DEFAULT_CODIGO);

        // Get all the estiloJuegoList where codigo contains UPDATED_CODIGO
        defaultEstiloJuegoShouldNotBeFound("codigo.contains=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByCodigoNotContainsSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where codigo does not contain DEFAULT_CODIGO
        defaultEstiloJuegoShouldNotBeFound("codigo.doesNotContain=" + DEFAULT_CODIGO);

        // Get all the estiloJuegoList where codigo does not contain UPDATED_CODIGO
        defaultEstiloJuegoShouldBeFound("codigo.doesNotContain=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByNombreEsIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where nombreEs equals to DEFAULT_NOMBRE_ES
        defaultEstiloJuegoShouldBeFound("nombreEs.equals=" + DEFAULT_NOMBRE_ES);

        // Get all the estiloJuegoList where nombreEs equals to UPDATED_NOMBRE_ES
        defaultEstiloJuegoShouldNotBeFound("nombreEs.equals=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByNombreEsIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where nombreEs in DEFAULT_NOMBRE_ES or UPDATED_NOMBRE_ES
        defaultEstiloJuegoShouldBeFound("nombreEs.in=" + DEFAULT_NOMBRE_ES + "," + UPDATED_NOMBRE_ES);

        // Get all the estiloJuegoList where nombreEs equals to UPDATED_NOMBRE_ES
        defaultEstiloJuegoShouldNotBeFound("nombreEs.in=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByNombreEsIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where nombreEs is not null
        defaultEstiloJuegoShouldBeFound("nombreEs.specified=true");

        // Get all the estiloJuegoList where nombreEs is null
        defaultEstiloJuegoShouldNotBeFound("nombreEs.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByNombreEsContainsSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where nombreEs contains DEFAULT_NOMBRE_ES
        defaultEstiloJuegoShouldBeFound("nombreEs.contains=" + DEFAULT_NOMBRE_ES);

        // Get all the estiloJuegoList where nombreEs contains UPDATED_NOMBRE_ES
        defaultEstiloJuegoShouldNotBeFound("nombreEs.contains=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByNombreEsNotContainsSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where nombreEs does not contain DEFAULT_NOMBRE_ES
        defaultEstiloJuegoShouldNotBeFound("nombreEs.doesNotContain=" + DEFAULT_NOMBRE_ES);

        // Get all the estiloJuegoList where nombreEs does not contain UPDATED_NOMBRE_ES
        defaultEstiloJuegoShouldBeFound("nombreEs.doesNotContain=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByNombreEnIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where nombreEn equals to DEFAULT_NOMBRE_EN
        defaultEstiloJuegoShouldBeFound("nombreEn.equals=" + DEFAULT_NOMBRE_EN);

        // Get all the estiloJuegoList where nombreEn equals to UPDATED_NOMBRE_EN
        defaultEstiloJuegoShouldNotBeFound("nombreEn.equals=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByNombreEnIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where nombreEn in DEFAULT_NOMBRE_EN or UPDATED_NOMBRE_EN
        defaultEstiloJuegoShouldBeFound("nombreEn.in=" + DEFAULT_NOMBRE_EN + "," + UPDATED_NOMBRE_EN);

        // Get all the estiloJuegoList where nombreEn equals to UPDATED_NOMBRE_EN
        defaultEstiloJuegoShouldNotBeFound("nombreEn.in=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByNombreEnIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where nombreEn is not null
        defaultEstiloJuegoShouldBeFound("nombreEn.specified=true");

        // Get all the estiloJuegoList where nombreEn is null
        defaultEstiloJuegoShouldNotBeFound("nombreEn.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByNombreEnContainsSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where nombreEn contains DEFAULT_NOMBRE_EN
        defaultEstiloJuegoShouldBeFound("nombreEn.contains=" + DEFAULT_NOMBRE_EN);

        // Get all the estiloJuegoList where nombreEn contains UPDATED_NOMBRE_EN
        defaultEstiloJuegoShouldNotBeFound("nombreEn.contains=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByNombreEnNotContainsSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where nombreEn does not contain DEFAULT_NOMBRE_EN
        defaultEstiloJuegoShouldNotBeFound("nombreEn.doesNotContain=" + DEFAULT_NOMBRE_EN);

        // Get all the estiloJuegoList where nombreEn does not contain UPDATED_NOMBRE_EN
        defaultEstiloJuegoShouldBeFound("nombreEn.doesNotContain=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByDescripcionEsIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where descripcionEs equals to DEFAULT_DESCRIPCION_ES
        defaultEstiloJuegoShouldBeFound("descripcionEs.equals=" + DEFAULT_DESCRIPCION_ES);

        // Get all the estiloJuegoList where descripcionEs equals to UPDATED_DESCRIPCION_ES
        defaultEstiloJuegoShouldNotBeFound("descripcionEs.equals=" + UPDATED_DESCRIPCION_ES);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByDescripcionEsIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where descripcionEs in DEFAULT_DESCRIPCION_ES or UPDATED_DESCRIPCION_ES
        defaultEstiloJuegoShouldBeFound("descripcionEs.in=" + DEFAULT_DESCRIPCION_ES + "," + UPDATED_DESCRIPCION_ES);

        // Get all the estiloJuegoList where descripcionEs equals to UPDATED_DESCRIPCION_ES
        defaultEstiloJuegoShouldNotBeFound("descripcionEs.in=" + UPDATED_DESCRIPCION_ES);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByDescripcionEsIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where descripcionEs is not null
        defaultEstiloJuegoShouldBeFound("descripcionEs.specified=true");

        // Get all the estiloJuegoList where descripcionEs is null
        defaultEstiloJuegoShouldNotBeFound("descripcionEs.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByDescripcionEsContainsSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where descripcionEs contains DEFAULT_DESCRIPCION_ES
        defaultEstiloJuegoShouldBeFound("descripcionEs.contains=" + DEFAULT_DESCRIPCION_ES);

        // Get all the estiloJuegoList where descripcionEs contains UPDATED_DESCRIPCION_ES
        defaultEstiloJuegoShouldNotBeFound("descripcionEs.contains=" + UPDATED_DESCRIPCION_ES);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByDescripcionEsNotContainsSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where descripcionEs does not contain DEFAULT_DESCRIPCION_ES
        defaultEstiloJuegoShouldNotBeFound("descripcionEs.doesNotContain=" + DEFAULT_DESCRIPCION_ES);

        // Get all the estiloJuegoList where descripcionEs does not contain UPDATED_DESCRIPCION_ES
        defaultEstiloJuegoShouldBeFound("descripcionEs.doesNotContain=" + UPDATED_DESCRIPCION_ES);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByDescripcionEnIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where descripcionEn equals to DEFAULT_DESCRIPCION_EN
        defaultEstiloJuegoShouldBeFound("descripcionEn.equals=" + DEFAULT_DESCRIPCION_EN);

        // Get all the estiloJuegoList where descripcionEn equals to UPDATED_DESCRIPCION_EN
        defaultEstiloJuegoShouldNotBeFound("descripcionEn.equals=" + UPDATED_DESCRIPCION_EN);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByDescripcionEnIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where descripcionEn in DEFAULT_DESCRIPCION_EN or UPDATED_DESCRIPCION_EN
        defaultEstiloJuegoShouldBeFound("descripcionEn.in=" + DEFAULT_DESCRIPCION_EN + "," + UPDATED_DESCRIPCION_EN);

        // Get all the estiloJuegoList where descripcionEn equals to UPDATED_DESCRIPCION_EN
        defaultEstiloJuegoShouldNotBeFound("descripcionEn.in=" + UPDATED_DESCRIPCION_EN);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByDescripcionEnIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where descripcionEn is not null
        defaultEstiloJuegoShouldBeFound("descripcionEn.specified=true");

        // Get all the estiloJuegoList where descripcionEn is null
        defaultEstiloJuegoShouldNotBeFound("descripcionEn.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByDescripcionEnContainsSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where descripcionEn contains DEFAULT_DESCRIPCION_EN
        defaultEstiloJuegoShouldBeFound("descripcionEn.contains=" + DEFAULT_DESCRIPCION_EN);

        // Get all the estiloJuegoList where descripcionEn contains UPDATED_DESCRIPCION_EN
        defaultEstiloJuegoShouldNotBeFound("descripcionEn.contains=" + UPDATED_DESCRIPCION_EN);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByDescripcionEnNotContainsSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where descripcionEn does not contain DEFAULT_DESCRIPCION_EN
        defaultEstiloJuegoShouldNotBeFound("descripcionEn.doesNotContain=" + DEFAULT_DESCRIPCION_EN);

        // Get all the estiloJuegoList where descripcionEn does not contain UPDATED_DESCRIPCION_EN
        defaultEstiloJuegoShouldBeFound("descripcionEn.doesNotContain=" + UPDATED_DESCRIPCION_EN);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByRitmoIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where ritmo equals to DEFAULT_RITMO
        defaultEstiloJuegoShouldBeFound("ritmo.equals=" + DEFAULT_RITMO);

        // Get all the estiloJuegoList where ritmo equals to UPDATED_RITMO
        defaultEstiloJuegoShouldNotBeFound("ritmo.equals=" + UPDATED_RITMO);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByRitmoIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where ritmo in DEFAULT_RITMO or UPDATED_RITMO
        defaultEstiloJuegoShouldBeFound("ritmo.in=" + DEFAULT_RITMO + "," + UPDATED_RITMO);

        // Get all the estiloJuegoList where ritmo equals to UPDATED_RITMO
        defaultEstiloJuegoShouldNotBeFound("ritmo.in=" + UPDATED_RITMO);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByRitmoIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where ritmo is not null
        defaultEstiloJuegoShouldBeFound("ritmo.specified=true");

        // Get all the estiloJuegoList where ritmo is null
        defaultEstiloJuegoShouldNotBeFound("ritmo.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByRitmoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where ritmo is greater than or equal to DEFAULT_RITMO
        defaultEstiloJuegoShouldBeFound("ritmo.greaterThanOrEqual=" + DEFAULT_RITMO);

        // Get all the estiloJuegoList where ritmo is greater than or equal to (DEFAULT_RITMO + 1)
        defaultEstiloJuegoShouldNotBeFound("ritmo.greaterThanOrEqual=" + (DEFAULT_RITMO + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByRitmoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where ritmo is less than or equal to DEFAULT_RITMO
        defaultEstiloJuegoShouldBeFound("ritmo.lessThanOrEqual=" + DEFAULT_RITMO);

        // Get all the estiloJuegoList where ritmo is less than or equal to SMALLER_RITMO
        defaultEstiloJuegoShouldNotBeFound("ritmo.lessThanOrEqual=" + SMALLER_RITMO);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByRitmoIsLessThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where ritmo is less than DEFAULT_RITMO
        defaultEstiloJuegoShouldNotBeFound("ritmo.lessThan=" + DEFAULT_RITMO);

        // Get all the estiloJuegoList where ritmo is less than (DEFAULT_RITMO + 1)
        defaultEstiloJuegoShouldBeFound("ritmo.lessThan=" + (DEFAULT_RITMO + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByRitmoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where ritmo is greater than DEFAULT_RITMO
        defaultEstiloJuegoShouldNotBeFound("ritmo.greaterThan=" + DEFAULT_RITMO);

        // Get all the estiloJuegoList where ritmo is greater than SMALLER_RITMO
        defaultEstiloJuegoShouldBeFound("ritmo.greaterThan=" + SMALLER_RITMO);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByMultiplicadorDefensaIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where multiplicadorDefensa equals to DEFAULT_MULTIPLICADOR_DEFENSA
        defaultEstiloJuegoShouldBeFound("multiplicadorDefensa.equals=" + DEFAULT_MULTIPLICADOR_DEFENSA);

        // Get all the estiloJuegoList where multiplicadorDefensa equals to UPDATED_MULTIPLICADOR_DEFENSA
        defaultEstiloJuegoShouldNotBeFound("multiplicadorDefensa.equals=" + UPDATED_MULTIPLICADOR_DEFENSA);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByMultiplicadorDefensaIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where multiplicadorDefensa in DEFAULT_MULTIPLICADOR_DEFENSA or UPDATED_MULTIPLICADOR_DEFENSA
        defaultEstiloJuegoShouldBeFound("multiplicadorDefensa.in=" + DEFAULT_MULTIPLICADOR_DEFENSA + "," + UPDATED_MULTIPLICADOR_DEFENSA);

        // Get all the estiloJuegoList where multiplicadorDefensa equals to UPDATED_MULTIPLICADOR_DEFENSA
        defaultEstiloJuegoShouldNotBeFound("multiplicadorDefensa.in=" + UPDATED_MULTIPLICADOR_DEFENSA);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByMultiplicadorDefensaIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where multiplicadorDefensa is not null
        defaultEstiloJuegoShouldBeFound("multiplicadorDefensa.specified=true");

        // Get all the estiloJuegoList where multiplicadorDefensa is null
        defaultEstiloJuegoShouldNotBeFound("multiplicadorDefensa.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByMultiplicadorDefensaIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where multiplicadorDefensa is greater than or equal to DEFAULT_MULTIPLICADOR_DEFENSA
        defaultEstiloJuegoShouldBeFound("multiplicadorDefensa.greaterThanOrEqual=" + DEFAULT_MULTIPLICADOR_DEFENSA);

        // Get all the estiloJuegoList where multiplicadorDefensa is greater than or equal to (DEFAULT_MULTIPLICADOR_DEFENSA + 1)
        defaultEstiloJuegoShouldNotBeFound("multiplicadorDefensa.greaterThanOrEqual=" + (DEFAULT_MULTIPLICADOR_DEFENSA + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByMultiplicadorDefensaIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where multiplicadorDefensa is less than or equal to DEFAULT_MULTIPLICADOR_DEFENSA
        defaultEstiloJuegoShouldBeFound("multiplicadorDefensa.lessThanOrEqual=" + DEFAULT_MULTIPLICADOR_DEFENSA);

        // Get all the estiloJuegoList where multiplicadorDefensa is less than or equal to SMALLER_MULTIPLICADOR_DEFENSA
        defaultEstiloJuegoShouldNotBeFound("multiplicadorDefensa.lessThanOrEqual=" + SMALLER_MULTIPLICADOR_DEFENSA);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByMultiplicadorDefensaIsLessThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where multiplicadorDefensa is less than DEFAULT_MULTIPLICADOR_DEFENSA
        defaultEstiloJuegoShouldNotBeFound("multiplicadorDefensa.lessThan=" + DEFAULT_MULTIPLICADOR_DEFENSA);

        // Get all the estiloJuegoList where multiplicadorDefensa is less than (DEFAULT_MULTIPLICADOR_DEFENSA + 1)
        defaultEstiloJuegoShouldBeFound("multiplicadorDefensa.lessThan=" + (DEFAULT_MULTIPLICADOR_DEFENSA + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByMultiplicadorDefensaIsGreaterThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where multiplicadorDefensa is greater than DEFAULT_MULTIPLICADOR_DEFENSA
        defaultEstiloJuegoShouldNotBeFound("multiplicadorDefensa.greaterThan=" + DEFAULT_MULTIPLICADOR_DEFENSA);

        // Get all the estiloJuegoList where multiplicadorDefensa is greater than SMALLER_MULTIPLICADOR_DEFENSA
        defaultEstiloJuegoShouldBeFound("multiplicadorDefensa.greaterThan=" + SMALLER_MULTIPLICADOR_DEFENSA);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroExtIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt equals to DEFAULT_PESO_ATAQUE_TIRO_EXT
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroExt.equals=" + DEFAULT_PESO_ATAQUE_TIRO_EXT);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt equals to UPDATED_PESO_ATAQUE_TIRO_EXT
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroExt.equals=" + UPDATED_PESO_ATAQUE_TIRO_EXT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroExtIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt in DEFAULT_PESO_ATAQUE_TIRO_EXT or UPDATED_PESO_ATAQUE_TIRO_EXT
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroExt.in=" + DEFAULT_PESO_ATAQUE_TIRO_EXT + "," + UPDATED_PESO_ATAQUE_TIRO_EXT);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt equals to UPDATED_PESO_ATAQUE_TIRO_EXT
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroExt.in=" + UPDATED_PESO_ATAQUE_TIRO_EXT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroExtIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt is not null
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroExt.specified=true");

        // Get all the estiloJuegoList where pesoAtaqueTiroExt is null
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroExt.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroExtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt is greater than or equal to DEFAULT_PESO_ATAQUE_TIRO_EXT
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroExt.greaterThanOrEqual=" + DEFAULT_PESO_ATAQUE_TIRO_EXT);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt is greater than or equal to (DEFAULT_PESO_ATAQUE_TIRO_EXT + 1)
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroExt.greaterThanOrEqual=" + (DEFAULT_PESO_ATAQUE_TIRO_EXT + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroExtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt is less than or equal to DEFAULT_PESO_ATAQUE_TIRO_EXT
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroExt.lessThanOrEqual=" + DEFAULT_PESO_ATAQUE_TIRO_EXT);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt is less than or equal to SMALLER_PESO_ATAQUE_TIRO_EXT
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroExt.lessThanOrEqual=" + SMALLER_PESO_ATAQUE_TIRO_EXT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroExtIsLessThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt is less than DEFAULT_PESO_ATAQUE_TIRO_EXT
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroExt.lessThan=" + DEFAULT_PESO_ATAQUE_TIRO_EXT);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt is less than (DEFAULT_PESO_ATAQUE_TIRO_EXT + 1)
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroExt.lessThan=" + (DEFAULT_PESO_ATAQUE_TIRO_EXT + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroExtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt is greater than DEFAULT_PESO_ATAQUE_TIRO_EXT
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroExt.greaterThan=" + DEFAULT_PESO_ATAQUE_TIRO_EXT);

        // Get all the estiloJuegoList where pesoAtaqueTiroExt is greater than SMALLER_PESO_ATAQUE_TIRO_EXT
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroExt.greaterThan=" + SMALLER_PESO_ATAQUE_TIRO_EXT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroIntIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt equals to DEFAULT_PESO_ATAQUE_TIRO_INT
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroInt.equals=" + DEFAULT_PESO_ATAQUE_TIRO_INT);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt equals to UPDATED_PESO_ATAQUE_TIRO_INT
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroInt.equals=" + UPDATED_PESO_ATAQUE_TIRO_INT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroIntIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt in DEFAULT_PESO_ATAQUE_TIRO_INT or UPDATED_PESO_ATAQUE_TIRO_INT
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroInt.in=" + DEFAULT_PESO_ATAQUE_TIRO_INT + "," + UPDATED_PESO_ATAQUE_TIRO_INT);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt equals to UPDATED_PESO_ATAQUE_TIRO_INT
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroInt.in=" + UPDATED_PESO_ATAQUE_TIRO_INT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroIntIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt is not null
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroInt.specified=true");

        // Get all the estiloJuegoList where pesoAtaqueTiroInt is null
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroInt.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroIntIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt is greater than or equal to DEFAULT_PESO_ATAQUE_TIRO_INT
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroInt.greaterThanOrEqual=" + DEFAULT_PESO_ATAQUE_TIRO_INT);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt is greater than or equal to (DEFAULT_PESO_ATAQUE_TIRO_INT + 1)
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroInt.greaterThanOrEqual=" + (DEFAULT_PESO_ATAQUE_TIRO_INT + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroIntIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt is less than or equal to DEFAULT_PESO_ATAQUE_TIRO_INT
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroInt.lessThanOrEqual=" + DEFAULT_PESO_ATAQUE_TIRO_INT);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt is less than or equal to SMALLER_PESO_ATAQUE_TIRO_INT
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroInt.lessThanOrEqual=" + SMALLER_PESO_ATAQUE_TIRO_INT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroIntIsLessThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt is less than DEFAULT_PESO_ATAQUE_TIRO_INT
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroInt.lessThan=" + DEFAULT_PESO_ATAQUE_TIRO_INT);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt is less than (DEFAULT_PESO_ATAQUE_TIRO_INT + 1)
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroInt.lessThan=" + (DEFAULT_PESO_ATAQUE_TIRO_INT + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueTiroIntIsGreaterThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt is greater than DEFAULT_PESO_ATAQUE_TIRO_INT
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueTiroInt.greaterThan=" + DEFAULT_PESO_ATAQUE_TIRO_INT);

        // Get all the estiloJuegoList where pesoAtaqueTiroInt is greater than SMALLER_PESO_ATAQUE_TIRO_INT
        defaultEstiloJuegoShouldBeFound("pesoAtaqueTiroInt.greaterThan=" + SMALLER_PESO_ATAQUE_TIRO_INT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaquePaseIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaquePase equals to DEFAULT_PESO_ATAQUE_PASE
        defaultEstiloJuegoShouldBeFound("pesoAtaquePase.equals=" + DEFAULT_PESO_ATAQUE_PASE);

        // Get all the estiloJuegoList where pesoAtaquePase equals to UPDATED_PESO_ATAQUE_PASE
        defaultEstiloJuegoShouldNotBeFound("pesoAtaquePase.equals=" + UPDATED_PESO_ATAQUE_PASE);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaquePaseIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaquePase in DEFAULT_PESO_ATAQUE_PASE or UPDATED_PESO_ATAQUE_PASE
        defaultEstiloJuegoShouldBeFound("pesoAtaquePase.in=" + DEFAULT_PESO_ATAQUE_PASE + "," + UPDATED_PESO_ATAQUE_PASE);

        // Get all the estiloJuegoList where pesoAtaquePase equals to UPDATED_PESO_ATAQUE_PASE
        defaultEstiloJuegoShouldNotBeFound("pesoAtaquePase.in=" + UPDATED_PESO_ATAQUE_PASE);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaquePaseIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaquePase is not null
        defaultEstiloJuegoShouldBeFound("pesoAtaquePase.specified=true");

        // Get all the estiloJuegoList where pesoAtaquePase is null
        defaultEstiloJuegoShouldNotBeFound("pesoAtaquePase.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaquePaseIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaquePase is greater than or equal to DEFAULT_PESO_ATAQUE_PASE
        defaultEstiloJuegoShouldBeFound("pesoAtaquePase.greaterThanOrEqual=" + DEFAULT_PESO_ATAQUE_PASE);

        // Get all the estiloJuegoList where pesoAtaquePase is greater than or equal to (DEFAULT_PESO_ATAQUE_PASE + 1)
        defaultEstiloJuegoShouldNotBeFound("pesoAtaquePase.greaterThanOrEqual=" + (DEFAULT_PESO_ATAQUE_PASE + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaquePaseIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaquePase is less than or equal to DEFAULT_PESO_ATAQUE_PASE
        defaultEstiloJuegoShouldBeFound("pesoAtaquePase.lessThanOrEqual=" + DEFAULT_PESO_ATAQUE_PASE);

        // Get all the estiloJuegoList where pesoAtaquePase is less than or equal to SMALLER_PESO_ATAQUE_PASE
        defaultEstiloJuegoShouldNotBeFound("pesoAtaquePase.lessThanOrEqual=" + SMALLER_PESO_ATAQUE_PASE);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaquePaseIsLessThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaquePase is less than DEFAULT_PESO_ATAQUE_PASE
        defaultEstiloJuegoShouldNotBeFound("pesoAtaquePase.lessThan=" + DEFAULT_PESO_ATAQUE_PASE);

        // Get all the estiloJuegoList where pesoAtaquePase is less than (DEFAULT_PESO_ATAQUE_PASE + 1)
        defaultEstiloJuegoShouldBeFound("pesoAtaquePase.lessThan=" + (DEFAULT_PESO_ATAQUE_PASE + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaquePaseIsGreaterThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaquePase is greater than DEFAULT_PESO_ATAQUE_PASE
        defaultEstiloJuegoShouldNotBeFound("pesoAtaquePase.greaterThan=" + DEFAULT_PESO_ATAQUE_PASE);

        // Get all the estiloJuegoList where pesoAtaquePase is greater than SMALLER_PESO_ATAQUE_PASE
        defaultEstiloJuegoShouldBeFound("pesoAtaquePase.greaterThan=" + SMALLER_PESO_ATAQUE_PASE);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueReboteIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueRebote equals to DEFAULT_PESO_ATAQUE_REBOTE
        defaultEstiloJuegoShouldBeFound("pesoAtaqueRebote.equals=" + DEFAULT_PESO_ATAQUE_REBOTE);

        // Get all the estiloJuegoList where pesoAtaqueRebote equals to UPDATED_PESO_ATAQUE_REBOTE
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueRebote.equals=" + UPDATED_PESO_ATAQUE_REBOTE);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueReboteIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueRebote in DEFAULT_PESO_ATAQUE_REBOTE or UPDATED_PESO_ATAQUE_REBOTE
        defaultEstiloJuegoShouldBeFound("pesoAtaqueRebote.in=" + DEFAULT_PESO_ATAQUE_REBOTE + "," + UPDATED_PESO_ATAQUE_REBOTE);

        // Get all the estiloJuegoList where pesoAtaqueRebote equals to UPDATED_PESO_ATAQUE_REBOTE
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueRebote.in=" + UPDATED_PESO_ATAQUE_REBOTE);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueReboteIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueRebote is not null
        defaultEstiloJuegoShouldBeFound("pesoAtaqueRebote.specified=true");

        // Get all the estiloJuegoList where pesoAtaqueRebote is null
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueRebote.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueReboteIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueRebote is greater than or equal to DEFAULT_PESO_ATAQUE_REBOTE
        defaultEstiloJuegoShouldBeFound("pesoAtaqueRebote.greaterThanOrEqual=" + DEFAULT_PESO_ATAQUE_REBOTE);

        // Get all the estiloJuegoList where pesoAtaqueRebote is greater than or equal to (DEFAULT_PESO_ATAQUE_REBOTE + 1)
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueRebote.greaterThanOrEqual=" + (DEFAULT_PESO_ATAQUE_REBOTE + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueReboteIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueRebote is less than or equal to DEFAULT_PESO_ATAQUE_REBOTE
        defaultEstiloJuegoShouldBeFound("pesoAtaqueRebote.lessThanOrEqual=" + DEFAULT_PESO_ATAQUE_REBOTE);

        // Get all the estiloJuegoList where pesoAtaqueRebote is less than or equal to SMALLER_PESO_ATAQUE_REBOTE
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueRebote.lessThanOrEqual=" + SMALLER_PESO_ATAQUE_REBOTE);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueReboteIsLessThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueRebote is less than DEFAULT_PESO_ATAQUE_REBOTE
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueRebote.lessThan=" + DEFAULT_PESO_ATAQUE_REBOTE);

        // Get all the estiloJuegoList where pesoAtaqueRebote is less than (DEFAULT_PESO_ATAQUE_REBOTE + 1)
        defaultEstiloJuegoShouldBeFound("pesoAtaqueRebote.lessThan=" + (DEFAULT_PESO_ATAQUE_REBOTE + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoAtaqueReboteIsGreaterThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoAtaqueRebote is greater than DEFAULT_PESO_ATAQUE_REBOTE
        defaultEstiloJuegoShouldNotBeFound("pesoAtaqueRebote.greaterThan=" + DEFAULT_PESO_ATAQUE_REBOTE);

        // Get all the estiloJuegoList where pesoAtaqueRebote is greater than SMALLER_PESO_ATAQUE_REBOTE
        defaultEstiloJuegoShouldBeFound("pesoAtaqueRebote.greaterThan=" + SMALLER_PESO_ATAQUE_REBOTE);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroExtIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroExt equals to DEFAULT_PESO_PUNTOS_TIRO_EXT
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroExt.equals=" + DEFAULT_PESO_PUNTOS_TIRO_EXT);

        // Get all the estiloJuegoList where pesoPuntosTiroExt equals to UPDATED_PESO_PUNTOS_TIRO_EXT
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroExt.equals=" + UPDATED_PESO_PUNTOS_TIRO_EXT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroExtIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroExt in DEFAULT_PESO_PUNTOS_TIRO_EXT or UPDATED_PESO_PUNTOS_TIRO_EXT
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroExt.in=" + DEFAULT_PESO_PUNTOS_TIRO_EXT + "," + UPDATED_PESO_PUNTOS_TIRO_EXT);

        // Get all the estiloJuegoList where pesoPuntosTiroExt equals to UPDATED_PESO_PUNTOS_TIRO_EXT
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroExt.in=" + UPDATED_PESO_PUNTOS_TIRO_EXT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroExtIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroExt is not null
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroExt.specified=true");

        // Get all the estiloJuegoList where pesoPuntosTiroExt is null
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroExt.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroExtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroExt is greater than or equal to DEFAULT_PESO_PUNTOS_TIRO_EXT
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroExt.greaterThanOrEqual=" + DEFAULT_PESO_PUNTOS_TIRO_EXT);

        // Get all the estiloJuegoList where pesoPuntosTiroExt is greater than or equal to (DEFAULT_PESO_PUNTOS_TIRO_EXT + 1)
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroExt.greaterThanOrEqual=" + (DEFAULT_PESO_PUNTOS_TIRO_EXT + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroExtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroExt is less than or equal to DEFAULT_PESO_PUNTOS_TIRO_EXT
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroExt.lessThanOrEqual=" + DEFAULT_PESO_PUNTOS_TIRO_EXT);

        // Get all the estiloJuegoList where pesoPuntosTiroExt is less than or equal to SMALLER_PESO_PUNTOS_TIRO_EXT
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroExt.lessThanOrEqual=" + SMALLER_PESO_PUNTOS_TIRO_EXT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroExtIsLessThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroExt is less than DEFAULT_PESO_PUNTOS_TIRO_EXT
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroExt.lessThan=" + DEFAULT_PESO_PUNTOS_TIRO_EXT);

        // Get all the estiloJuegoList where pesoPuntosTiroExt is less than (DEFAULT_PESO_PUNTOS_TIRO_EXT + 1)
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroExt.lessThan=" + (DEFAULT_PESO_PUNTOS_TIRO_EXT + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroExtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroExt is greater than DEFAULT_PESO_PUNTOS_TIRO_EXT
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroExt.greaterThan=" + DEFAULT_PESO_PUNTOS_TIRO_EXT);

        // Get all the estiloJuegoList where pesoPuntosTiroExt is greater than SMALLER_PESO_PUNTOS_TIRO_EXT
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroExt.greaterThan=" + SMALLER_PESO_PUNTOS_TIRO_EXT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroIntIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroInt equals to DEFAULT_PESO_PUNTOS_TIRO_INT
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroInt.equals=" + DEFAULT_PESO_PUNTOS_TIRO_INT);

        // Get all the estiloJuegoList where pesoPuntosTiroInt equals to UPDATED_PESO_PUNTOS_TIRO_INT
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroInt.equals=" + UPDATED_PESO_PUNTOS_TIRO_INT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroIntIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroInt in DEFAULT_PESO_PUNTOS_TIRO_INT or UPDATED_PESO_PUNTOS_TIRO_INT
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroInt.in=" + DEFAULT_PESO_PUNTOS_TIRO_INT + "," + UPDATED_PESO_PUNTOS_TIRO_INT);

        // Get all the estiloJuegoList where pesoPuntosTiroInt equals to UPDATED_PESO_PUNTOS_TIRO_INT
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroInt.in=" + UPDATED_PESO_PUNTOS_TIRO_INT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroIntIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroInt is not null
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroInt.specified=true");

        // Get all the estiloJuegoList where pesoPuntosTiroInt is null
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroInt.specified=false");
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroIntIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroInt is greater than or equal to DEFAULT_PESO_PUNTOS_TIRO_INT
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroInt.greaterThanOrEqual=" + DEFAULT_PESO_PUNTOS_TIRO_INT);

        // Get all the estiloJuegoList where pesoPuntosTiroInt is greater than or equal to (DEFAULT_PESO_PUNTOS_TIRO_INT + 1)
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroInt.greaterThanOrEqual=" + (DEFAULT_PESO_PUNTOS_TIRO_INT + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroIntIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroInt is less than or equal to DEFAULT_PESO_PUNTOS_TIRO_INT
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroInt.lessThanOrEqual=" + DEFAULT_PESO_PUNTOS_TIRO_INT);

        // Get all the estiloJuegoList where pesoPuntosTiroInt is less than or equal to SMALLER_PESO_PUNTOS_TIRO_INT
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroInt.lessThanOrEqual=" + SMALLER_PESO_PUNTOS_TIRO_INT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroIntIsLessThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroInt is less than DEFAULT_PESO_PUNTOS_TIRO_INT
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroInt.lessThan=" + DEFAULT_PESO_PUNTOS_TIRO_INT);

        // Get all the estiloJuegoList where pesoPuntosTiroInt is less than (DEFAULT_PESO_PUNTOS_TIRO_INT + 1)
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroInt.lessThan=" + (DEFAULT_PESO_PUNTOS_TIRO_INT + 1));
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByPesoPuntosTiroIntIsGreaterThanSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where pesoPuntosTiroInt is greater than DEFAULT_PESO_PUNTOS_TIRO_INT
        defaultEstiloJuegoShouldNotBeFound("pesoPuntosTiroInt.greaterThan=" + DEFAULT_PESO_PUNTOS_TIRO_INT);

        // Get all the estiloJuegoList where pesoPuntosTiroInt is greater than SMALLER_PESO_PUNTOS_TIRO_INT
        defaultEstiloJuegoShouldBeFound("pesoPuntosTiroInt.greaterThan=" + SMALLER_PESO_PUNTOS_TIRO_INT);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByActivoIsEqualToSomething() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where activo equals to DEFAULT_ACTIVO
        defaultEstiloJuegoShouldBeFound("activo.equals=" + DEFAULT_ACTIVO);

        // Get all the estiloJuegoList where activo equals to UPDATED_ACTIVO
        defaultEstiloJuegoShouldNotBeFound("activo.equals=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByActivoIsInShouldWork() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where activo in DEFAULT_ACTIVO or UPDATED_ACTIVO
        defaultEstiloJuegoShouldBeFound("activo.in=" + DEFAULT_ACTIVO + "," + UPDATED_ACTIVO);

        // Get all the estiloJuegoList where activo equals to UPDATED_ACTIVO
        defaultEstiloJuegoShouldNotBeFound("activo.in=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllEstiloJuegosByActivoIsNullOrNotNull() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        // Get all the estiloJuegoList where activo is not null
        defaultEstiloJuegoShouldBeFound("activo.specified=true");

        // Get all the estiloJuegoList where activo is null
        defaultEstiloJuegoShouldNotBeFound("activo.specified=false");
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultEstiloJuegoShouldBeFound(String filter) throws Exception {
        restEstiloJuegoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(estiloJuego.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigo").value(hasItem(DEFAULT_CODIGO)))
            .andExpect(jsonPath("$.[*].nombreEs").value(hasItem(DEFAULT_NOMBRE_ES)))
            .andExpect(jsonPath("$.[*].nombreEn").value(hasItem(DEFAULT_NOMBRE_EN)))
            .andExpect(jsonPath("$.[*].descripcionEs").value(hasItem(DEFAULT_DESCRIPCION_ES)))
            .andExpect(jsonPath("$.[*].descripcionEn").value(hasItem(DEFAULT_DESCRIPCION_EN)))
            .andExpect(jsonPath("$.[*].ritmo").value(hasItem(DEFAULT_RITMO.doubleValue())))
            .andExpect(jsonPath("$.[*].multiplicadorDefensa").value(hasItem(DEFAULT_MULTIPLICADOR_DEFENSA.doubleValue())))
            .andExpect(jsonPath("$.[*].pesoAtaqueTiroExt").value(hasItem(DEFAULT_PESO_ATAQUE_TIRO_EXT)))
            .andExpect(jsonPath("$.[*].pesoAtaqueTiroInt").value(hasItem(DEFAULT_PESO_ATAQUE_TIRO_INT)))
            .andExpect(jsonPath("$.[*].pesoAtaquePase").value(hasItem(DEFAULT_PESO_ATAQUE_PASE)))
            .andExpect(jsonPath("$.[*].pesoAtaqueRebote").value(hasItem(DEFAULT_PESO_ATAQUE_REBOTE)))
            .andExpect(jsonPath("$.[*].pesoPuntosTiroExt").value(hasItem(DEFAULT_PESO_PUNTOS_TIRO_EXT)))
            .andExpect(jsonPath("$.[*].pesoPuntosTiroInt").value(hasItem(DEFAULT_PESO_PUNTOS_TIRO_INT)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO.booleanValue())));

        // Check, that the count call also returns 1
        restEstiloJuegoMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultEstiloJuegoShouldNotBeFound(String filter) throws Exception {
        restEstiloJuegoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restEstiloJuegoMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingEstiloJuego() throws Exception {
        // Get the estiloJuego
        restEstiloJuegoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEstiloJuego() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        int databaseSizeBeforeUpdate = estiloJuegoRepository.findAll().size();

        // Update the estiloJuego
        EstiloJuego updatedEstiloJuego = estiloJuegoRepository.findById(estiloJuego.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedEstiloJuego are not directly saved in db
        em.detach(updatedEstiloJuego);
        updatedEstiloJuego
            .codigo(UPDATED_CODIGO)
            .nombreEs(UPDATED_NOMBRE_ES)
            .nombreEn(UPDATED_NOMBRE_EN)
            .descripcionEs(UPDATED_DESCRIPCION_ES)
            .descripcionEn(UPDATED_DESCRIPCION_EN)
            .ritmo(UPDATED_RITMO)
            .multiplicadorDefensa(UPDATED_MULTIPLICADOR_DEFENSA)
            .pesoAtaqueTiroExt(UPDATED_PESO_ATAQUE_TIRO_EXT)
            .pesoAtaqueTiroInt(UPDATED_PESO_ATAQUE_TIRO_INT)
            .pesoAtaquePase(UPDATED_PESO_ATAQUE_PASE)
            .pesoAtaqueRebote(UPDATED_PESO_ATAQUE_REBOTE)
            .pesoPuntosTiroExt(UPDATED_PESO_PUNTOS_TIRO_EXT)
            .pesoPuntosTiroInt(UPDATED_PESO_PUNTOS_TIRO_INT)
            .activo(UPDATED_ACTIVO);
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(updatedEstiloJuego);

        restEstiloJuegoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, estiloJuegoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isOk());

        // Validate the EstiloJuego in the database
        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeUpdate);
        EstiloJuego testEstiloJuego = estiloJuegoList.get(estiloJuegoList.size() - 1);
        assertThat(testEstiloJuego.getCodigo()).isEqualTo(UPDATED_CODIGO);
        assertThat(testEstiloJuego.getNombreEs()).isEqualTo(UPDATED_NOMBRE_ES);
        assertThat(testEstiloJuego.getNombreEn()).isEqualTo(UPDATED_NOMBRE_EN);
        assertThat(testEstiloJuego.getDescripcionEs()).isEqualTo(UPDATED_DESCRIPCION_ES);
        assertThat(testEstiloJuego.getDescripcionEn()).isEqualTo(UPDATED_DESCRIPCION_EN);
        assertThat(testEstiloJuego.getRitmo()).isEqualTo(UPDATED_RITMO);
        assertThat(testEstiloJuego.getMultiplicadorDefensa()).isEqualTo(UPDATED_MULTIPLICADOR_DEFENSA);
        assertThat(testEstiloJuego.getPesoAtaqueTiroExt()).isEqualTo(UPDATED_PESO_ATAQUE_TIRO_EXT);
        assertThat(testEstiloJuego.getPesoAtaqueTiroInt()).isEqualTo(UPDATED_PESO_ATAQUE_TIRO_INT);
        assertThat(testEstiloJuego.getPesoAtaquePase()).isEqualTo(UPDATED_PESO_ATAQUE_PASE);
        assertThat(testEstiloJuego.getPesoAtaqueRebote()).isEqualTo(UPDATED_PESO_ATAQUE_REBOTE);
        assertThat(testEstiloJuego.getPesoPuntosTiroExt()).isEqualTo(UPDATED_PESO_PUNTOS_TIRO_EXT);
        assertThat(testEstiloJuego.getPesoPuntosTiroInt()).isEqualTo(UPDATED_PESO_PUNTOS_TIRO_INT);
        assertThat(testEstiloJuego.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void putNonExistingEstiloJuego() throws Exception {
        int databaseSizeBeforeUpdate = estiloJuegoRepository.findAll().size();
        estiloJuego.setId(longCount.incrementAndGet());

        // Create the EstiloJuego
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEstiloJuegoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, estiloJuegoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EstiloJuego in the database
        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEstiloJuego() throws Exception {
        int databaseSizeBeforeUpdate = estiloJuegoRepository.findAll().size();
        estiloJuego.setId(longCount.incrementAndGet());

        // Create the EstiloJuego
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEstiloJuegoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EstiloJuego in the database
        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEstiloJuego() throws Exception {
        int databaseSizeBeforeUpdate = estiloJuegoRepository.findAll().size();
        estiloJuego.setId(longCount.incrementAndGet());

        // Create the EstiloJuego
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEstiloJuegoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EstiloJuego in the database
        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEstiloJuegoWithPatch() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        int databaseSizeBeforeUpdate = estiloJuegoRepository.findAll().size();

        // Update the estiloJuego using partial update
        EstiloJuego partialUpdatedEstiloJuego = new EstiloJuego();
        partialUpdatedEstiloJuego.setId(estiloJuego.getId());

        partialUpdatedEstiloJuego
            .codigo(UPDATED_CODIGO)
            .nombreEs(UPDATED_NOMBRE_ES)
            .descripcionEs(UPDATED_DESCRIPCION_ES)
            .descripcionEn(UPDATED_DESCRIPCION_EN)
            .pesoAtaqueTiroExt(UPDATED_PESO_ATAQUE_TIRO_EXT)
            .pesoAtaquePase(UPDATED_PESO_ATAQUE_PASE)
            .activo(UPDATED_ACTIVO);

        restEstiloJuegoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEstiloJuego.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedEstiloJuego))
            )
            .andExpect(status().isOk());

        // Validate the EstiloJuego in the database
        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeUpdate);
        EstiloJuego testEstiloJuego = estiloJuegoList.get(estiloJuegoList.size() - 1);
        assertThat(testEstiloJuego.getCodigo()).isEqualTo(UPDATED_CODIGO);
        assertThat(testEstiloJuego.getNombreEs()).isEqualTo(UPDATED_NOMBRE_ES);
        assertThat(testEstiloJuego.getNombreEn()).isEqualTo(DEFAULT_NOMBRE_EN);
        assertThat(testEstiloJuego.getDescripcionEs()).isEqualTo(UPDATED_DESCRIPCION_ES);
        assertThat(testEstiloJuego.getDescripcionEn()).isEqualTo(UPDATED_DESCRIPCION_EN);
        assertThat(testEstiloJuego.getRitmo()).isEqualTo(DEFAULT_RITMO);
        assertThat(testEstiloJuego.getMultiplicadorDefensa()).isEqualTo(DEFAULT_MULTIPLICADOR_DEFENSA);
        assertThat(testEstiloJuego.getPesoAtaqueTiroExt()).isEqualTo(UPDATED_PESO_ATAQUE_TIRO_EXT);
        assertThat(testEstiloJuego.getPesoAtaqueTiroInt()).isEqualTo(DEFAULT_PESO_ATAQUE_TIRO_INT);
        assertThat(testEstiloJuego.getPesoAtaquePase()).isEqualTo(UPDATED_PESO_ATAQUE_PASE);
        assertThat(testEstiloJuego.getPesoAtaqueRebote()).isEqualTo(DEFAULT_PESO_ATAQUE_REBOTE);
        assertThat(testEstiloJuego.getPesoPuntosTiroExt()).isEqualTo(DEFAULT_PESO_PUNTOS_TIRO_EXT);
        assertThat(testEstiloJuego.getPesoPuntosTiroInt()).isEqualTo(DEFAULT_PESO_PUNTOS_TIRO_INT);
        assertThat(testEstiloJuego.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void fullUpdateEstiloJuegoWithPatch() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        int databaseSizeBeforeUpdate = estiloJuegoRepository.findAll().size();

        // Update the estiloJuego using partial update
        EstiloJuego partialUpdatedEstiloJuego = new EstiloJuego();
        partialUpdatedEstiloJuego.setId(estiloJuego.getId());

        partialUpdatedEstiloJuego
            .codigo(UPDATED_CODIGO)
            .nombreEs(UPDATED_NOMBRE_ES)
            .nombreEn(UPDATED_NOMBRE_EN)
            .descripcionEs(UPDATED_DESCRIPCION_ES)
            .descripcionEn(UPDATED_DESCRIPCION_EN)
            .ritmo(UPDATED_RITMO)
            .multiplicadorDefensa(UPDATED_MULTIPLICADOR_DEFENSA)
            .pesoAtaqueTiroExt(UPDATED_PESO_ATAQUE_TIRO_EXT)
            .pesoAtaqueTiroInt(UPDATED_PESO_ATAQUE_TIRO_INT)
            .pesoAtaquePase(UPDATED_PESO_ATAQUE_PASE)
            .pesoAtaqueRebote(UPDATED_PESO_ATAQUE_REBOTE)
            .pesoPuntosTiroExt(UPDATED_PESO_PUNTOS_TIRO_EXT)
            .pesoPuntosTiroInt(UPDATED_PESO_PUNTOS_TIRO_INT)
            .activo(UPDATED_ACTIVO);

        restEstiloJuegoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEstiloJuego.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedEstiloJuego))
            )
            .andExpect(status().isOk());

        // Validate the EstiloJuego in the database
        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeUpdate);
        EstiloJuego testEstiloJuego = estiloJuegoList.get(estiloJuegoList.size() - 1);
        assertThat(testEstiloJuego.getCodigo()).isEqualTo(UPDATED_CODIGO);
        assertThat(testEstiloJuego.getNombreEs()).isEqualTo(UPDATED_NOMBRE_ES);
        assertThat(testEstiloJuego.getNombreEn()).isEqualTo(UPDATED_NOMBRE_EN);
        assertThat(testEstiloJuego.getDescripcionEs()).isEqualTo(UPDATED_DESCRIPCION_ES);
        assertThat(testEstiloJuego.getDescripcionEn()).isEqualTo(UPDATED_DESCRIPCION_EN);
        assertThat(testEstiloJuego.getRitmo()).isEqualTo(UPDATED_RITMO);
        assertThat(testEstiloJuego.getMultiplicadorDefensa()).isEqualTo(UPDATED_MULTIPLICADOR_DEFENSA);
        assertThat(testEstiloJuego.getPesoAtaqueTiroExt()).isEqualTo(UPDATED_PESO_ATAQUE_TIRO_EXT);
        assertThat(testEstiloJuego.getPesoAtaqueTiroInt()).isEqualTo(UPDATED_PESO_ATAQUE_TIRO_INT);
        assertThat(testEstiloJuego.getPesoAtaquePase()).isEqualTo(UPDATED_PESO_ATAQUE_PASE);
        assertThat(testEstiloJuego.getPesoAtaqueRebote()).isEqualTo(UPDATED_PESO_ATAQUE_REBOTE);
        assertThat(testEstiloJuego.getPesoPuntosTiroExt()).isEqualTo(UPDATED_PESO_PUNTOS_TIRO_EXT);
        assertThat(testEstiloJuego.getPesoPuntosTiroInt()).isEqualTo(UPDATED_PESO_PUNTOS_TIRO_INT);
        assertThat(testEstiloJuego.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void patchNonExistingEstiloJuego() throws Exception {
        int databaseSizeBeforeUpdate = estiloJuegoRepository.findAll().size();
        estiloJuego.setId(longCount.incrementAndGet());

        // Create the EstiloJuego
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEstiloJuegoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, estiloJuegoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EstiloJuego in the database
        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEstiloJuego() throws Exception {
        int databaseSizeBeforeUpdate = estiloJuegoRepository.findAll().size();
        estiloJuego.setId(longCount.incrementAndGet());

        // Create the EstiloJuego
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEstiloJuegoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EstiloJuego in the database
        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEstiloJuego() throws Exception {
        int databaseSizeBeforeUpdate = estiloJuegoRepository.findAll().size();
        estiloJuego.setId(longCount.incrementAndGet());

        // Create the EstiloJuego
        EstiloJuegoDTO estiloJuegoDTO = estiloJuegoMapper.toDto(estiloJuego);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEstiloJuegoMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(estiloJuegoDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EstiloJuego in the database
        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEstiloJuego() throws Exception {
        // Initialize the database
        estiloJuegoRepository.saveAndFlush(estiloJuego);

        int databaseSizeBeforeDelete = estiloJuegoRepository.findAll().size();

        // Delete the estiloJuego
        restEstiloJuegoMockMvc
            .perform(delete(ENTITY_API_URL_ID, estiloJuego.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<EstiloJuego> estiloJuegoList = estiloJuegoRepository.findAll();
        assertThat(estiloJuegoList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
