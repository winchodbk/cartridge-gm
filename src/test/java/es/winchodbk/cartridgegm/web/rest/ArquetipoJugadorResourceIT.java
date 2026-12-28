package es.winchodbk.cartridgegm.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import es.winchodbk.cartridgegm.IntegrationTest;
import es.winchodbk.cartridgegm.domain.ArquetipoJugador;
import es.winchodbk.cartridgegm.domain.enumeration.Posicion;
import es.winchodbk.cartridgegm.repository.ArquetipoJugadorRepository;
import es.winchodbk.cartridgegm.service.dto.ArquetipoJugadorDTO;
import es.winchodbk.cartridgegm.service.mapper.ArquetipoJugadorMapper;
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
 * Integration tests for the {@link ArquetipoJugadorResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ArquetipoJugadorResourceIT {

    private static final String DEFAULT_CODIGO = "AAAAAAAAAA";
    private static final String UPDATED_CODIGO = "BBBBBBBBBB";

    private static final Posicion DEFAULT_POSICION = Posicion.PG;
    private static final Posicion UPDATED_POSICION = Posicion.SG;

    private static final String DEFAULT_NOMBRE_ES = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_ES = "BBBBBBBBBB";

    private static final String DEFAULT_NOMBRE_EN = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_EN = "BBBBBBBBBB";

    private static final Integer DEFAULT_PESO_APARICION = 1;
    private static final Integer UPDATED_PESO_APARICION = 2;
    private static final Integer SMALLER_PESO_APARICION = 1 - 1;

    private static final Integer DEFAULT_ALTURA_MIN_CM = 170;
    private static final Integer UPDATED_ALTURA_MIN_CM = 171;
    private static final Integer SMALLER_ALTURA_MIN_CM = 170 - 1;

    private static final Integer DEFAULT_ALTURA_MAX_CM = 170;
    private static final Integer UPDATED_ALTURA_MAX_CM = 171;
    private static final Integer SMALLER_ALTURA_MAX_CM = 170 - 1;

    private static final Integer DEFAULT_PESO_MIN_KG = 65;
    private static final Integer UPDATED_PESO_MIN_KG = 66;
    private static final Integer SMALLER_PESO_MIN_KG = 65 - 1;

    private static final Integer DEFAULT_PESO_MAX_KG = 65;
    private static final Integer UPDATED_PESO_MAX_KG = 66;
    private static final Integer SMALLER_PESO_MAX_KG = 65 - 1;

    private static final Integer DEFAULT_PESO_TIRO_EXT = 1;
    private static final Integer UPDATED_PESO_TIRO_EXT = 2;
    private static final Integer SMALLER_PESO_TIRO_EXT = 1 - 1;

    private static final Integer DEFAULT_PESO_TIRO_INT = 1;
    private static final Integer UPDATED_PESO_TIRO_INT = 2;
    private static final Integer SMALLER_PESO_TIRO_INT = 1 - 1;

    private static final Integer DEFAULT_PESO_PASE = 1;
    private static final Integer UPDATED_PESO_PASE = 2;
    private static final Integer SMALLER_PESO_PASE = 1 - 1;

    private static final Integer DEFAULT_PESO_DEFENSA = 1;
    private static final Integer UPDATED_PESO_DEFENSA = 2;
    private static final Integer SMALLER_PESO_DEFENSA = 1 - 1;

    private static final Integer DEFAULT_PESO_REBOTE = 1;
    private static final Integer UPDATED_PESO_REBOTE = 2;
    private static final Integer SMALLER_PESO_REBOTE = 1 - 1;

    private static final Integer DEFAULT_PESO_FISICO = 1;
    private static final Integer UPDATED_PESO_FISICO = 2;
    private static final Integer SMALLER_PESO_FISICO = 1 - 1;

    private static final Boolean DEFAULT_ACTIVO = false;
    private static final Boolean UPDATED_ACTIVO = true;

    private static final String ENTITY_API_URL = "/api/arquetipo-jugadors";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ArquetipoJugadorRepository arquetipoJugadorRepository;

    @Autowired
    private ArquetipoJugadorMapper arquetipoJugadorMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restArquetipoJugadorMockMvc;

    private ArquetipoJugador arquetipoJugador;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ArquetipoJugador createEntity(EntityManager em) {
        ArquetipoJugador arquetipoJugador = new ArquetipoJugador()
            .codigo(DEFAULT_CODIGO)
            .posicion(DEFAULT_POSICION)
            .nombreEs(DEFAULT_NOMBRE_ES)
            .nombreEn(DEFAULT_NOMBRE_EN)
            .pesoAparicion(DEFAULT_PESO_APARICION)
            .alturaMinCm(DEFAULT_ALTURA_MIN_CM)
            .alturaMaxCm(DEFAULT_ALTURA_MAX_CM)
            .pesoMinKg(DEFAULT_PESO_MIN_KG)
            .pesoMaxKg(DEFAULT_PESO_MAX_KG)
            .pesoTiroExt(DEFAULT_PESO_TIRO_EXT)
            .pesoTiroInt(DEFAULT_PESO_TIRO_INT)
            .pesoPase(DEFAULT_PESO_PASE)
            .pesoDefensa(DEFAULT_PESO_DEFENSA)
            .pesoRebote(DEFAULT_PESO_REBOTE)
            .pesoFisico(DEFAULT_PESO_FISICO)
            .activo(DEFAULT_ACTIVO);
        return arquetipoJugador;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ArquetipoJugador createUpdatedEntity(EntityManager em) {
        ArquetipoJugador arquetipoJugador = new ArquetipoJugador()
            .codigo(UPDATED_CODIGO)
            .posicion(UPDATED_POSICION)
            .nombreEs(UPDATED_NOMBRE_ES)
            .nombreEn(UPDATED_NOMBRE_EN)
            .pesoAparicion(UPDATED_PESO_APARICION)
            .alturaMinCm(UPDATED_ALTURA_MIN_CM)
            .alturaMaxCm(UPDATED_ALTURA_MAX_CM)
            .pesoMinKg(UPDATED_PESO_MIN_KG)
            .pesoMaxKg(UPDATED_PESO_MAX_KG)
            .pesoTiroExt(UPDATED_PESO_TIRO_EXT)
            .pesoTiroInt(UPDATED_PESO_TIRO_INT)
            .pesoPase(UPDATED_PESO_PASE)
            .pesoDefensa(UPDATED_PESO_DEFENSA)
            .pesoRebote(UPDATED_PESO_REBOTE)
            .pesoFisico(UPDATED_PESO_FISICO)
            .activo(UPDATED_ACTIVO);
        return arquetipoJugador;
    }

    @BeforeEach
    public void initTest() {
        arquetipoJugador = createEntity(em);
    }

    @Test
    @Transactional
    void createArquetipoJugador() throws Exception {
        int databaseSizeBeforeCreate = arquetipoJugadorRepository.findAll().size();
        // Create the ArquetipoJugador
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);
        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isCreated());

        // Validate the ArquetipoJugador in the database
        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeCreate + 1);
        ArquetipoJugador testArquetipoJugador = arquetipoJugadorList.get(arquetipoJugadorList.size() - 1);
        assertThat(testArquetipoJugador.getCodigo()).isEqualTo(DEFAULT_CODIGO);
        assertThat(testArquetipoJugador.getPosicion()).isEqualTo(DEFAULT_POSICION);
        assertThat(testArquetipoJugador.getNombreEs()).isEqualTo(DEFAULT_NOMBRE_ES);
        assertThat(testArquetipoJugador.getNombreEn()).isEqualTo(DEFAULT_NOMBRE_EN);
        assertThat(testArquetipoJugador.getPesoAparicion()).isEqualTo(DEFAULT_PESO_APARICION);
        assertThat(testArquetipoJugador.getAlturaMinCm()).isEqualTo(DEFAULT_ALTURA_MIN_CM);
        assertThat(testArquetipoJugador.getAlturaMaxCm()).isEqualTo(DEFAULT_ALTURA_MAX_CM);
        assertThat(testArquetipoJugador.getPesoMinKg()).isEqualTo(DEFAULT_PESO_MIN_KG);
        assertThat(testArquetipoJugador.getPesoMaxKg()).isEqualTo(DEFAULT_PESO_MAX_KG);
        assertThat(testArquetipoJugador.getPesoTiroExt()).isEqualTo(DEFAULT_PESO_TIRO_EXT);
        assertThat(testArquetipoJugador.getPesoTiroInt()).isEqualTo(DEFAULT_PESO_TIRO_INT);
        assertThat(testArquetipoJugador.getPesoPase()).isEqualTo(DEFAULT_PESO_PASE);
        assertThat(testArquetipoJugador.getPesoDefensa()).isEqualTo(DEFAULT_PESO_DEFENSA);
        assertThat(testArquetipoJugador.getPesoRebote()).isEqualTo(DEFAULT_PESO_REBOTE);
        assertThat(testArquetipoJugador.getPesoFisico()).isEqualTo(DEFAULT_PESO_FISICO);
        assertThat(testArquetipoJugador.getActivo()).isEqualTo(DEFAULT_ACTIVO);
    }

    @Test
    @Transactional
    void createArquetipoJugadorWithExistingId() throws Exception {
        // Create the ArquetipoJugador with an existing ID
        arquetipoJugador.setId(1L);
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        int databaseSizeBeforeCreate = arquetipoJugadorRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ArquetipoJugador in the database
        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodigoIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setCodigo(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPosicionIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setPosicion(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNombreEsIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setNombreEs(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNombreEnIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setNombreEn(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoAparicionIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setPesoAparicion(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAlturaMinCmIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setAlturaMinCm(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAlturaMaxCmIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setAlturaMaxCm(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoMinKgIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setPesoMinKg(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoMaxKgIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setPesoMaxKg(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoTiroExtIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setPesoTiroExt(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoTiroIntIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setPesoTiroInt(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoPaseIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setPesoPase(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoDefensaIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setPesoDefensa(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoReboteIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setPesoRebote(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPesoFisicoIsRequired() throws Exception {
        int databaseSizeBeforeTest = arquetipoJugadorRepository.findAll().size();
        // set the field null
        arquetipoJugador.setPesoFisico(null);

        // Create the ArquetipoJugador, which fails.
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadors() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList
        restArquetipoJugadorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(arquetipoJugador.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigo").value(hasItem(DEFAULT_CODIGO)))
            .andExpect(jsonPath("$.[*].posicion").value(hasItem(DEFAULT_POSICION.toString())))
            .andExpect(jsonPath("$.[*].nombreEs").value(hasItem(DEFAULT_NOMBRE_ES)))
            .andExpect(jsonPath("$.[*].nombreEn").value(hasItem(DEFAULT_NOMBRE_EN)))
            .andExpect(jsonPath("$.[*].pesoAparicion").value(hasItem(DEFAULT_PESO_APARICION)))
            .andExpect(jsonPath("$.[*].alturaMinCm").value(hasItem(DEFAULT_ALTURA_MIN_CM)))
            .andExpect(jsonPath("$.[*].alturaMaxCm").value(hasItem(DEFAULT_ALTURA_MAX_CM)))
            .andExpect(jsonPath("$.[*].pesoMinKg").value(hasItem(DEFAULT_PESO_MIN_KG)))
            .andExpect(jsonPath("$.[*].pesoMaxKg").value(hasItem(DEFAULT_PESO_MAX_KG)))
            .andExpect(jsonPath("$.[*].pesoTiroExt").value(hasItem(DEFAULT_PESO_TIRO_EXT)))
            .andExpect(jsonPath("$.[*].pesoTiroInt").value(hasItem(DEFAULT_PESO_TIRO_INT)))
            .andExpect(jsonPath("$.[*].pesoPase").value(hasItem(DEFAULT_PESO_PASE)))
            .andExpect(jsonPath("$.[*].pesoDefensa").value(hasItem(DEFAULT_PESO_DEFENSA)))
            .andExpect(jsonPath("$.[*].pesoRebote").value(hasItem(DEFAULT_PESO_REBOTE)))
            .andExpect(jsonPath("$.[*].pesoFisico").value(hasItem(DEFAULT_PESO_FISICO)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO.booleanValue())));
    }

    @Test
    @Transactional
    void getArquetipoJugador() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get the arquetipoJugador
        restArquetipoJugadorMockMvc
            .perform(get(ENTITY_API_URL_ID, arquetipoJugador.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(arquetipoJugador.getId().intValue()))
            .andExpect(jsonPath("$.codigo").value(DEFAULT_CODIGO))
            .andExpect(jsonPath("$.posicion").value(DEFAULT_POSICION.toString()))
            .andExpect(jsonPath("$.nombreEs").value(DEFAULT_NOMBRE_ES))
            .andExpect(jsonPath("$.nombreEn").value(DEFAULT_NOMBRE_EN))
            .andExpect(jsonPath("$.pesoAparicion").value(DEFAULT_PESO_APARICION))
            .andExpect(jsonPath("$.alturaMinCm").value(DEFAULT_ALTURA_MIN_CM))
            .andExpect(jsonPath("$.alturaMaxCm").value(DEFAULT_ALTURA_MAX_CM))
            .andExpect(jsonPath("$.pesoMinKg").value(DEFAULT_PESO_MIN_KG))
            .andExpect(jsonPath("$.pesoMaxKg").value(DEFAULT_PESO_MAX_KG))
            .andExpect(jsonPath("$.pesoTiroExt").value(DEFAULT_PESO_TIRO_EXT))
            .andExpect(jsonPath("$.pesoTiroInt").value(DEFAULT_PESO_TIRO_INT))
            .andExpect(jsonPath("$.pesoPase").value(DEFAULT_PESO_PASE))
            .andExpect(jsonPath("$.pesoDefensa").value(DEFAULT_PESO_DEFENSA))
            .andExpect(jsonPath("$.pesoRebote").value(DEFAULT_PESO_REBOTE))
            .andExpect(jsonPath("$.pesoFisico").value(DEFAULT_PESO_FISICO))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO.booleanValue()));
    }

    @Test
    @Transactional
    void getArquetipoJugadorsByIdFiltering() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        Long id = arquetipoJugador.getId();

        defaultArquetipoJugadorShouldBeFound("id.equals=" + id);
        defaultArquetipoJugadorShouldNotBeFound("id.notEquals=" + id);

        defaultArquetipoJugadorShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultArquetipoJugadorShouldNotBeFound("id.greaterThan=" + id);

        defaultArquetipoJugadorShouldBeFound("id.lessThanOrEqual=" + id);
        defaultArquetipoJugadorShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByCodigoIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where codigo equals to DEFAULT_CODIGO
        defaultArquetipoJugadorShouldBeFound("codigo.equals=" + DEFAULT_CODIGO);

        // Get all the arquetipoJugadorList where codigo equals to UPDATED_CODIGO
        defaultArquetipoJugadorShouldNotBeFound("codigo.equals=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByCodigoIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where codigo in DEFAULT_CODIGO or UPDATED_CODIGO
        defaultArquetipoJugadorShouldBeFound("codigo.in=" + DEFAULT_CODIGO + "," + UPDATED_CODIGO);

        // Get all the arquetipoJugadorList where codigo equals to UPDATED_CODIGO
        defaultArquetipoJugadorShouldNotBeFound("codigo.in=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByCodigoIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where codigo is not null
        defaultArquetipoJugadorShouldBeFound("codigo.specified=true");

        // Get all the arquetipoJugadorList where codigo is null
        defaultArquetipoJugadorShouldNotBeFound("codigo.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByCodigoContainsSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where codigo contains DEFAULT_CODIGO
        defaultArquetipoJugadorShouldBeFound("codigo.contains=" + DEFAULT_CODIGO);

        // Get all the arquetipoJugadorList where codigo contains UPDATED_CODIGO
        defaultArquetipoJugadorShouldNotBeFound("codigo.contains=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByCodigoNotContainsSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where codigo does not contain DEFAULT_CODIGO
        defaultArquetipoJugadorShouldNotBeFound("codigo.doesNotContain=" + DEFAULT_CODIGO);

        // Get all the arquetipoJugadorList where codigo does not contain UPDATED_CODIGO
        defaultArquetipoJugadorShouldBeFound("codigo.doesNotContain=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPosicionIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where posicion equals to DEFAULT_POSICION
        defaultArquetipoJugadorShouldBeFound("posicion.equals=" + DEFAULT_POSICION);

        // Get all the arquetipoJugadorList where posicion equals to UPDATED_POSICION
        defaultArquetipoJugadorShouldNotBeFound("posicion.equals=" + UPDATED_POSICION);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPosicionIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where posicion in DEFAULT_POSICION or UPDATED_POSICION
        defaultArquetipoJugadorShouldBeFound("posicion.in=" + DEFAULT_POSICION + "," + UPDATED_POSICION);

        // Get all the arquetipoJugadorList where posicion equals to UPDATED_POSICION
        defaultArquetipoJugadorShouldNotBeFound("posicion.in=" + UPDATED_POSICION);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPosicionIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where posicion is not null
        defaultArquetipoJugadorShouldBeFound("posicion.specified=true");

        // Get all the arquetipoJugadorList where posicion is null
        defaultArquetipoJugadorShouldNotBeFound("posicion.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByNombreEsIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where nombreEs equals to DEFAULT_NOMBRE_ES
        defaultArquetipoJugadorShouldBeFound("nombreEs.equals=" + DEFAULT_NOMBRE_ES);

        // Get all the arquetipoJugadorList where nombreEs equals to UPDATED_NOMBRE_ES
        defaultArquetipoJugadorShouldNotBeFound("nombreEs.equals=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByNombreEsIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where nombreEs in DEFAULT_NOMBRE_ES or UPDATED_NOMBRE_ES
        defaultArquetipoJugadorShouldBeFound("nombreEs.in=" + DEFAULT_NOMBRE_ES + "," + UPDATED_NOMBRE_ES);

        // Get all the arquetipoJugadorList where nombreEs equals to UPDATED_NOMBRE_ES
        defaultArquetipoJugadorShouldNotBeFound("nombreEs.in=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByNombreEsIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where nombreEs is not null
        defaultArquetipoJugadorShouldBeFound("nombreEs.specified=true");

        // Get all the arquetipoJugadorList where nombreEs is null
        defaultArquetipoJugadorShouldNotBeFound("nombreEs.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByNombreEsContainsSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where nombreEs contains DEFAULT_NOMBRE_ES
        defaultArquetipoJugadorShouldBeFound("nombreEs.contains=" + DEFAULT_NOMBRE_ES);

        // Get all the arquetipoJugadorList where nombreEs contains UPDATED_NOMBRE_ES
        defaultArquetipoJugadorShouldNotBeFound("nombreEs.contains=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByNombreEsNotContainsSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where nombreEs does not contain DEFAULT_NOMBRE_ES
        defaultArquetipoJugadorShouldNotBeFound("nombreEs.doesNotContain=" + DEFAULT_NOMBRE_ES);

        // Get all the arquetipoJugadorList where nombreEs does not contain UPDATED_NOMBRE_ES
        defaultArquetipoJugadorShouldBeFound("nombreEs.doesNotContain=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByNombreEnIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where nombreEn equals to DEFAULT_NOMBRE_EN
        defaultArquetipoJugadorShouldBeFound("nombreEn.equals=" + DEFAULT_NOMBRE_EN);

        // Get all the arquetipoJugadorList where nombreEn equals to UPDATED_NOMBRE_EN
        defaultArquetipoJugadorShouldNotBeFound("nombreEn.equals=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByNombreEnIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where nombreEn in DEFAULT_NOMBRE_EN or UPDATED_NOMBRE_EN
        defaultArquetipoJugadorShouldBeFound("nombreEn.in=" + DEFAULT_NOMBRE_EN + "," + UPDATED_NOMBRE_EN);

        // Get all the arquetipoJugadorList where nombreEn equals to UPDATED_NOMBRE_EN
        defaultArquetipoJugadorShouldNotBeFound("nombreEn.in=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByNombreEnIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where nombreEn is not null
        defaultArquetipoJugadorShouldBeFound("nombreEn.specified=true");

        // Get all the arquetipoJugadorList where nombreEn is null
        defaultArquetipoJugadorShouldNotBeFound("nombreEn.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByNombreEnContainsSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where nombreEn contains DEFAULT_NOMBRE_EN
        defaultArquetipoJugadorShouldBeFound("nombreEn.contains=" + DEFAULT_NOMBRE_EN);

        // Get all the arquetipoJugadorList where nombreEn contains UPDATED_NOMBRE_EN
        defaultArquetipoJugadorShouldNotBeFound("nombreEn.contains=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByNombreEnNotContainsSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where nombreEn does not contain DEFAULT_NOMBRE_EN
        defaultArquetipoJugadorShouldNotBeFound("nombreEn.doesNotContain=" + DEFAULT_NOMBRE_EN);

        // Get all the arquetipoJugadorList where nombreEn does not contain UPDATED_NOMBRE_EN
        defaultArquetipoJugadorShouldBeFound("nombreEn.doesNotContain=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoAparicionIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoAparicion equals to DEFAULT_PESO_APARICION
        defaultArquetipoJugadorShouldBeFound("pesoAparicion.equals=" + DEFAULT_PESO_APARICION);

        // Get all the arquetipoJugadorList where pesoAparicion equals to UPDATED_PESO_APARICION
        defaultArquetipoJugadorShouldNotBeFound("pesoAparicion.equals=" + UPDATED_PESO_APARICION);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoAparicionIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoAparicion in DEFAULT_PESO_APARICION or UPDATED_PESO_APARICION
        defaultArquetipoJugadorShouldBeFound("pesoAparicion.in=" + DEFAULT_PESO_APARICION + "," + UPDATED_PESO_APARICION);

        // Get all the arquetipoJugadorList where pesoAparicion equals to UPDATED_PESO_APARICION
        defaultArquetipoJugadorShouldNotBeFound("pesoAparicion.in=" + UPDATED_PESO_APARICION);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoAparicionIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoAparicion is not null
        defaultArquetipoJugadorShouldBeFound("pesoAparicion.specified=true");

        // Get all the arquetipoJugadorList where pesoAparicion is null
        defaultArquetipoJugadorShouldNotBeFound("pesoAparicion.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoAparicionIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoAparicion is greater than or equal to DEFAULT_PESO_APARICION
        defaultArquetipoJugadorShouldBeFound("pesoAparicion.greaterThanOrEqual=" + DEFAULT_PESO_APARICION);

        // Get all the arquetipoJugadorList where pesoAparicion is greater than or equal to (DEFAULT_PESO_APARICION + 1)
        defaultArquetipoJugadorShouldNotBeFound("pesoAparicion.greaterThanOrEqual=" + (DEFAULT_PESO_APARICION + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoAparicionIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoAparicion is less than or equal to DEFAULT_PESO_APARICION
        defaultArquetipoJugadorShouldBeFound("pesoAparicion.lessThanOrEqual=" + DEFAULT_PESO_APARICION);

        // Get all the arquetipoJugadorList where pesoAparicion is less than or equal to SMALLER_PESO_APARICION
        defaultArquetipoJugadorShouldNotBeFound("pesoAparicion.lessThanOrEqual=" + SMALLER_PESO_APARICION);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoAparicionIsLessThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoAparicion is less than DEFAULT_PESO_APARICION
        defaultArquetipoJugadorShouldNotBeFound("pesoAparicion.lessThan=" + DEFAULT_PESO_APARICION);

        // Get all the arquetipoJugadorList where pesoAparicion is less than (DEFAULT_PESO_APARICION + 1)
        defaultArquetipoJugadorShouldBeFound("pesoAparicion.lessThan=" + (DEFAULT_PESO_APARICION + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoAparicionIsGreaterThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoAparicion is greater than DEFAULT_PESO_APARICION
        defaultArquetipoJugadorShouldNotBeFound("pesoAparicion.greaterThan=" + DEFAULT_PESO_APARICION);

        // Get all the arquetipoJugadorList where pesoAparicion is greater than SMALLER_PESO_APARICION
        defaultArquetipoJugadorShouldBeFound("pesoAparicion.greaterThan=" + SMALLER_PESO_APARICION);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMinCmIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMinCm equals to DEFAULT_ALTURA_MIN_CM
        defaultArquetipoJugadorShouldBeFound("alturaMinCm.equals=" + DEFAULT_ALTURA_MIN_CM);

        // Get all the arquetipoJugadorList where alturaMinCm equals to UPDATED_ALTURA_MIN_CM
        defaultArquetipoJugadorShouldNotBeFound("alturaMinCm.equals=" + UPDATED_ALTURA_MIN_CM);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMinCmIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMinCm in DEFAULT_ALTURA_MIN_CM or UPDATED_ALTURA_MIN_CM
        defaultArquetipoJugadorShouldBeFound("alturaMinCm.in=" + DEFAULT_ALTURA_MIN_CM + "," + UPDATED_ALTURA_MIN_CM);

        // Get all the arquetipoJugadorList where alturaMinCm equals to UPDATED_ALTURA_MIN_CM
        defaultArquetipoJugadorShouldNotBeFound("alturaMinCm.in=" + UPDATED_ALTURA_MIN_CM);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMinCmIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMinCm is not null
        defaultArquetipoJugadorShouldBeFound("alturaMinCm.specified=true");

        // Get all the arquetipoJugadorList where alturaMinCm is null
        defaultArquetipoJugadorShouldNotBeFound("alturaMinCm.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMinCmIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMinCm is greater than or equal to DEFAULT_ALTURA_MIN_CM
        defaultArquetipoJugadorShouldBeFound("alturaMinCm.greaterThanOrEqual=" + DEFAULT_ALTURA_MIN_CM);

        // Get all the arquetipoJugadorList where alturaMinCm is greater than or equal to (DEFAULT_ALTURA_MIN_CM + 1)
        defaultArquetipoJugadorShouldNotBeFound("alturaMinCm.greaterThanOrEqual=" + (DEFAULT_ALTURA_MIN_CM + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMinCmIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMinCm is less than or equal to DEFAULT_ALTURA_MIN_CM
        defaultArquetipoJugadorShouldBeFound("alturaMinCm.lessThanOrEqual=" + DEFAULT_ALTURA_MIN_CM);

        // Get all the arquetipoJugadorList where alturaMinCm is less than or equal to SMALLER_ALTURA_MIN_CM
        defaultArquetipoJugadorShouldNotBeFound("alturaMinCm.lessThanOrEqual=" + SMALLER_ALTURA_MIN_CM);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMinCmIsLessThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMinCm is less than DEFAULT_ALTURA_MIN_CM
        defaultArquetipoJugadorShouldNotBeFound("alturaMinCm.lessThan=" + DEFAULT_ALTURA_MIN_CM);

        // Get all the arquetipoJugadorList where alturaMinCm is less than (DEFAULT_ALTURA_MIN_CM + 1)
        defaultArquetipoJugadorShouldBeFound("alturaMinCm.lessThan=" + (DEFAULT_ALTURA_MIN_CM + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMinCmIsGreaterThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMinCm is greater than DEFAULT_ALTURA_MIN_CM
        defaultArquetipoJugadorShouldNotBeFound("alturaMinCm.greaterThan=" + DEFAULT_ALTURA_MIN_CM);

        // Get all the arquetipoJugadorList where alturaMinCm is greater than SMALLER_ALTURA_MIN_CM
        defaultArquetipoJugadorShouldBeFound("alturaMinCm.greaterThan=" + SMALLER_ALTURA_MIN_CM);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMaxCmIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMaxCm equals to DEFAULT_ALTURA_MAX_CM
        defaultArquetipoJugadorShouldBeFound("alturaMaxCm.equals=" + DEFAULT_ALTURA_MAX_CM);

        // Get all the arquetipoJugadorList where alturaMaxCm equals to UPDATED_ALTURA_MAX_CM
        defaultArquetipoJugadorShouldNotBeFound("alturaMaxCm.equals=" + UPDATED_ALTURA_MAX_CM);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMaxCmIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMaxCm in DEFAULT_ALTURA_MAX_CM or UPDATED_ALTURA_MAX_CM
        defaultArquetipoJugadorShouldBeFound("alturaMaxCm.in=" + DEFAULT_ALTURA_MAX_CM + "," + UPDATED_ALTURA_MAX_CM);

        // Get all the arquetipoJugadorList where alturaMaxCm equals to UPDATED_ALTURA_MAX_CM
        defaultArquetipoJugadorShouldNotBeFound("alturaMaxCm.in=" + UPDATED_ALTURA_MAX_CM);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMaxCmIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMaxCm is not null
        defaultArquetipoJugadorShouldBeFound("alturaMaxCm.specified=true");

        // Get all the arquetipoJugadorList where alturaMaxCm is null
        defaultArquetipoJugadorShouldNotBeFound("alturaMaxCm.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMaxCmIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMaxCm is greater than or equal to DEFAULT_ALTURA_MAX_CM
        defaultArquetipoJugadorShouldBeFound("alturaMaxCm.greaterThanOrEqual=" + DEFAULT_ALTURA_MAX_CM);

        // Get all the arquetipoJugadorList where alturaMaxCm is greater than or equal to (DEFAULT_ALTURA_MAX_CM + 1)
        defaultArquetipoJugadorShouldNotBeFound("alturaMaxCm.greaterThanOrEqual=" + (DEFAULT_ALTURA_MAX_CM + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMaxCmIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMaxCm is less than or equal to DEFAULT_ALTURA_MAX_CM
        defaultArquetipoJugadorShouldBeFound("alturaMaxCm.lessThanOrEqual=" + DEFAULT_ALTURA_MAX_CM);

        // Get all the arquetipoJugadorList where alturaMaxCm is less than or equal to SMALLER_ALTURA_MAX_CM
        defaultArquetipoJugadorShouldNotBeFound("alturaMaxCm.lessThanOrEqual=" + SMALLER_ALTURA_MAX_CM);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMaxCmIsLessThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMaxCm is less than DEFAULT_ALTURA_MAX_CM
        defaultArquetipoJugadorShouldNotBeFound("alturaMaxCm.lessThan=" + DEFAULT_ALTURA_MAX_CM);

        // Get all the arquetipoJugadorList where alturaMaxCm is less than (DEFAULT_ALTURA_MAX_CM + 1)
        defaultArquetipoJugadorShouldBeFound("alturaMaxCm.lessThan=" + (DEFAULT_ALTURA_MAX_CM + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByAlturaMaxCmIsGreaterThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where alturaMaxCm is greater than DEFAULT_ALTURA_MAX_CM
        defaultArquetipoJugadorShouldNotBeFound("alturaMaxCm.greaterThan=" + DEFAULT_ALTURA_MAX_CM);

        // Get all the arquetipoJugadorList where alturaMaxCm is greater than SMALLER_ALTURA_MAX_CM
        defaultArquetipoJugadorShouldBeFound("alturaMaxCm.greaterThan=" + SMALLER_ALTURA_MAX_CM);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMinKgIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMinKg equals to DEFAULT_PESO_MIN_KG
        defaultArquetipoJugadorShouldBeFound("pesoMinKg.equals=" + DEFAULT_PESO_MIN_KG);

        // Get all the arquetipoJugadorList where pesoMinKg equals to UPDATED_PESO_MIN_KG
        defaultArquetipoJugadorShouldNotBeFound("pesoMinKg.equals=" + UPDATED_PESO_MIN_KG);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMinKgIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMinKg in DEFAULT_PESO_MIN_KG or UPDATED_PESO_MIN_KG
        defaultArquetipoJugadorShouldBeFound("pesoMinKg.in=" + DEFAULT_PESO_MIN_KG + "," + UPDATED_PESO_MIN_KG);

        // Get all the arquetipoJugadorList where pesoMinKg equals to UPDATED_PESO_MIN_KG
        defaultArquetipoJugadorShouldNotBeFound("pesoMinKg.in=" + UPDATED_PESO_MIN_KG);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMinKgIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMinKg is not null
        defaultArquetipoJugadorShouldBeFound("pesoMinKg.specified=true");

        // Get all the arquetipoJugadorList where pesoMinKg is null
        defaultArquetipoJugadorShouldNotBeFound("pesoMinKg.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMinKgIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMinKg is greater than or equal to DEFAULT_PESO_MIN_KG
        defaultArquetipoJugadorShouldBeFound("pesoMinKg.greaterThanOrEqual=" + DEFAULT_PESO_MIN_KG);

        // Get all the arquetipoJugadorList where pesoMinKg is greater than or equal to (DEFAULT_PESO_MIN_KG + 1)
        defaultArquetipoJugadorShouldNotBeFound("pesoMinKg.greaterThanOrEqual=" + (DEFAULT_PESO_MIN_KG + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMinKgIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMinKg is less than or equal to DEFAULT_PESO_MIN_KG
        defaultArquetipoJugadorShouldBeFound("pesoMinKg.lessThanOrEqual=" + DEFAULT_PESO_MIN_KG);

        // Get all the arquetipoJugadorList where pesoMinKg is less than or equal to SMALLER_PESO_MIN_KG
        defaultArquetipoJugadorShouldNotBeFound("pesoMinKg.lessThanOrEqual=" + SMALLER_PESO_MIN_KG);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMinKgIsLessThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMinKg is less than DEFAULT_PESO_MIN_KG
        defaultArquetipoJugadorShouldNotBeFound("pesoMinKg.lessThan=" + DEFAULT_PESO_MIN_KG);

        // Get all the arquetipoJugadorList where pesoMinKg is less than (DEFAULT_PESO_MIN_KG + 1)
        defaultArquetipoJugadorShouldBeFound("pesoMinKg.lessThan=" + (DEFAULT_PESO_MIN_KG + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMinKgIsGreaterThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMinKg is greater than DEFAULT_PESO_MIN_KG
        defaultArquetipoJugadorShouldNotBeFound("pesoMinKg.greaterThan=" + DEFAULT_PESO_MIN_KG);

        // Get all the arquetipoJugadorList where pesoMinKg is greater than SMALLER_PESO_MIN_KG
        defaultArquetipoJugadorShouldBeFound("pesoMinKg.greaterThan=" + SMALLER_PESO_MIN_KG);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMaxKgIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMaxKg equals to DEFAULT_PESO_MAX_KG
        defaultArquetipoJugadorShouldBeFound("pesoMaxKg.equals=" + DEFAULT_PESO_MAX_KG);

        // Get all the arquetipoJugadorList where pesoMaxKg equals to UPDATED_PESO_MAX_KG
        defaultArquetipoJugadorShouldNotBeFound("pesoMaxKg.equals=" + UPDATED_PESO_MAX_KG);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMaxKgIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMaxKg in DEFAULT_PESO_MAX_KG or UPDATED_PESO_MAX_KG
        defaultArquetipoJugadorShouldBeFound("pesoMaxKg.in=" + DEFAULT_PESO_MAX_KG + "," + UPDATED_PESO_MAX_KG);

        // Get all the arquetipoJugadorList where pesoMaxKg equals to UPDATED_PESO_MAX_KG
        defaultArquetipoJugadorShouldNotBeFound("pesoMaxKg.in=" + UPDATED_PESO_MAX_KG);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMaxKgIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMaxKg is not null
        defaultArquetipoJugadorShouldBeFound("pesoMaxKg.specified=true");

        // Get all the arquetipoJugadorList where pesoMaxKg is null
        defaultArquetipoJugadorShouldNotBeFound("pesoMaxKg.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMaxKgIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMaxKg is greater than or equal to DEFAULT_PESO_MAX_KG
        defaultArquetipoJugadorShouldBeFound("pesoMaxKg.greaterThanOrEqual=" + DEFAULT_PESO_MAX_KG);

        // Get all the arquetipoJugadorList where pesoMaxKg is greater than or equal to (DEFAULT_PESO_MAX_KG + 1)
        defaultArquetipoJugadorShouldNotBeFound("pesoMaxKg.greaterThanOrEqual=" + (DEFAULT_PESO_MAX_KG + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMaxKgIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMaxKg is less than or equal to DEFAULT_PESO_MAX_KG
        defaultArquetipoJugadorShouldBeFound("pesoMaxKg.lessThanOrEqual=" + DEFAULT_PESO_MAX_KG);

        // Get all the arquetipoJugadorList where pesoMaxKg is less than or equal to SMALLER_PESO_MAX_KG
        defaultArquetipoJugadorShouldNotBeFound("pesoMaxKg.lessThanOrEqual=" + SMALLER_PESO_MAX_KG);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMaxKgIsLessThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMaxKg is less than DEFAULT_PESO_MAX_KG
        defaultArquetipoJugadorShouldNotBeFound("pesoMaxKg.lessThan=" + DEFAULT_PESO_MAX_KG);

        // Get all the arquetipoJugadorList where pesoMaxKg is less than (DEFAULT_PESO_MAX_KG + 1)
        defaultArquetipoJugadorShouldBeFound("pesoMaxKg.lessThan=" + (DEFAULT_PESO_MAX_KG + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoMaxKgIsGreaterThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoMaxKg is greater than DEFAULT_PESO_MAX_KG
        defaultArquetipoJugadorShouldNotBeFound("pesoMaxKg.greaterThan=" + DEFAULT_PESO_MAX_KG);

        // Get all the arquetipoJugadorList where pesoMaxKg is greater than SMALLER_PESO_MAX_KG
        defaultArquetipoJugadorShouldBeFound("pesoMaxKg.greaterThan=" + SMALLER_PESO_MAX_KG);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroExtIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroExt equals to DEFAULT_PESO_TIRO_EXT
        defaultArquetipoJugadorShouldBeFound("pesoTiroExt.equals=" + DEFAULT_PESO_TIRO_EXT);

        // Get all the arquetipoJugadorList where pesoTiroExt equals to UPDATED_PESO_TIRO_EXT
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroExt.equals=" + UPDATED_PESO_TIRO_EXT);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroExtIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroExt in DEFAULT_PESO_TIRO_EXT or UPDATED_PESO_TIRO_EXT
        defaultArquetipoJugadorShouldBeFound("pesoTiroExt.in=" + DEFAULT_PESO_TIRO_EXT + "," + UPDATED_PESO_TIRO_EXT);

        // Get all the arquetipoJugadorList where pesoTiroExt equals to UPDATED_PESO_TIRO_EXT
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroExt.in=" + UPDATED_PESO_TIRO_EXT);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroExtIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroExt is not null
        defaultArquetipoJugadorShouldBeFound("pesoTiroExt.specified=true");

        // Get all the arquetipoJugadorList where pesoTiroExt is null
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroExt.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroExtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroExt is greater than or equal to DEFAULT_PESO_TIRO_EXT
        defaultArquetipoJugadorShouldBeFound("pesoTiroExt.greaterThanOrEqual=" + DEFAULT_PESO_TIRO_EXT);

        // Get all the arquetipoJugadorList where pesoTiroExt is greater than or equal to (DEFAULT_PESO_TIRO_EXT + 1)
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroExt.greaterThanOrEqual=" + (DEFAULT_PESO_TIRO_EXT + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroExtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroExt is less than or equal to DEFAULT_PESO_TIRO_EXT
        defaultArquetipoJugadorShouldBeFound("pesoTiroExt.lessThanOrEqual=" + DEFAULT_PESO_TIRO_EXT);

        // Get all the arquetipoJugadorList where pesoTiroExt is less than or equal to SMALLER_PESO_TIRO_EXT
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroExt.lessThanOrEqual=" + SMALLER_PESO_TIRO_EXT);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroExtIsLessThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroExt is less than DEFAULT_PESO_TIRO_EXT
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroExt.lessThan=" + DEFAULT_PESO_TIRO_EXT);

        // Get all the arquetipoJugadorList where pesoTiroExt is less than (DEFAULT_PESO_TIRO_EXT + 1)
        defaultArquetipoJugadorShouldBeFound("pesoTiroExt.lessThan=" + (DEFAULT_PESO_TIRO_EXT + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroExtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroExt is greater than DEFAULT_PESO_TIRO_EXT
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroExt.greaterThan=" + DEFAULT_PESO_TIRO_EXT);

        // Get all the arquetipoJugadorList where pesoTiroExt is greater than SMALLER_PESO_TIRO_EXT
        defaultArquetipoJugadorShouldBeFound("pesoTiroExt.greaterThan=" + SMALLER_PESO_TIRO_EXT);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroIntIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroInt equals to DEFAULT_PESO_TIRO_INT
        defaultArquetipoJugadorShouldBeFound("pesoTiroInt.equals=" + DEFAULT_PESO_TIRO_INT);

        // Get all the arquetipoJugadorList where pesoTiroInt equals to UPDATED_PESO_TIRO_INT
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroInt.equals=" + UPDATED_PESO_TIRO_INT);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroIntIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroInt in DEFAULT_PESO_TIRO_INT or UPDATED_PESO_TIRO_INT
        defaultArquetipoJugadorShouldBeFound("pesoTiroInt.in=" + DEFAULT_PESO_TIRO_INT + "," + UPDATED_PESO_TIRO_INT);

        // Get all the arquetipoJugadorList where pesoTiroInt equals to UPDATED_PESO_TIRO_INT
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroInt.in=" + UPDATED_PESO_TIRO_INT);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroIntIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroInt is not null
        defaultArquetipoJugadorShouldBeFound("pesoTiroInt.specified=true");

        // Get all the arquetipoJugadorList where pesoTiroInt is null
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroInt.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroIntIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroInt is greater than or equal to DEFAULT_PESO_TIRO_INT
        defaultArquetipoJugadorShouldBeFound("pesoTiroInt.greaterThanOrEqual=" + DEFAULT_PESO_TIRO_INT);

        // Get all the arquetipoJugadorList where pesoTiroInt is greater than or equal to (DEFAULT_PESO_TIRO_INT + 1)
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroInt.greaterThanOrEqual=" + (DEFAULT_PESO_TIRO_INT + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroIntIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroInt is less than or equal to DEFAULT_PESO_TIRO_INT
        defaultArquetipoJugadorShouldBeFound("pesoTiroInt.lessThanOrEqual=" + DEFAULT_PESO_TIRO_INT);

        // Get all the arquetipoJugadorList where pesoTiroInt is less than or equal to SMALLER_PESO_TIRO_INT
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroInt.lessThanOrEqual=" + SMALLER_PESO_TIRO_INT);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroIntIsLessThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroInt is less than DEFAULT_PESO_TIRO_INT
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroInt.lessThan=" + DEFAULT_PESO_TIRO_INT);

        // Get all the arquetipoJugadorList where pesoTiroInt is less than (DEFAULT_PESO_TIRO_INT + 1)
        defaultArquetipoJugadorShouldBeFound("pesoTiroInt.lessThan=" + (DEFAULT_PESO_TIRO_INT + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoTiroIntIsGreaterThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoTiroInt is greater than DEFAULT_PESO_TIRO_INT
        defaultArquetipoJugadorShouldNotBeFound("pesoTiroInt.greaterThan=" + DEFAULT_PESO_TIRO_INT);

        // Get all the arquetipoJugadorList where pesoTiroInt is greater than SMALLER_PESO_TIRO_INT
        defaultArquetipoJugadorShouldBeFound("pesoTiroInt.greaterThan=" + SMALLER_PESO_TIRO_INT);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoPaseIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoPase equals to DEFAULT_PESO_PASE
        defaultArquetipoJugadorShouldBeFound("pesoPase.equals=" + DEFAULT_PESO_PASE);

        // Get all the arquetipoJugadorList where pesoPase equals to UPDATED_PESO_PASE
        defaultArquetipoJugadorShouldNotBeFound("pesoPase.equals=" + UPDATED_PESO_PASE);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoPaseIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoPase in DEFAULT_PESO_PASE or UPDATED_PESO_PASE
        defaultArquetipoJugadorShouldBeFound("pesoPase.in=" + DEFAULT_PESO_PASE + "," + UPDATED_PESO_PASE);

        // Get all the arquetipoJugadorList where pesoPase equals to UPDATED_PESO_PASE
        defaultArquetipoJugadorShouldNotBeFound("pesoPase.in=" + UPDATED_PESO_PASE);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoPaseIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoPase is not null
        defaultArquetipoJugadorShouldBeFound("pesoPase.specified=true");

        // Get all the arquetipoJugadorList where pesoPase is null
        defaultArquetipoJugadorShouldNotBeFound("pesoPase.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoPaseIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoPase is greater than or equal to DEFAULT_PESO_PASE
        defaultArquetipoJugadorShouldBeFound("pesoPase.greaterThanOrEqual=" + DEFAULT_PESO_PASE);

        // Get all the arquetipoJugadorList where pesoPase is greater than or equal to (DEFAULT_PESO_PASE + 1)
        defaultArquetipoJugadorShouldNotBeFound("pesoPase.greaterThanOrEqual=" + (DEFAULT_PESO_PASE + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoPaseIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoPase is less than or equal to DEFAULT_PESO_PASE
        defaultArquetipoJugadorShouldBeFound("pesoPase.lessThanOrEqual=" + DEFAULT_PESO_PASE);

        // Get all the arquetipoJugadorList where pesoPase is less than or equal to SMALLER_PESO_PASE
        defaultArquetipoJugadorShouldNotBeFound("pesoPase.lessThanOrEqual=" + SMALLER_PESO_PASE);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoPaseIsLessThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoPase is less than DEFAULT_PESO_PASE
        defaultArquetipoJugadorShouldNotBeFound("pesoPase.lessThan=" + DEFAULT_PESO_PASE);

        // Get all the arquetipoJugadorList where pesoPase is less than (DEFAULT_PESO_PASE + 1)
        defaultArquetipoJugadorShouldBeFound("pesoPase.lessThan=" + (DEFAULT_PESO_PASE + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoPaseIsGreaterThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoPase is greater than DEFAULT_PESO_PASE
        defaultArquetipoJugadorShouldNotBeFound("pesoPase.greaterThan=" + DEFAULT_PESO_PASE);

        // Get all the arquetipoJugadorList where pesoPase is greater than SMALLER_PESO_PASE
        defaultArquetipoJugadorShouldBeFound("pesoPase.greaterThan=" + SMALLER_PESO_PASE);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoDefensaIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoDefensa equals to DEFAULT_PESO_DEFENSA
        defaultArquetipoJugadorShouldBeFound("pesoDefensa.equals=" + DEFAULT_PESO_DEFENSA);

        // Get all the arquetipoJugadorList where pesoDefensa equals to UPDATED_PESO_DEFENSA
        defaultArquetipoJugadorShouldNotBeFound("pesoDefensa.equals=" + UPDATED_PESO_DEFENSA);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoDefensaIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoDefensa in DEFAULT_PESO_DEFENSA or UPDATED_PESO_DEFENSA
        defaultArquetipoJugadorShouldBeFound("pesoDefensa.in=" + DEFAULT_PESO_DEFENSA + "," + UPDATED_PESO_DEFENSA);

        // Get all the arquetipoJugadorList where pesoDefensa equals to UPDATED_PESO_DEFENSA
        defaultArquetipoJugadorShouldNotBeFound("pesoDefensa.in=" + UPDATED_PESO_DEFENSA);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoDefensaIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoDefensa is not null
        defaultArquetipoJugadorShouldBeFound("pesoDefensa.specified=true");

        // Get all the arquetipoJugadorList where pesoDefensa is null
        defaultArquetipoJugadorShouldNotBeFound("pesoDefensa.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoDefensaIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoDefensa is greater than or equal to DEFAULT_PESO_DEFENSA
        defaultArquetipoJugadorShouldBeFound("pesoDefensa.greaterThanOrEqual=" + DEFAULT_PESO_DEFENSA);

        // Get all the arquetipoJugadorList where pesoDefensa is greater than or equal to (DEFAULT_PESO_DEFENSA + 1)
        defaultArquetipoJugadorShouldNotBeFound("pesoDefensa.greaterThanOrEqual=" + (DEFAULT_PESO_DEFENSA + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoDefensaIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoDefensa is less than or equal to DEFAULT_PESO_DEFENSA
        defaultArquetipoJugadorShouldBeFound("pesoDefensa.lessThanOrEqual=" + DEFAULT_PESO_DEFENSA);

        // Get all the arquetipoJugadorList where pesoDefensa is less than or equal to SMALLER_PESO_DEFENSA
        defaultArquetipoJugadorShouldNotBeFound("pesoDefensa.lessThanOrEqual=" + SMALLER_PESO_DEFENSA);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoDefensaIsLessThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoDefensa is less than DEFAULT_PESO_DEFENSA
        defaultArquetipoJugadorShouldNotBeFound("pesoDefensa.lessThan=" + DEFAULT_PESO_DEFENSA);

        // Get all the arquetipoJugadorList where pesoDefensa is less than (DEFAULT_PESO_DEFENSA + 1)
        defaultArquetipoJugadorShouldBeFound("pesoDefensa.lessThan=" + (DEFAULT_PESO_DEFENSA + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoDefensaIsGreaterThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoDefensa is greater than DEFAULT_PESO_DEFENSA
        defaultArquetipoJugadorShouldNotBeFound("pesoDefensa.greaterThan=" + DEFAULT_PESO_DEFENSA);

        // Get all the arquetipoJugadorList where pesoDefensa is greater than SMALLER_PESO_DEFENSA
        defaultArquetipoJugadorShouldBeFound("pesoDefensa.greaterThan=" + SMALLER_PESO_DEFENSA);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoReboteIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoRebote equals to DEFAULT_PESO_REBOTE
        defaultArquetipoJugadorShouldBeFound("pesoRebote.equals=" + DEFAULT_PESO_REBOTE);

        // Get all the arquetipoJugadorList where pesoRebote equals to UPDATED_PESO_REBOTE
        defaultArquetipoJugadorShouldNotBeFound("pesoRebote.equals=" + UPDATED_PESO_REBOTE);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoReboteIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoRebote in DEFAULT_PESO_REBOTE or UPDATED_PESO_REBOTE
        defaultArquetipoJugadorShouldBeFound("pesoRebote.in=" + DEFAULT_PESO_REBOTE + "," + UPDATED_PESO_REBOTE);

        // Get all the arquetipoJugadorList where pesoRebote equals to UPDATED_PESO_REBOTE
        defaultArquetipoJugadorShouldNotBeFound("pesoRebote.in=" + UPDATED_PESO_REBOTE);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoReboteIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoRebote is not null
        defaultArquetipoJugadorShouldBeFound("pesoRebote.specified=true");

        // Get all the arquetipoJugadorList where pesoRebote is null
        defaultArquetipoJugadorShouldNotBeFound("pesoRebote.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoReboteIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoRebote is greater than or equal to DEFAULT_PESO_REBOTE
        defaultArquetipoJugadorShouldBeFound("pesoRebote.greaterThanOrEqual=" + DEFAULT_PESO_REBOTE);

        // Get all the arquetipoJugadorList where pesoRebote is greater than or equal to (DEFAULT_PESO_REBOTE + 1)
        defaultArquetipoJugadorShouldNotBeFound("pesoRebote.greaterThanOrEqual=" + (DEFAULT_PESO_REBOTE + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoReboteIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoRebote is less than or equal to DEFAULT_PESO_REBOTE
        defaultArquetipoJugadorShouldBeFound("pesoRebote.lessThanOrEqual=" + DEFAULT_PESO_REBOTE);

        // Get all the arquetipoJugadorList where pesoRebote is less than or equal to SMALLER_PESO_REBOTE
        defaultArquetipoJugadorShouldNotBeFound("pesoRebote.lessThanOrEqual=" + SMALLER_PESO_REBOTE);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoReboteIsLessThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoRebote is less than DEFAULT_PESO_REBOTE
        defaultArquetipoJugadorShouldNotBeFound("pesoRebote.lessThan=" + DEFAULT_PESO_REBOTE);

        // Get all the arquetipoJugadorList where pesoRebote is less than (DEFAULT_PESO_REBOTE + 1)
        defaultArquetipoJugadorShouldBeFound("pesoRebote.lessThan=" + (DEFAULT_PESO_REBOTE + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoReboteIsGreaterThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoRebote is greater than DEFAULT_PESO_REBOTE
        defaultArquetipoJugadorShouldNotBeFound("pesoRebote.greaterThan=" + DEFAULT_PESO_REBOTE);

        // Get all the arquetipoJugadorList where pesoRebote is greater than SMALLER_PESO_REBOTE
        defaultArquetipoJugadorShouldBeFound("pesoRebote.greaterThan=" + SMALLER_PESO_REBOTE);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoFisicoIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoFisico equals to DEFAULT_PESO_FISICO
        defaultArquetipoJugadorShouldBeFound("pesoFisico.equals=" + DEFAULT_PESO_FISICO);

        // Get all the arquetipoJugadorList where pesoFisico equals to UPDATED_PESO_FISICO
        defaultArquetipoJugadorShouldNotBeFound("pesoFisico.equals=" + UPDATED_PESO_FISICO);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoFisicoIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoFisico in DEFAULT_PESO_FISICO or UPDATED_PESO_FISICO
        defaultArquetipoJugadorShouldBeFound("pesoFisico.in=" + DEFAULT_PESO_FISICO + "," + UPDATED_PESO_FISICO);

        // Get all the arquetipoJugadorList where pesoFisico equals to UPDATED_PESO_FISICO
        defaultArquetipoJugadorShouldNotBeFound("pesoFisico.in=" + UPDATED_PESO_FISICO);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoFisicoIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoFisico is not null
        defaultArquetipoJugadorShouldBeFound("pesoFisico.specified=true");

        // Get all the arquetipoJugadorList where pesoFisico is null
        defaultArquetipoJugadorShouldNotBeFound("pesoFisico.specified=false");
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoFisicoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoFisico is greater than or equal to DEFAULT_PESO_FISICO
        defaultArquetipoJugadorShouldBeFound("pesoFisico.greaterThanOrEqual=" + DEFAULT_PESO_FISICO);

        // Get all the arquetipoJugadorList where pesoFisico is greater than or equal to (DEFAULT_PESO_FISICO + 1)
        defaultArquetipoJugadorShouldNotBeFound("pesoFisico.greaterThanOrEqual=" + (DEFAULT_PESO_FISICO + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoFisicoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoFisico is less than or equal to DEFAULT_PESO_FISICO
        defaultArquetipoJugadorShouldBeFound("pesoFisico.lessThanOrEqual=" + DEFAULT_PESO_FISICO);

        // Get all the arquetipoJugadorList where pesoFisico is less than or equal to SMALLER_PESO_FISICO
        defaultArquetipoJugadorShouldNotBeFound("pesoFisico.lessThanOrEqual=" + SMALLER_PESO_FISICO);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoFisicoIsLessThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoFisico is less than DEFAULT_PESO_FISICO
        defaultArquetipoJugadorShouldNotBeFound("pesoFisico.lessThan=" + DEFAULT_PESO_FISICO);

        // Get all the arquetipoJugadorList where pesoFisico is less than (DEFAULT_PESO_FISICO + 1)
        defaultArquetipoJugadorShouldBeFound("pesoFisico.lessThan=" + (DEFAULT_PESO_FISICO + 1));
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByPesoFisicoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where pesoFisico is greater than DEFAULT_PESO_FISICO
        defaultArquetipoJugadorShouldNotBeFound("pesoFisico.greaterThan=" + DEFAULT_PESO_FISICO);

        // Get all the arquetipoJugadorList where pesoFisico is greater than SMALLER_PESO_FISICO
        defaultArquetipoJugadorShouldBeFound("pesoFisico.greaterThan=" + SMALLER_PESO_FISICO);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByActivoIsEqualToSomething() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where activo equals to DEFAULT_ACTIVO
        defaultArquetipoJugadorShouldBeFound("activo.equals=" + DEFAULT_ACTIVO);

        // Get all the arquetipoJugadorList where activo equals to UPDATED_ACTIVO
        defaultArquetipoJugadorShouldNotBeFound("activo.equals=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByActivoIsInShouldWork() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where activo in DEFAULT_ACTIVO or UPDATED_ACTIVO
        defaultArquetipoJugadorShouldBeFound("activo.in=" + DEFAULT_ACTIVO + "," + UPDATED_ACTIVO);

        // Get all the arquetipoJugadorList where activo equals to UPDATED_ACTIVO
        defaultArquetipoJugadorShouldNotBeFound("activo.in=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllArquetipoJugadorsByActivoIsNullOrNotNull() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        // Get all the arquetipoJugadorList where activo is not null
        defaultArquetipoJugadorShouldBeFound("activo.specified=true");

        // Get all the arquetipoJugadorList where activo is null
        defaultArquetipoJugadorShouldNotBeFound("activo.specified=false");
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultArquetipoJugadorShouldBeFound(String filter) throws Exception {
        restArquetipoJugadorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(arquetipoJugador.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigo").value(hasItem(DEFAULT_CODIGO)))
            .andExpect(jsonPath("$.[*].posicion").value(hasItem(DEFAULT_POSICION.toString())))
            .andExpect(jsonPath("$.[*].nombreEs").value(hasItem(DEFAULT_NOMBRE_ES)))
            .andExpect(jsonPath("$.[*].nombreEn").value(hasItem(DEFAULT_NOMBRE_EN)))
            .andExpect(jsonPath("$.[*].pesoAparicion").value(hasItem(DEFAULT_PESO_APARICION)))
            .andExpect(jsonPath("$.[*].alturaMinCm").value(hasItem(DEFAULT_ALTURA_MIN_CM)))
            .andExpect(jsonPath("$.[*].alturaMaxCm").value(hasItem(DEFAULT_ALTURA_MAX_CM)))
            .andExpect(jsonPath("$.[*].pesoMinKg").value(hasItem(DEFAULT_PESO_MIN_KG)))
            .andExpect(jsonPath("$.[*].pesoMaxKg").value(hasItem(DEFAULT_PESO_MAX_KG)))
            .andExpect(jsonPath("$.[*].pesoTiroExt").value(hasItem(DEFAULT_PESO_TIRO_EXT)))
            .andExpect(jsonPath("$.[*].pesoTiroInt").value(hasItem(DEFAULT_PESO_TIRO_INT)))
            .andExpect(jsonPath("$.[*].pesoPase").value(hasItem(DEFAULT_PESO_PASE)))
            .andExpect(jsonPath("$.[*].pesoDefensa").value(hasItem(DEFAULT_PESO_DEFENSA)))
            .andExpect(jsonPath("$.[*].pesoRebote").value(hasItem(DEFAULT_PESO_REBOTE)))
            .andExpect(jsonPath("$.[*].pesoFisico").value(hasItem(DEFAULT_PESO_FISICO)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO.booleanValue())));

        // Check, that the count call also returns 1
        restArquetipoJugadorMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultArquetipoJugadorShouldNotBeFound(String filter) throws Exception {
        restArquetipoJugadorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restArquetipoJugadorMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingArquetipoJugador() throws Exception {
        // Get the arquetipoJugador
        restArquetipoJugadorMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingArquetipoJugador() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        int databaseSizeBeforeUpdate = arquetipoJugadorRepository.findAll().size();

        // Update the arquetipoJugador
        ArquetipoJugador updatedArquetipoJugador = arquetipoJugadorRepository.findById(arquetipoJugador.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedArquetipoJugador are not directly saved in db
        em.detach(updatedArquetipoJugador);
        updatedArquetipoJugador
            .codigo(UPDATED_CODIGO)
            .posicion(UPDATED_POSICION)
            .nombreEs(UPDATED_NOMBRE_ES)
            .nombreEn(UPDATED_NOMBRE_EN)
            .pesoAparicion(UPDATED_PESO_APARICION)
            .alturaMinCm(UPDATED_ALTURA_MIN_CM)
            .alturaMaxCm(UPDATED_ALTURA_MAX_CM)
            .pesoMinKg(UPDATED_PESO_MIN_KG)
            .pesoMaxKg(UPDATED_PESO_MAX_KG)
            .pesoTiroExt(UPDATED_PESO_TIRO_EXT)
            .pesoTiroInt(UPDATED_PESO_TIRO_INT)
            .pesoPase(UPDATED_PESO_PASE)
            .pesoDefensa(UPDATED_PESO_DEFENSA)
            .pesoRebote(UPDATED_PESO_REBOTE)
            .pesoFisico(UPDATED_PESO_FISICO)
            .activo(UPDATED_ACTIVO);
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(updatedArquetipoJugador);

        restArquetipoJugadorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, arquetipoJugadorDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isOk());

        // Validate the ArquetipoJugador in the database
        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeUpdate);
        ArquetipoJugador testArquetipoJugador = arquetipoJugadorList.get(arquetipoJugadorList.size() - 1);
        assertThat(testArquetipoJugador.getCodigo()).isEqualTo(UPDATED_CODIGO);
        assertThat(testArquetipoJugador.getPosicion()).isEqualTo(UPDATED_POSICION);
        assertThat(testArquetipoJugador.getNombreEs()).isEqualTo(UPDATED_NOMBRE_ES);
        assertThat(testArquetipoJugador.getNombreEn()).isEqualTo(UPDATED_NOMBRE_EN);
        assertThat(testArquetipoJugador.getPesoAparicion()).isEqualTo(UPDATED_PESO_APARICION);
        assertThat(testArquetipoJugador.getAlturaMinCm()).isEqualTo(UPDATED_ALTURA_MIN_CM);
        assertThat(testArquetipoJugador.getAlturaMaxCm()).isEqualTo(UPDATED_ALTURA_MAX_CM);
        assertThat(testArquetipoJugador.getPesoMinKg()).isEqualTo(UPDATED_PESO_MIN_KG);
        assertThat(testArquetipoJugador.getPesoMaxKg()).isEqualTo(UPDATED_PESO_MAX_KG);
        assertThat(testArquetipoJugador.getPesoTiroExt()).isEqualTo(UPDATED_PESO_TIRO_EXT);
        assertThat(testArquetipoJugador.getPesoTiroInt()).isEqualTo(UPDATED_PESO_TIRO_INT);
        assertThat(testArquetipoJugador.getPesoPase()).isEqualTo(UPDATED_PESO_PASE);
        assertThat(testArquetipoJugador.getPesoDefensa()).isEqualTo(UPDATED_PESO_DEFENSA);
        assertThat(testArquetipoJugador.getPesoRebote()).isEqualTo(UPDATED_PESO_REBOTE);
        assertThat(testArquetipoJugador.getPesoFisico()).isEqualTo(UPDATED_PESO_FISICO);
        assertThat(testArquetipoJugador.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void putNonExistingArquetipoJugador() throws Exception {
        int databaseSizeBeforeUpdate = arquetipoJugadorRepository.findAll().size();
        arquetipoJugador.setId(longCount.incrementAndGet());

        // Create the ArquetipoJugador
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restArquetipoJugadorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, arquetipoJugadorDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ArquetipoJugador in the database
        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchArquetipoJugador() throws Exception {
        int databaseSizeBeforeUpdate = arquetipoJugadorRepository.findAll().size();
        arquetipoJugador.setId(longCount.incrementAndGet());

        // Create the ArquetipoJugador
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restArquetipoJugadorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ArquetipoJugador in the database
        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamArquetipoJugador() throws Exception {
        int databaseSizeBeforeUpdate = arquetipoJugadorRepository.findAll().size();
        arquetipoJugador.setId(longCount.incrementAndGet());

        // Create the ArquetipoJugador
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restArquetipoJugadorMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ArquetipoJugador in the database
        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateArquetipoJugadorWithPatch() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        int databaseSizeBeforeUpdate = arquetipoJugadorRepository.findAll().size();

        // Update the arquetipoJugador using partial update
        ArquetipoJugador partialUpdatedArquetipoJugador = new ArquetipoJugador();
        partialUpdatedArquetipoJugador.setId(arquetipoJugador.getId());

        partialUpdatedArquetipoJugador
            .nombreEs(UPDATED_NOMBRE_ES)
            .alturaMinCm(UPDATED_ALTURA_MIN_CM)
            .alturaMaxCm(UPDATED_ALTURA_MAX_CM)
            .pesoMinKg(UPDATED_PESO_MIN_KG)
            .pesoTiroExt(UPDATED_PESO_TIRO_EXT)
            .pesoDefensa(UPDATED_PESO_DEFENSA)
            .pesoRebote(UPDATED_PESO_REBOTE)
            .pesoFisico(UPDATED_PESO_FISICO);

        restArquetipoJugadorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedArquetipoJugador.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedArquetipoJugador))
            )
            .andExpect(status().isOk());

        // Validate the ArquetipoJugador in the database
        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeUpdate);
        ArquetipoJugador testArquetipoJugador = arquetipoJugadorList.get(arquetipoJugadorList.size() - 1);
        assertThat(testArquetipoJugador.getCodigo()).isEqualTo(DEFAULT_CODIGO);
        assertThat(testArquetipoJugador.getPosicion()).isEqualTo(DEFAULT_POSICION);
        assertThat(testArquetipoJugador.getNombreEs()).isEqualTo(UPDATED_NOMBRE_ES);
        assertThat(testArquetipoJugador.getNombreEn()).isEqualTo(DEFAULT_NOMBRE_EN);
        assertThat(testArquetipoJugador.getPesoAparicion()).isEqualTo(DEFAULT_PESO_APARICION);
        assertThat(testArquetipoJugador.getAlturaMinCm()).isEqualTo(UPDATED_ALTURA_MIN_CM);
        assertThat(testArquetipoJugador.getAlturaMaxCm()).isEqualTo(UPDATED_ALTURA_MAX_CM);
        assertThat(testArquetipoJugador.getPesoMinKg()).isEqualTo(UPDATED_PESO_MIN_KG);
        assertThat(testArquetipoJugador.getPesoMaxKg()).isEqualTo(DEFAULT_PESO_MAX_KG);
        assertThat(testArquetipoJugador.getPesoTiroExt()).isEqualTo(UPDATED_PESO_TIRO_EXT);
        assertThat(testArquetipoJugador.getPesoTiroInt()).isEqualTo(DEFAULT_PESO_TIRO_INT);
        assertThat(testArquetipoJugador.getPesoPase()).isEqualTo(DEFAULT_PESO_PASE);
        assertThat(testArquetipoJugador.getPesoDefensa()).isEqualTo(UPDATED_PESO_DEFENSA);
        assertThat(testArquetipoJugador.getPesoRebote()).isEqualTo(UPDATED_PESO_REBOTE);
        assertThat(testArquetipoJugador.getPesoFisico()).isEqualTo(UPDATED_PESO_FISICO);
        assertThat(testArquetipoJugador.getActivo()).isEqualTo(DEFAULT_ACTIVO);
    }

    @Test
    @Transactional
    void fullUpdateArquetipoJugadorWithPatch() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        int databaseSizeBeforeUpdate = arquetipoJugadorRepository.findAll().size();

        // Update the arquetipoJugador using partial update
        ArquetipoJugador partialUpdatedArquetipoJugador = new ArquetipoJugador();
        partialUpdatedArquetipoJugador.setId(arquetipoJugador.getId());

        partialUpdatedArquetipoJugador
            .codigo(UPDATED_CODIGO)
            .posicion(UPDATED_POSICION)
            .nombreEs(UPDATED_NOMBRE_ES)
            .nombreEn(UPDATED_NOMBRE_EN)
            .pesoAparicion(UPDATED_PESO_APARICION)
            .alturaMinCm(UPDATED_ALTURA_MIN_CM)
            .alturaMaxCm(UPDATED_ALTURA_MAX_CM)
            .pesoMinKg(UPDATED_PESO_MIN_KG)
            .pesoMaxKg(UPDATED_PESO_MAX_KG)
            .pesoTiroExt(UPDATED_PESO_TIRO_EXT)
            .pesoTiroInt(UPDATED_PESO_TIRO_INT)
            .pesoPase(UPDATED_PESO_PASE)
            .pesoDefensa(UPDATED_PESO_DEFENSA)
            .pesoRebote(UPDATED_PESO_REBOTE)
            .pesoFisico(UPDATED_PESO_FISICO)
            .activo(UPDATED_ACTIVO);

        restArquetipoJugadorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedArquetipoJugador.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedArquetipoJugador))
            )
            .andExpect(status().isOk());

        // Validate the ArquetipoJugador in the database
        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeUpdate);
        ArquetipoJugador testArquetipoJugador = arquetipoJugadorList.get(arquetipoJugadorList.size() - 1);
        assertThat(testArquetipoJugador.getCodigo()).isEqualTo(UPDATED_CODIGO);
        assertThat(testArquetipoJugador.getPosicion()).isEqualTo(UPDATED_POSICION);
        assertThat(testArquetipoJugador.getNombreEs()).isEqualTo(UPDATED_NOMBRE_ES);
        assertThat(testArquetipoJugador.getNombreEn()).isEqualTo(UPDATED_NOMBRE_EN);
        assertThat(testArquetipoJugador.getPesoAparicion()).isEqualTo(UPDATED_PESO_APARICION);
        assertThat(testArquetipoJugador.getAlturaMinCm()).isEqualTo(UPDATED_ALTURA_MIN_CM);
        assertThat(testArquetipoJugador.getAlturaMaxCm()).isEqualTo(UPDATED_ALTURA_MAX_CM);
        assertThat(testArquetipoJugador.getPesoMinKg()).isEqualTo(UPDATED_PESO_MIN_KG);
        assertThat(testArquetipoJugador.getPesoMaxKg()).isEqualTo(UPDATED_PESO_MAX_KG);
        assertThat(testArquetipoJugador.getPesoTiroExt()).isEqualTo(UPDATED_PESO_TIRO_EXT);
        assertThat(testArquetipoJugador.getPesoTiroInt()).isEqualTo(UPDATED_PESO_TIRO_INT);
        assertThat(testArquetipoJugador.getPesoPase()).isEqualTo(UPDATED_PESO_PASE);
        assertThat(testArquetipoJugador.getPesoDefensa()).isEqualTo(UPDATED_PESO_DEFENSA);
        assertThat(testArquetipoJugador.getPesoRebote()).isEqualTo(UPDATED_PESO_REBOTE);
        assertThat(testArquetipoJugador.getPesoFisico()).isEqualTo(UPDATED_PESO_FISICO);
        assertThat(testArquetipoJugador.getActivo()).isEqualTo(UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void patchNonExistingArquetipoJugador() throws Exception {
        int databaseSizeBeforeUpdate = arquetipoJugadorRepository.findAll().size();
        arquetipoJugador.setId(longCount.incrementAndGet());

        // Create the ArquetipoJugador
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restArquetipoJugadorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, arquetipoJugadorDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ArquetipoJugador in the database
        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchArquetipoJugador() throws Exception {
        int databaseSizeBeforeUpdate = arquetipoJugadorRepository.findAll().size();
        arquetipoJugador.setId(longCount.incrementAndGet());

        // Create the ArquetipoJugador
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restArquetipoJugadorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ArquetipoJugador in the database
        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamArquetipoJugador() throws Exception {
        int databaseSizeBeforeUpdate = arquetipoJugadorRepository.findAll().size();
        arquetipoJugador.setId(longCount.incrementAndGet());

        // Create the ArquetipoJugador
        ArquetipoJugadorDTO arquetipoJugadorDTO = arquetipoJugadorMapper.toDto(arquetipoJugador);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restArquetipoJugadorMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(arquetipoJugadorDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ArquetipoJugador in the database
        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteArquetipoJugador() throws Exception {
        // Initialize the database
        arquetipoJugadorRepository.saveAndFlush(arquetipoJugador);

        int databaseSizeBeforeDelete = arquetipoJugadorRepository.findAll().size();

        // Delete the arquetipoJugador
        restArquetipoJugadorMockMvc
            .perform(delete(ENTITY_API_URL_ID, arquetipoJugador.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<ArquetipoJugador> arquetipoJugadorList = arquetipoJugadorRepository.findAll();
        assertThat(arquetipoJugadorList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
