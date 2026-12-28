package es.winchodbk.cartridgegm.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import es.winchodbk.cartridgegm.IntegrationTest;
import es.winchodbk.cartridgegm.domain.PresetLiga;
import es.winchodbk.cartridgegm.repository.PresetLigaRepository;
import es.winchodbk.cartridgegm.service.dto.PresetLigaDTO;
import es.winchodbk.cartridgegm.service.mapper.PresetLigaMapper;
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
 * Integration tests for the {@link PresetLigaResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class PresetLigaResourceIT {

    private static final String DEFAULT_CODIGO = "AAAAAAAAAA";
    private static final String UPDATED_CODIGO = "BBBBBBBBBB";

    private static final String DEFAULT_NOMBRE_ES = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_ES = "BBBBBBBBBB";

    private static final String DEFAULT_NOMBRE_EN = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_EN = "BBBBBBBBBB";

    private static final Integer DEFAULT_NUM_EQUIPOS = 4;
    private static final Integer UPDATED_NUM_EQUIPOS = 5;
    private static final Integer SMALLER_NUM_EQUIPOS = 4 - 1;

    private static final Integer DEFAULT_TAMANO_PLANTILLA = 8;
    private static final Integer UPDATED_TAMANO_PLANTILLA = 9;
    private static final Integer SMALLER_TAMANO_PLANTILLA = 8 - 1;

    private static final Integer DEFAULT_LIMITE_ESTRELLAS = 20;
    private static final Integer UPDATED_LIMITE_ESTRELLAS = 21;
    private static final Integer SMALLER_LIMITE_ESTRELLAS = 20 - 1;

    private static final Integer DEFAULT_RONDAS_DRAFT = 1;
    private static final Integer UPDATED_RONDAS_DRAFT = 2;
    private static final Integer SMALLER_RONDAS_DRAFT = 1 - 1;

    private static final Integer DEFAULT_ROOKIES_EXTRA = 0;
    private static final Integer UPDATED_ROOKIES_EXTRA = 1;
    private static final Integer SMALLER_ROOKIES_EXTRA = 0 - 1;

    private static final Integer DEFAULT_MIN_JUGADORES_PLANTILLA = 5;
    private static final Integer UPDATED_MIN_JUGADORES_PLANTILLA = 6;
    private static final Integer SMALLER_MIN_JUGADORES_PLANTILLA = 5 - 1;

    private static final Integer DEFAULT_MAX_ANOS_CONTRATO = 1;
    private static final Integer UPDATED_MAX_ANOS_CONTRATO = 2;
    private static final Integer SMALLER_MAX_ANOS_CONTRATO = 1 - 1;

    private static final Integer DEFAULT_DIAS_MERCADO = 1;
    private static final Integer UPDATED_DIAS_MERCADO = 2;
    private static final Integer SMALLER_DIAS_MERCADO = 1 - 1;

    private static final String DEFAULT_NOMBRE_COPA_ES = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_COPA_ES = "BBBBBBBBBB";

    private static final String DEFAULT_NOMBRE_COPA_EN = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_COPA_EN = "BBBBBBBBBB";

    private static final Integer DEFAULT_PLAZAS_COPA = 2;
    private static final Integer UPDATED_PLAZAS_COPA = 4;
    private static final Integer SMALLER_PLAZAS_COPA = 2 - 1;

    private static final Integer DEFAULT_PLAZAS_PLAYOFFS = 2;
    private static final Integer UPDATED_PLAZAS_PLAYOFFS = 4;
    private static final Integer SMALLER_PLAZAS_PLAYOFFS = 2 - 1;

    private static final Integer DEFAULT_MEJOR_DE_PLAYOFFS = 1;
    private static final Integer UPDATED_MEJOR_DE_PLAYOFFS = 3;
    private static final Integer SMALLER_MEJOR_DE_PLAYOFFS = 1 - 1;

    private static final Integer DEFAULT_AJUSTE_NIVEL_JUGADORES = -20;
    private static final Integer UPDATED_AJUSTE_NIVEL_JUGADORES = -19;
    private static final Integer SMALLER_AJUSTE_NIVEL_JUGADORES = -20 - 1;

    private static final Integer DEFAULT_AJUSTE_NIVEL_ROOKIES = -20;
    private static final Integer UPDATED_AJUSTE_NIVEL_ROOKIES = -19;
    private static final Integer SMALLER_AJUSTE_NIVEL_ROOKIES = -20 - 1;

    private static final Integer DEFAULT_MEDIA_PRIMERA_ESTRELLA = 50;
    private static final Integer UPDATED_MEDIA_PRIMERA_ESTRELLA = 51;
    private static final Integer SMALLER_MEDIA_PRIMERA_ESTRELLA = 50 - 1;

    private static final Integer DEFAULT_MEDIA_POR_ESTRELLA = 1;
    private static final Integer UPDATED_MEDIA_POR_ESTRELLA = 2;
    private static final Integer SMALLER_MEDIA_POR_ESTRELLA = 1 - 1;

    private static final Integer DEFAULT_EDAD_FIN_PROGRESION = 18;
    private static final Integer UPDATED_EDAD_FIN_PROGRESION = 19;
    private static final Integer SMALLER_EDAD_FIN_PROGRESION = 18 - 1;

    private static final Integer DEFAULT_EDAD_INICIO_DECLIVE = 20;
    private static final Integer UPDATED_EDAD_INICIO_DECLIVE = 21;
    private static final Integer SMALLER_EDAD_INICIO_DECLIVE = 20 - 1;

    private static final Integer DEFAULT_EDAD_MIN_RETIRO = 25;
    private static final Integer UPDATED_EDAD_MIN_RETIRO = 26;
    private static final Integer SMALLER_EDAD_MIN_RETIRO = 25 - 1;

    private static final Double DEFAULT_FACTOR_RETIRO = 0D;
    private static final Double UPDATED_FACTOR_RETIRO = 1D;
    private static final Double SMALLER_FACTOR_RETIRO = 0D - 1D;

    private static final Double DEFAULT_EXPONENTE_ANOTACION = 1D;
    private static final Double UPDATED_EXPONENTE_ANOTACION = 2D;
    private static final Double SMALLER_EXPONENTE_ANOTACION = 1D - 1D;

    private static final Boolean DEFAULT_ES_DEFECTO = false;
    private static final Boolean UPDATED_ES_DEFECTO = true;

    private static final String ENTITY_API_URL = "/api/preset-ligas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private PresetLigaRepository presetLigaRepository;

    @Autowired
    private PresetLigaMapper presetLigaMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPresetLigaMockMvc;

    private PresetLiga presetLiga;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PresetLiga createEntity(EntityManager em) {
        PresetLiga presetLiga = new PresetLiga()
            .codigo(DEFAULT_CODIGO)
            .nombreEs(DEFAULT_NOMBRE_ES)
            .nombreEn(DEFAULT_NOMBRE_EN)
            .numEquipos(DEFAULT_NUM_EQUIPOS)
            .tamanoPlantilla(DEFAULT_TAMANO_PLANTILLA)
            .limiteEstrellas(DEFAULT_LIMITE_ESTRELLAS)
            .rondasDraft(DEFAULT_RONDAS_DRAFT)
            .rookiesExtra(DEFAULT_ROOKIES_EXTRA)
            .minJugadoresPlantilla(DEFAULT_MIN_JUGADORES_PLANTILLA)
            .maxAnosContrato(DEFAULT_MAX_ANOS_CONTRATO)
            .diasMercado(DEFAULT_DIAS_MERCADO)
            .nombreCopaEs(DEFAULT_NOMBRE_COPA_ES)
            .nombreCopaEn(DEFAULT_NOMBRE_COPA_EN)
            .plazasCopa(DEFAULT_PLAZAS_COPA)
            .plazasPlayoffs(DEFAULT_PLAZAS_PLAYOFFS)
            .mejorDePlayoffs(DEFAULT_MEJOR_DE_PLAYOFFS)
            .ajusteNivelJugadores(DEFAULT_AJUSTE_NIVEL_JUGADORES)
            .ajusteNivelRookies(DEFAULT_AJUSTE_NIVEL_ROOKIES)
            .mediaPrimeraEstrella(DEFAULT_MEDIA_PRIMERA_ESTRELLA)
            .mediaPorEstrella(DEFAULT_MEDIA_POR_ESTRELLA)
            .edadFinProgresion(DEFAULT_EDAD_FIN_PROGRESION)
            .edadInicioDeclive(DEFAULT_EDAD_INICIO_DECLIVE)
            .edadMinRetiro(DEFAULT_EDAD_MIN_RETIRO)
            .factorRetiro(DEFAULT_FACTOR_RETIRO)
            .exponenteAnotacion(DEFAULT_EXPONENTE_ANOTACION)
            .esDefecto(DEFAULT_ES_DEFECTO);
        return presetLiga;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PresetLiga createUpdatedEntity(EntityManager em) {
        PresetLiga presetLiga = new PresetLiga()
            .codigo(UPDATED_CODIGO)
            .nombreEs(UPDATED_NOMBRE_ES)
            .nombreEn(UPDATED_NOMBRE_EN)
            .numEquipos(UPDATED_NUM_EQUIPOS)
            .tamanoPlantilla(UPDATED_TAMANO_PLANTILLA)
            .limiteEstrellas(UPDATED_LIMITE_ESTRELLAS)
            .rondasDraft(UPDATED_RONDAS_DRAFT)
            .rookiesExtra(UPDATED_ROOKIES_EXTRA)
            .minJugadoresPlantilla(UPDATED_MIN_JUGADORES_PLANTILLA)
            .maxAnosContrato(UPDATED_MAX_ANOS_CONTRATO)
            .diasMercado(UPDATED_DIAS_MERCADO)
            .nombreCopaEs(UPDATED_NOMBRE_COPA_ES)
            .nombreCopaEn(UPDATED_NOMBRE_COPA_EN)
            .plazasCopa(UPDATED_PLAZAS_COPA)
            .plazasPlayoffs(UPDATED_PLAZAS_PLAYOFFS)
            .mejorDePlayoffs(UPDATED_MEJOR_DE_PLAYOFFS)
            .ajusteNivelJugadores(UPDATED_AJUSTE_NIVEL_JUGADORES)
            .ajusteNivelRookies(UPDATED_AJUSTE_NIVEL_ROOKIES)
            .mediaPrimeraEstrella(UPDATED_MEDIA_PRIMERA_ESTRELLA)
            .mediaPorEstrella(UPDATED_MEDIA_POR_ESTRELLA)
            .edadFinProgresion(UPDATED_EDAD_FIN_PROGRESION)
            .edadInicioDeclive(UPDATED_EDAD_INICIO_DECLIVE)
            .edadMinRetiro(UPDATED_EDAD_MIN_RETIRO)
            .factorRetiro(UPDATED_FACTOR_RETIRO)
            .exponenteAnotacion(UPDATED_EXPONENTE_ANOTACION)
            .esDefecto(UPDATED_ES_DEFECTO);
        return presetLiga;
    }

    @BeforeEach
    public void initTest() {
        presetLiga = createEntity(em);
    }

    @Test
    @Transactional
    void createPresetLiga() throws Exception {
        int databaseSizeBeforeCreate = presetLigaRepository.findAll().size();
        // Create the PresetLiga
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);
        restPresetLigaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(presetLigaDTO)))
            .andExpect(status().isCreated());

        // Validate the PresetLiga in the database
        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeCreate + 1);
        PresetLiga testPresetLiga = presetLigaList.get(presetLigaList.size() - 1);
        assertThat(testPresetLiga.getCodigo()).isEqualTo(DEFAULT_CODIGO);
        assertThat(testPresetLiga.getNombreEs()).isEqualTo(DEFAULT_NOMBRE_ES);
        assertThat(testPresetLiga.getNombreEn()).isEqualTo(DEFAULT_NOMBRE_EN);
        assertThat(testPresetLiga.getNumEquipos()).isEqualTo(DEFAULT_NUM_EQUIPOS);
        assertThat(testPresetLiga.getTamanoPlantilla()).isEqualTo(DEFAULT_TAMANO_PLANTILLA);
        assertThat(testPresetLiga.getLimiteEstrellas()).isEqualTo(DEFAULT_LIMITE_ESTRELLAS);
        assertThat(testPresetLiga.getRondasDraft()).isEqualTo(DEFAULT_RONDAS_DRAFT);
        assertThat(testPresetLiga.getRookiesExtra()).isEqualTo(DEFAULT_ROOKIES_EXTRA);
        assertThat(testPresetLiga.getMinJugadoresPlantilla()).isEqualTo(DEFAULT_MIN_JUGADORES_PLANTILLA);
        assertThat(testPresetLiga.getMaxAnosContrato()).isEqualTo(DEFAULT_MAX_ANOS_CONTRATO);
        assertThat(testPresetLiga.getDiasMercado()).isEqualTo(DEFAULT_DIAS_MERCADO);
        assertThat(testPresetLiga.getNombreCopaEs()).isEqualTo(DEFAULT_NOMBRE_COPA_ES);
        assertThat(testPresetLiga.getNombreCopaEn()).isEqualTo(DEFAULT_NOMBRE_COPA_EN);
        assertThat(testPresetLiga.getPlazasCopa()).isEqualTo(DEFAULT_PLAZAS_COPA);
        assertThat(testPresetLiga.getPlazasPlayoffs()).isEqualTo(DEFAULT_PLAZAS_PLAYOFFS);
        assertThat(testPresetLiga.getMejorDePlayoffs()).isEqualTo(DEFAULT_MEJOR_DE_PLAYOFFS);
        assertThat(testPresetLiga.getAjusteNivelJugadores()).isEqualTo(DEFAULT_AJUSTE_NIVEL_JUGADORES);
        assertThat(testPresetLiga.getAjusteNivelRookies()).isEqualTo(DEFAULT_AJUSTE_NIVEL_ROOKIES);
        assertThat(testPresetLiga.getMediaPrimeraEstrella()).isEqualTo(DEFAULT_MEDIA_PRIMERA_ESTRELLA);
        assertThat(testPresetLiga.getMediaPorEstrella()).isEqualTo(DEFAULT_MEDIA_POR_ESTRELLA);
        assertThat(testPresetLiga.getEdadFinProgresion()).isEqualTo(DEFAULT_EDAD_FIN_PROGRESION);
        assertThat(testPresetLiga.getEdadInicioDeclive()).isEqualTo(DEFAULT_EDAD_INICIO_DECLIVE);
        assertThat(testPresetLiga.getEdadMinRetiro()).isEqualTo(DEFAULT_EDAD_MIN_RETIRO);
        assertThat(testPresetLiga.getFactorRetiro()).isEqualTo(DEFAULT_FACTOR_RETIRO);
        assertThat(testPresetLiga.getExponenteAnotacion()).isEqualTo(DEFAULT_EXPONENTE_ANOTACION);
        assertThat(testPresetLiga.getEsDefecto()).isEqualTo(DEFAULT_ES_DEFECTO);
    }

    @Test
    @Transactional
    void createPresetLigaWithExistingId() throws Exception {
        // Create the PresetLiga with an existing ID
        presetLiga.setId(1L);
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        int databaseSizeBeforeCreate = presetLigaRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPresetLigaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(presetLigaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PresetLiga in the database
        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodigoIsRequired() throws Exception {
        int databaseSizeBeforeTest = presetLigaRepository.findAll().size();
        // set the field null
        presetLiga.setCodigo(null);

        // Create the PresetLiga, which fails.
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        restPresetLigaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(presetLigaDTO)))
            .andExpect(status().isBadRequest());

        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNombreEsIsRequired() throws Exception {
        int databaseSizeBeforeTest = presetLigaRepository.findAll().size();
        // set the field null
        presetLiga.setNombreEs(null);

        // Create the PresetLiga, which fails.
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        restPresetLigaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(presetLigaDTO)))
            .andExpect(status().isBadRequest());

        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNombreEnIsRequired() throws Exception {
        int databaseSizeBeforeTest = presetLigaRepository.findAll().size();
        // set the field null
        presetLiga.setNombreEn(null);

        // Create the PresetLiga, which fails.
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        restPresetLigaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(presetLigaDTO)))
            .andExpect(status().isBadRequest());

        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNumEquiposIsRequired() throws Exception {
        int databaseSizeBeforeTest = presetLigaRepository.findAll().size();
        // set the field null
        presetLiga.setNumEquipos(null);

        // Create the PresetLiga, which fails.
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        restPresetLigaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(presetLigaDTO)))
            .andExpect(status().isBadRequest());

        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTamanoPlantillaIsRequired() throws Exception {
        int databaseSizeBeforeTest = presetLigaRepository.findAll().size();
        // set the field null
        presetLiga.setTamanoPlantilla(null);

        // Create the PresetLiga, which fails.
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        restPresetLigaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(presetLigaDTO)))
            .andExpect(status().isBadRequest());

        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLimiteEstrellasIsRequired() throws Exception {
        int databaseSizeBeforeTest = presetLigaRepository.findAll().size();
        // set the field null
        presetLiga.setLimiteEstrellas(null);

        // Create the PresetLiga, which fails.
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        restPresetLigaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(presetLigaDTO)))
            .andExpect(status().isBadRequest());

        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRondasDraftIsRequired() throws Exception {
        int databaseSizeBeforeTest = presetLigaRepository.findAll().size();
        // set the field null
        presetLiga.setRondasDraft(null);

        // Create the PresetLiga, which fails.
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        restPresetLigaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(presetLigaDTO)))
            .andExpect(status().isBadRequest());

        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllPresetLigas() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList
        restPresetLigaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(presetLiga.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigo").value(hasItem(DEFAULT_CODIGO)))
            .andExpect(jsonPath("$.[*].nombreEs").value(hasItem(DEFAULT_NOMBRE_ES)))
            .andExpect(jsonPath("$.[*].nombreEn").value(hasItem(DEFAULT_NOMBRE_EN)))
            .andExpect(jsonPath("$.[*].numEquipos").value(hasItem(DEFAULT_NUM_EQUIPOS)))
            .andExpect(jsonPath("$.[*].tamanoPlantilla").value(hasItem(DEFAULT_TAMANO_PLANTILLA)))
            .andExpect(jsonPath("$.[*].limiteEstrellas").value(hasItem(DEFAULT_LIMITE_ESTRELLAS)))
            .andExpect(jsonPath("$.[*].rondasDraft").value(hasItem(DEFAULT_RONDAS_DRAFT)))
            .andExpect(jsonPath("$.[*].rookiesExtra").value(hasItem(DEFAULT_ROOKIES_EXTRA)))
            .andExpect(jsonPath("$.[*].minJugadoresPlantilla").value(hasItem(DEFAULT_MIN_JUGADORES_PLANTILLA)))
            .andExpect(jsonPath("$.[*].maxAnosContrato").value(hasItem(DEFAULT_MAX_ANOS_CONTRATO)))
            .andExpect(jsonPath("$.[*].diasMercado").value(hasItem(DEFAULT_DIAS_MERCADO)))
            .andExpect(jsonPath("$.[*].nombreCopaEs").value(hasItem(DEFAULT_NOMBRE_COPA_ES)))
            .andExpect(jsonPath("$.[*].nombreCopaEn").value(hasItem(DEFAULT_NOMBRE_COPA_EN)))
            .andExpect(jsonPath("$.[*].plazasCopa").value(hasItem(DEFAULT_PLAZAS_COPA)))
            .andExpect(jsonPath("$.[*].plazasPlayoffs").value(hasItem(DEFAULT_PLAZAS_PLAYOFFS)))
            .andExpect(jsonPath("$.[*].mejorDePlayoffs").value(hasItem(DEFAULT_MEJOR_DE_PLAYOFFS)))
            .andExpect(jsonPath("$.[*].ajusteNivelJugadores").value(hasItem(DEFAULT_AJUSTE_NIVEL_JUGADORES)))
            .andExpect(jsonPath("$.[*].ajusteNivelRookies").value(hasItem(DEFAULT_AJUSTE_NIVEL_ROOKIES)))
            .andExpect(jsonPath("$.[*].mediaPrimeraEstrella").value(hasItem(DEFAULT_MEDIA_PRIMERA_ESTRELLA)))
            .andExpect(jsonPath("$.[*].mediaPorEstrella").value(hasItem(DEFAULT_MEDIA_POR_ESTRELLA)))
            .andExpect(jsonPath("$.[*].edadFinProgresion").value(hasItem(DEFAULT_EDAD_FIN_PROGRESION)))
            .andExpect(jsonPath("$.[*].edadInicioDeclive").value(hasItem(DEFAULT_EDAD_INICIO_DECLIVE)))
            .andExpect(jsonPath("$.[*].edadMinRetiro").value(hasItem(DEFAULT_EDAD_MIN_RETIRO)))
            .andExpect(jsonPath("$.[*].factorRetiro").value(hasItem(DEFAULT_FACTOR_RETIRO.doubleValue())))
            .andExpect(jsonPath("$.[*].exponenteAnotacion").value(hasItem(DEFAULT_EXPONENTE_ANOTACION.doubleValue())))
            .andExpect(jsonPath("$.[*].esDefecto").value(hasItem(DEFAULT_ES_DEFECTO.booleanValue())));
    }

    @Test
    @Transactional
    void getPresetLiga() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get the presetLiga
        restPresetLigaMockMvc
            .perform(get(ENTITY_API_URL_ID, presetLiga.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(presetLiga.getId().intValue()))
            .andExpect(jsonPath("$.codigo").value(DEFAULT_CODIGO))
            .andExpect(jsonPath("$.nombreEs").value(DEFAULT_NOMBRE_ES))
            .andExpect(jsonPath("$.nombreEn").value(DEFAULT_NOMBRE_EN))
            .andExpect(jsonPath("$.numEquipos").value(DEFAULT_NUM_EQUIPOS))
            .andExpect(jsonPath("$.tamanoPlantilla").value(DEFAULT_TAMANO_PLANTILLA))
            .andExpect(jsonPath("$.limiteEstrellas").value(DEFAULT_LIMITE_ESTRELLAS))
            .andExpect(jsonPath("$.rondasDraft").value(DEFAULT_RONDAS_DRAFT))
            .andExpect(jsonPath("$.rookiesExtra").value(DEFAULT_ROOKIES_EXTRA))
            .andExpect(jsonPath("$.minJugadoresPlantilla").value(DEFAULT_MIN_JUGADORES_PLANTILLA))
            .andExpect(jsonPath("$.maxAnosContrato").value(DEFAULT_MAX_ANOS_CONTRATO))
            .andExpect(jsonPath("$.diasMercado").value(DEFAULT_DIAS_MERCADO))
            .andExpect(jsonPath("$.nombreCopaEs").value(DEFAULT_NOMBRE_COPA_ES))
            .andExpect(jsonPath("$.nombreCopaEn").value(DEFAULT_NOMBRE_COPA_EN))
            .andExpect(jsonPath("$.plazasCopa").value(DEFAULT_PLAZAS_COPA))
            .andExpect(jsonPath("$.plazasPlayoffs").value(DEFAULT_PLAZAS_PLAYOFFS))
            .andExpect(jsonPath("$.mejorDePlayoffs").value(DEFAULT_MEJOR_DE_PLAYOFFS))
            .andExpect(jsonPath("$.ajusteNivelJugadores").value(DEFAULT_AJUSTE_NIVEL_JUGADORES))
            .andExpect(jsonPath("$.ajusteNivelRookies").value(DEFAULT_AJUSTE_NIVEL_ROOKIES))
            .andExpect(jsonPath("$.mediaPrimeraEstrella").value(DEFAULT_MEDIA_PRIMERA_ESTRELLA))
            .andExpect(jsonPath("$.mediaPorEstrella").value(DEFAULT_MEDIA_POR_ESTRELLA))
            .andExpect(jsonPath("$.edadFinProgresion").value(DEFAULT_EDAD_FIN_PROGRESION))
            .andExpect(jsonPath("$.edadInicioDeclive").value(DEFAULT_EDAD_INICIO_DECLIVE))
            .andExpect(jsonPath("$.edadMinRetiro").value(DEFAULT_EDAD_MIN_RETIRO))
            .andExpect(jsonPath("$.factorRetiro").value(DEFAULT_FACTOR_RETIRO.doubleValue()))
            .andExpect(jsonPath("$.exponenteAnotacion").value(DEFAULT_EXPONENTE_ANOTACION.doubleValue()))
            .andExpect(jsonPath("$.esDefecto").value(DEFAULT_ES_DEFECTO.booleanValue()));
    }

    @Test
    @Transactional
    void getPresetLigasByIdFiltering() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        Long id = presetLiga.getId();

        defaultPresetLigaShouldBeFound("id.equals=" + id);
        defaultPresetLigaShouldNotBeFound("id.notEquals=" + id);

        defaultPresetLigaShouldBeFound("id.greaterThanOrEqual=" + id);
        defaultPresetLigaShouldNotBeFound("id.greaterThan=" + id);

        defaultPresetLigaShouldBeFound("id.lessThanOrEqual=" + id);
        defaultPresetLigaShouldNotBeFound("id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPresetLigasByCodigoIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where codigo equals to DEFAULT_CODIGO
        defaultPresetLigaShouldBeFound("codigo.equals=" + DEFAULT_CODIGO);

        // Get all the presetLigaList where codigo equals to UPDATED_CODIGO
        defaultPresetLigaShouldNotBeFound("codigo.equals=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByCodigoIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where codigo in DEFAULT_CODIGO or UPDATED_CODIGO
        defaultPresetLigaShouldBeFound("codigo.in=" + DEFAULT_CODIGO + "," + UPDATED_CODIGO);

        // Get all the presetLigaList where codigo equals to UPDATED_CODIGO
        defaultPresetLigaShouldNotBeFound("codigo.in=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByCodigoIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where codigo is not null
        defaultPresetLigaShouldBeFound("codigo.specified=true");

        // Get all the presetLigaList where codigo is null
        defaultPresetLigaShouldNotBeFound("codigo.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByCodigoContainsSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where codigo contains DEFAULT_CODIGO
        defaultPresetLigaShouldBeFound("codigo.contains=" + DEFAULT_CODIGO);

        // Get all the presetLigaList where codigo contains UPDATED_CODIGO
        defaultPresetLigaShouldNotBeFound("codigo.contains=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByCodigoNotContainsSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where codigo does not contain DEFAULT_CODIGO
        defaultPresetLigaShouldNotBeFound("codigo.doesNotContain=" + DEFAULT_CODIGO);

        // Get all the presetLigaList where codigo does not contain UPDATED_CODIGO
        defaultPresetLigaShouldBeFound("codigo.doesNotContain=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreEsIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreEs equals to DEFAULT_NOMBRE_ES
        defaultPresetLigaShouldBeFound("nombreEs.equals=" + DEFAULT_NOMBRE_ES);

        // Get all the presetLigaList where nombreEs equals to UPDATED_NOMBRE_ES
        defaultPresetLigaShouldNotBeFound("nombreEs.equals=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreEsIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreEs in DEFAULT_NOMBRE_ES or UPDATED_NOMBRE_ES
        defaultPresetLigaShouldBeFound("nombreEs.in=" + DEFAULT_NOMBRE_ES + "," + UPDATED_NOMBRE_ES);

        // Get all the presetLigaList where nombreEs equals to UPDATED_NOMBRE_ES
        defaultPresetLigaShouldNotBeFound("nombreEs.in=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreEsIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreEs is not null
        defaultPresetLigaShouldBeFound("nombreEs.specified=true");

        // Get all the presetLigaList where nombreEs is null
        defaultPresetLigaShouldNotBeFound("nombreEs.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreEsContainsSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreEs contains DEFAULT_NOMBRE_ES
        defaultPresetLigaShouldBeFound("nombreEs.contains=" + DEFAULT_NOMBRE_ES);

        // Get all the presetLigaList where nombreEs contains UPDATED_NOMBRE_ES
        defaultPresetLigaShouldNotBeFound("nombreEs.contains=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreEsNotContainsSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreEs does not contain DEFAULT_NOMBRE_ES
        defaultPresetLigaShouldNotBeFound("nombreEs.doesNotContain=" + DEFAULT_NOMBRE_ES);

        // Get all the presetLigaList where nombreEs does not contain UPDATED_NOMBRE_ES
        defaultPresetLigaShouldBeFound("nombreEs.doesNotContain=" + UPDATED_NOMBRE_ES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreEnIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreEn equals to DEFAULT_NOMBRE_EN
        defaultPresetLigaShouldBeFound("nombreEn.equals=" + DEFAULT_NOMBRE_EN);

        // Get all the presetLigaList where nombreEn equals to UPDATED_NOMBRE_EN
        defaultPresetLigaShouldNotBeFound("nombreEn.equals=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreEnIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreEn in DEFAULT_NOMBRE_EN or UPDATED_NOMBRE_EN
        defaultPresetLigaShouldBeFound("nombreEn.in=" + DEFAULT_NOMBRE_EN + "," + UPDATED_NOMBRE_EN);

        // Get all the presetLigaList where nombreEn equals to UPDATED_NOMBRE_EN
        defaultPresetLigaShouldNotBeFound("nombreEn.in=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreEnIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreEn is not null
        defaultPresetLigaShouldBeFound("nombreEn.specified=true");

        // Get all the presetLigaList where nombreEn is null
        defaultPresetLigaShouldNotBeFound("nombreEn.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreEnContainsSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreEn contains DEFAULT_NOMBRE_EN
        defaultPresetLigaShouldBeFound("nombreEn.contains=" + DEFAULT_NOMBRE_EN);

        // Get all the presetLigaList where nombreEn contains UPDATED_NOMBRE_EN
        defaultPresetLigaShouldNotBeFound("nombreEn.contains=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreEnNotContainsSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreEn does not contain DEFAULT_NOMBRE_EN
        defaultPresetLigaShouldNotBeFound("nombreEn.doesNotContain=" + DEFAULT_NOMBRE_EN);

        // Get all the presetLigaList where nombreEn does not contain UPDATED_NOMBRE_EN
        defaultPresetLigaShouldBeFound("nombreEn.doesNotContain=" + UPDATED_NOMBRE_EN);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNumEquiposIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where numEquipos equals to DEFAULT_NUM_EQUIPOS
        defaultPresetLigaShouldBeFound("numEquipos.equals=" + DEFAULT_NUM_EQUIPOS);

        // Get all the presetLigaList where numEquipos equals to UPDATED_NUM_EQUIPOS
        defaultPresetLigaShouldNotBeFound("numEquipos.equals=" + UPDATED_NUM_EQUIPOS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNumEquiposIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where numEquipos in DEFAULT_NUM_EQUIPOS or UPDATED_NUM_EQUIPOS
        defaultPresetLigaShouldBeFound("numEquipos.in=" + DEFAULT_NUM_EQUIPOS + "," + UPDATED_NUM_EQUIPOS);

        // Get all the presetLigaList where numEquipos equals to UPDATED_NUM_EQUIPOS
        defaultPresetLigaShouldNotBeFound("numEquipos.in=" + UPDATED_NUM_EQUIPOS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNumEquiposIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where numEquipos is not null
        defaultPresetLigaShouldBeFound("numEquipos.specified=true");

        // Get all the presetLigaList where numEquipos is null
        defaultPresetLigaShouldNotBeFound("numEquipos.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByNumEquiposIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where numEquipos is greater than or equal to DEFAULT_NUM_EQUIPOS
        defaultPresetLigaShouldBeFound("numEquipos.greaterThanOrEqual=" + DEFAULT_NUM_EQUIPOS);

        // Get all the presetLigaList where numEquipos is greater than or equal to (DEFAULT_NUM_EQUIPOS + 1)
        defaultPresetLigaShouldNotBeFound("numEquipos.greaterThanOrEqual=" + (DEFAULT_NUM_EQUIPOS + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByNumEquiposIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where numEquipos is less than or equal to DEFAULT_NUM_EQUIPOS
        defaultPresetLigaShouldBeFound("numEquipos.lessThanOrEqual=" + DEFAULT_NUM_EQUIPOS);

        // Get all the presetLigaList where numEquipos is less than or equal to SMALLER_NUM_EQUIPOS
        defaultPresetLigaShouldNotBeFound("numEquipos.lessThanOrEqual=" + SMALLER_NUM_EQUIPOS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNumEquiposIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where numEquipos is less than DEFAULT_NUM_EQUIPOS
        defaultPresetLigaShouldNotBeFound("numEquipos.lessThan=" + DEFAULT_NUM_EQUIPOS);

        // Get all the presetLigaList where numEquipos is less than (DEFAULT_NUM_EQUIPOS + 1)
        defaultPresetLigaShouldBeFound("numEquipos.lessThan=" + (DEFAULT_NUM_EQUIPOS + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByNumEquiposIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where numEquipos is greater than DEFAULT_NUM_EQUIPOS
        defaultPresetLigaShouldNotBeFound("numEquipos.greaterThan=" + DEFAULT_NUM_EQUIPOS);

        // Get all the presetLigaList where numEquipos is greater than SMALLER_NUM_EQUIPOS
        defaultPresetLigaShouldBeFound("numEquipos.greaterThan=" + SMALLER_NUM_EQUIPOS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByTamanoPlantillaIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where tamanoPlantilla equals to DEFAULT_TAMANO_PLANTILLA
        defaultPresetLigaShouldBeFound("tamanoPlantilla.equals=" + DEFAULT_TAMANO_PLANTILLA);

        // Get all the presetLigaList where tamanoPlantilla equals to UPDATED_TAMANO_PLANTILLA
        defaultPresetLigaShouldNotBeFound("tamanoPlantilla.equals=" + UPDATED_TAMANO_PLANTILLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByTamanoPlantillaIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where tamanoPlantilla in DEFAULT_TAMANO_PLANTILLA or UPDATED_TAMANO_PLANTILLA
        defaultPresetLigaShouldBeFound("tamanoPlantilla.in=" + DEFAULT_TAMANO_PLANTILLA + "," + UPDATED_TAMANO_PLANTILLA);

        // Get all the presetLigaList where tamanoPlantilla equals to UPDATED_TAMANO_PLANTILLA
        defaultPresetLigaShouldNotBeFound("tamanoPlantilla.in=" + UPDATED_TAMANO_PLANTILLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByTamanoPlantillaIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where tamanoPlantilla is not null
        defaultPresetLigaShouldBeFound("tamanoPlantilla.specified=true");

        // Get all the presetLigaList where tamanoPlantilla is null
        defaultPresetLigaShouldNotBeFound("tamanoPlantilla.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByTamanoPlantillaIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where tamanoPlantilla is greater than or equal to DEFAULT_TAMANO_PLANTILLA
        defaultPresetLigaShouldBeFound("tamanoPlantilla.greaterThanOrEqual=" + DEFAULT_TAMANO_PLANTILLA);

        // Get all the presetLigaList where tamanoPlantilla is greater than or equal to (DEFAULT_TAMANO_PLANTILLA + 1)
        defaultPresetLigaShouldNotBeFound("tamanoPlantilla.greaterThanOrEqual=" + (DEFAULT_TAMANO_PLANTILLA + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByTamanoPlantillaIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where tamanoPlantilla is less than or equal to DEFAULT_TAMANO_PLANTILLA
        defaultPresetLigaShouldBeFound("tamanoPlantilla.lessThanOrEqual=" + DEFAULT_TAMANO_PLANTILLA);

        // Get all the presetLigaList where tamanoPlantilla is less than or equal to SMALLER_TAMANO_PLANTILLA
        defaultPresetLigaShouldNotBeFound("tamanoPlantilla.lessThanOrEqual=" + SMALLER_TAMANO_PLANTILLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByTamanoPlantillaIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where tamanoPlantilla is less than DEFAULT_TAMANO_PLANTILLA
        defaultPresetLigaShouldNotBeFound("tamanoPlantilla.lessThan=" + DEFAULT_TAMANO_PLANTILLA);

        // Get all the presetLigaList where tamanoPlantilla is less than (DEFAULT_TAMANO_PLANTILLA + 1)
        defaultPresetLigaShouldBeFound("tamanoPlantilla.lessThan=" + (DEFAULT_TAMANO_PLANTILLA + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByTamanoPlantillaIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where tamanoPlantilla is greater than DEFAULT_TAMANO_PLANTILLA
        defaultPresetLigaShouldNotBeFound("tamanoPlantilla.greaterThan=" + DEFAULT_TAMANO_PLANTILLA);

        // Get all the presetLigaList where tamanoPlantilla is greater than SMALLER_TAMANO_PLANTILLA
        defaultPresetLigaShouldBeFound("tamanoPlantilla.greaterThan=" + SMALLER_TAMANO_PLANTILLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByLimiteEstrellasIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where limiteEstrellas equals to DEFAULT_LIMITE_ESTRELLAS
        defaultPresetLigaShouldBeFound("limiteEstrellas.equals=" + DEFAULT_LIMITE_ESTRELLAS);

        // Get all the presetLigaList where limiteEstrellas equals to UPDATED_LIMITE_ESTRELLAS
        defaultPresetLigaShouldNotBeFound("limiteEstrellas.equals=" + UPDATED_LIMITE_ESTRELLAS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByLimiteEstrellasIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where limiteEstrellas in DEFAULT_LIMITE_ESTRELLAS or UPDATED_LIMITE_ESTRELLAS
        defaultPresetLigaShouldBeFound("limiteEstrellas.in=" + DEFAULT_LIMITE_ESTRELLAS + "," + UPDATED_LIMITE_ESTRELLAS);

        // Get all the presetLigaList where limiteEstrellas equals to UPDATED_LIMITE_ESTRELLAS
        defaultPresetLigaShouldNotBeFound("limiteEstrellas.in=" + UPDATED_LIMITE_ESTRELLAS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByLimiteEstrellasIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where limiteEstrellas is not null
        defaultPresetLigaShouldBeFound("limiteEstrellas.specified=true");

        // Get all the presetLigaList where limiteEstrellas is null
        defaultPresetLigaShouldNotBeFound("limiteEstrellas.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByLimiteEstrellasIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where limiteEstrellas is greater than or equal to DEFAULT_LIMITE_ESTRELLAS
        defaultPresetLigaShouldBeFound("limiteEstrellas.greaterThanOrEqual=" + DEFAULT_LIMITE_ESTRELLAS);

        // Get all the presetLigaList where limiteEstrellas is greater than or equal to (DEFAULT_LIMITE_ESTRELLAS + 1)
        defaultPresetLigaShouldNotBeFound("limiteEstrellas.greaterThanOrEqual=" + (DEFAULT_LIMITE_ESTRELLAS + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByLimiteEstrellasIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where limiteEstrellas is less than or equal to DEFAULT_LIMITE_ESTRELLAS
        defaultPresetLigaShouldBeFound("limiteEstrellas.lessThanOrEqual=" + DEFAULT_LIMITE_ESTRELLAS);

        // Get all the presetLigaList where limiteEstrellas is less than or equal to SMALLER_LIMITE_ESTRELLAS
        defaultPresetLigaShouldNotBeFound("limiteEstrellas.lessThanOrEqual=" + SMALLER_LIMITE_ESTRELLAS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByLimiteEstrellasIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where limiteEstrellas is less than DEFAULT_LIMITE_ESTRELLAS
        defaultPresetLigaShouldNotBeFound("limiteEstrellas.lessThan=" + DEFAULT_LIMITE_ESTRELLAS);

        // Get all the presetLigaList where limiteEstrellas is less than (DEFAULT_LIMITE_ESTRELLAS + 1)
        defaultPresetLigaShouldBeFound("limiteEstrellas.lessThan=" + (DEFAULT_LIMITE_ESTRELLAS + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByLimiteEstrellasIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where limiteEstrellas is greater than DEFAULT_LIMITE_ESTRELLAS
        defaultPresetLigaShouldNotBeFound("limiteEstrellas.greaterThan=" + DEFAULT_LIMITE_ESTRELLAS);

        // Get all the presetLigaList where limiteEstrellas is greater than SMALLER_LIMITE_ESTRELLAS
        defaultPresetLigaShouldBeFound("limiteEstrellas.greaterThan=" + SMALLER_LIMITE_ESTRELLAS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByRondasDraftIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rondasDraft equals to DEFAULT_RONDAS_DRAFT
        defaultPresetLigaShouldBeFound("rondasDraft.equals=" + DEFAULT_RONDAS_DRAFT);

        // Get all the presetLigaList where rondasDraft equals to UPDATED_RONDAS_DRAFT
        defaultPresetLigaShouldNotBeFound("rondasDraft.equals=" + UPDATED_RONDAS_DRAFT);
    }

    @Test
    @Transactional
    void getAllPresetLigasByRondasDraftIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rondasDraft in DEFAULT_RONDAS_DRAFT or UPDATED_RONDAS_DRAFT
        defaultPresetLigaShouldBeFound("rondasDraft.in=" + DEFAULT_RONDAS_DRAFT + "," + UPDATED_RONDAS_DRAFT);

        // Get all the presetLigaList where rondasDraft equals to UPDATED_RONDAS_DRAFT
        defaultPresetLigaShouldNotBeFound("rondasDraft.in=" + UPDATED_RONDAS_DRAFT);
    }

    @Test
    @Transactional
    void getAllPresetLigasByRondasDraftIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rondasDraft is not null
        defaultPresetLigaShouldBeFound("rondasDraft.specified=true");

        // Get all the presetLigaList where rondasDraft is null
        defaultPresetLigaShouldNotBeFound("rondasDraft.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByRondasDraftIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rondasDraft is greater than or equal to DEFAULT_RONDAS_DRAFT
        defaultPresetLigaShouldBeFound("rondasDraft.greaterThanOrEqual=" + DEFAULT_RONDAS_DRAFT);

        // Get all the presetLigaList where rondasDraft is greater than or equal to (DEFAULT_RONDAS_DRAFT + 1)
        defaultPresetLigaShouldNotBeFound("rondasDraft.greaterThanOrEqual=" + (DEFAULT_RONDAS_DRAFT + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByRondasDraftIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rondasDraft is less than or equal to DEFAULT_RONDAS_DRAFT
        defaultPresetLigaShouldBeFound("rondasDraft.lessThanOrEqual=" + DEFAULT_RONDAS_DRAFT);

        // Get all the presetLigaList where rondasDraft is less than or equal to SMALLER_RONDAS_DRAFT
        defaultPresetLigaShouldNotBeFound("rondasDraft.lessThanOrEqual=" + SMALLER_RONDAS_DRAFT);
    }

    @Test
    @Transactional
    void getAllPresetLigasByRondasDraftIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rondasDraft is less than DEFAULT_RONDAS_DRAFT
        defaultPresetLigaShouldNotBeFound("rondasDraft.lessThan=" + DEFAULT_RONDAS_DRAFT);

        // Get all the presetLigaList where rondasDraft is less than (DEFAULT_RONDAS_DRAFT + 1)
        defaultPresetLigaShouldBeFound("rondasDraft.lessThan=" + (DEFAULT_RONDAS_DRAFT + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByRondasDraftIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rondasDraft is greater than DEFAULT_RONDAS_DRAFT
        defaultPresetLigaShouldNotBeFound("rondasDraft.greaterThan=" + DEFAULT_RONDAS_DRAFT);

        // Get all the presetLigaList where rondasDraft is greater than SMALLER_RONDAS_DRAFT
        defaultPresetLigaShouldBeFound("rondasDraft.greaterThan=" + SMALLER_RONDAS_DRAFT);
    }

    @Test
    @Transactional
    void getAllPresetLigasByRookiesExtraIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rookiesExtra equals to DEFAULT_ROOKIES_EXTRA
        defaultPresetLigaShouldBeFound("rookiesExtra.equals=" + DEFAULT_ROOKIES_EXTRA);

        // Get all the presetLigaList where rookiesExtra equals to UPDATED_ROOKIES_EXTRA
        defaultPresetLigaShouldNotBeFound("rookiesExtra.equals=" + UPDATED_ROOKIES_EXTRA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByRookiesExtraIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rookiesExtra in DEFAULT_ROOKIES_EXTRA or UPDATED_ROOKIES_EXTRA
        defaultPresetLigaShouldBeFound("rookiesExtra.in=" + DEFAULT_ROOKIES_EXTRA + "," + UPDATED_ROOKIES_EXTRA);

        // Get all the presetLigaList where rookiesExtra equals to UPDATED_ROOKIES_EXTRA
        defaultPresetLigaShouldNotBeFound("rookiesExtra.in=" + UPDATED_ROOKIES_EXTRA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByRookiesExtraIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rookiesExtra is not null
        defaultPresetLigaShouldBeFound("rookiesExtra.specified=true");

        // Get all the presetLigaList where rookiesExtra is null
        defaultPresetLigaShouldNotBeFound("rookiesExtra.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByRookiesExtraIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rookiesExtra is greater than or equal to DEFAULT_ROOKIES_EXTRA
        defaultPresetLigaShouldBeFound("rookiesExtra.greaterThanOrEqual=" + DEFAULT_ROOKIES_EXTRA);

        // Get all the presetLigaList where rookiesExtra is greater than or equal to (DEFAULT_ROOKIES_EXTRA + 1)
        defaultPresetLigaShouldNotBeFound("rookiesExtra.greaterThanOrEqual=" + (DEFAULT_ROOKIES_EXTRA + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByRookiesExtraIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rookiesExtra is less than or equal to DEFAULT_ROOKIES_EXTRA
        defaultPresetLigaShouldBeFound("rookiesExtra.lessThanOrEqual=" + DEFAULT_ROOKIES_EXTRA);

        // Get all the presetLigaList where rookiesExtra is less than or equal to SMALLER_ROOKIES_EXTRA
        defaultPresetLigaShouldNotBeFound("rookiesExtra.lessThanOrEqual=" + SMALLER_ROOKIES_EXTRA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByRookiesExtraIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rookiesExtra is less than DEFAULT_ROOKIES_EXTRA
        defaultPresetLigaShouldNotBeFound("rookiesExtra.lessThan=" + DEFAULT_ROOKIES_EXTRA);

        // Get all the presetLigaList where rookiesExtra is less than (DEFAULT_ROOKIES_EXTRA + 1)
        defaultPresetLigaShouldBeFound("rookiesExtra.lessThan=" + (DEFAULT_ROOKIES_EXTRA + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByRookiesExtraIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where rookiesExtra is greater than DEFAULT_ROOKIES_EXTRA
        defaultPresetLigaShouldNotBeFound("rookiesExtra.greaterThan=" + DEFAULT_ROOKIES_EXTRA);

        // Get all the presetLigaList where rookiesExtra is greater than SMALLER_ROOKIES_EXTRA
        defaultPresetLigaShouldBeFound("rookiesExtra.greaterThan=" + SMALLER_ROOKIES_EXTRA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMinJugadoresPlantillaIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where minJugadoresPlantilla equals to DEFAULT_MIN_JUGADORES_PLANTILLA
        defaultPresetLigaShouldBeFound("minJugadoresPlantilla.equals=" + DEFAULT_MIN_JUGADORES_PLANTILLA);

        // Get all the presetLigaList where minJugadoresPlantilla equals to UPDATED_MIN_JUGADORES_PLANTILLA
        defaultPresetLigaShouldNotBeFound("minJugadoresPlantilla.equals=" + UPDATED_MIN_JUGADORES_PLANTILLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMinJugadoresPlantillaIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where minJugadoresPlantilla in DEFAULT_MIN_JUGADORES_PLANTILLA or UPDATED_MIN_JUGADORES_PLANTILLA
        defaultPresetLigaShouldBeFound(
            "minJugadoresPlantilla.in=" + DEFAULT_MIN_JUGADORES_PLANTILLA + "," + UPDATED_MIN_JUGADORES_PLANTILLA
        );

        // Get all the presetLigaList where minJugadoresPlantilla equals to UPDATED_MIN_JUGADORES_PLANTILLA
        defaultPresetLigaShouldNotBeFound("minJugadoresPlantilla.in=" + UPDATED_MIN_JUGADORES_PLANTILLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMinJugadoresPlantillaIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where minJugadoresPlantilla is not null
        defaultPresetLigaShouldBeFound("minJugadoresPlantilla.specified=true");

        // Get all the presetLigaList where minJugadoresPlantilla is null
        defaultPresetLigaShouldNotBeFound("minJugadoresPlantilla.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByMinJugadoresPlantillaIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where minJugadoresPlantilla is greater than or equal to DEFAULT_MIN_JUGADORES_PLANTILLA
        defaultPresetLigaShouldBeFound("minJugadoresPlantilla.greaterThanOrEqual=" + DEFAULT_MIN_JUGADORES_PLANTILLA);

        // Get all the presetLigaList where minJugadoresPlantilla is greater than or equal to (DEFAULT_MIN_JUGADORES_PLANTILLA + 1)
        defaultPresetLigaShouldNotBeFound("minJugadoresPlantilla.greaterThanOrEqual=" + (DEFAULT_MIN_JUGADORES_PLANTILLA + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByMinJugadoresPlantillaIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where minJugadoresPlantilla is less than or equal to DEFAULT_MIN_JUGADORES_PLANTILLA
        defaultPresetLigaShouldBeFound("minJugadoresPlantilla.lessThanOrEqual=" + DEFAULT_MIN_JUGADORES_PLANTILLA);

        // Get all the presetLigaList where minJugadoresPlantilla is less than or equal to SMALLER_MIN_JUGADORES_PLANTILLA
        defaultPresetLigaShouldNotBeFound("minJugadoresPlantilla.lessThanOrEqual=" + SMALLER_MIN_JUGADORES_PLANTILLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMinJugadoresPlantillaIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where minJugadoresPlantilla is less than DEFAULT_MIN_JUGADORES_PLANTILLA
        defaultPresetLigaShouldNotBeFound("minJugadoresPlantilla.lessThan=" + DEFAULT_MIN_JUGADORES_PLANTILLA);

        // Get all the presetLigaList where minJugadoresPlantilla is less than (DEFAULT_MIN_JUGADORES_PLANTILLA + 1)
        defaultPresetLigaShouldBeFound("minJugadoresPlantilla.lessThan=" + (DEFAULT_MIN_JUGADORES_PLANTILLA + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByMinJugadoresPlantillaIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where minJugadoresPlantilla is greater than DEFAULT_MIN_JUGADORES_PLANTILLA
        defaultPresetLigaShouldNotBeFound("minJugadoresPlantilla.greaterThan=" + DEFAULT_MIN_JUGADORES_PLANTILLA);

        // Get all the presetLigaList where minJugadoresPlantilla is greater than SMALLER_MIN_JUGADORES_PLANTILLA
        defaultPresetLigaShouldBeFound("minJugadoresPlantilla.greaterThan=" + SMALLER_MIN_JUGADORES_PLANTILLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMaxAnosContratoIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where maxAnosContrato equals to DEFAULT_MAX_ANOS_CONTRATO
        defaultPresetLigaShouldBeFound("maxAnosContrato.equals=" + DEFAULT_MAX_ANOS_CONTRATO);

        // Get all the presetLigaList where maxAnosContrato equals to UPDATED_MAX_ANOS_CONTRATO
        defaultPresetLigaShouldNotBeFound("maxAnosContrato.equals=" + UPDATED_MAX_ANOS_CONTRATO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMaxAnosContratoIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where maxAnosContrato in DEFAULT_MAX_ANOS_CONTRATO or UPDATED_MAX_ANOS_CONTRATO
        defaultPresetLigaShouldBeFound("maxAnosContrato.in=" + DEFAULT_MAX_ANOS_CONTRATO + "," + UPDATED_MAX_ANOS_CONTRATO);

        // Get all the presetLigaList where maxAnosContrato equals to UPDATED_MAX_ANOS_CONTRATO
        defaultPresetLigaShouldNotBeFound("maxAnosContrato.in=" + UPDATED_MAX_ANOS_CONTRATO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMaxAnosContratoIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where maxAnosContrato is not null
        defaultPresetLigaShouldBeFound("maxAnosContrato.specified=true");

        // Get all the presetLigaList where maxAnosContrato is null
        defaultPresetLigaShouldNotBeFound("maxAnosContrato.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByMaxAnosContratoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where maxAnosContrato is greater than or equal to DEFAULT_MAX_ANOS_CONTRATO
        defaultPresetLigaShouldBeFound("maxAnosContrato.greaterThanOrEqual=" + DEFAULT_MAX_ANOS_CONTRATO);

        // Get all the presetLigaList where maxAnosContrato is greater than or equal to (DEFAULT_MAX_ANOS_CONTRATO + 1)
        defaultPresetLigaShouldNotBeFound("maxAnosContrato.greaterThanOrEqual=" + (DEFAULT_MAX_ANOS_CONTRATO + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByMaxAnosContratoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where maxAnosContrato is less than or equal to DEFAULT_MAX_ANOS_CONTRATO
        defaultPresetLigaShouldBeFound("maxAnosContrato.lessThanOrEqual=" + DEFAULT_MAX_ANOS_CONTRATO);

        // Get all the presetLigaList where maxAnosContrato is less than or equal to SMALLER_MAX_ANOS_CONTRATO
        defaultPresetLigaShouldNotBeFound("maxAnosContrato.lessThanOrEqual=" + SMALLER_MAX_ANOS_CONTRATO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMaxAnosContratoIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where maxAnosContrato is less than DEFAULT_MAX_ANOS_CONTRATO
        defaultPresetLigaShouldNotBeFound("maxAnosContrato.lessThan=" + DEFAULT_MAX_ANOS_CONTRATO);

        // Get all the presetLigaList where maxAnosContrato is less than (DEFAULT_MAX_ANOS_CONTRATO + 1)
        defaultPresetLigaShouldBeFound("maxAnosContrato.lessThan=" + (DEFAULT_MAX_ANOS_CONTRATO + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByMaxAnosContratoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where maxAnosContrato is greater than DEFAULT_MAX_ANOS_CONTRATO
        defaultPresetLigaShouldNotBeFound("maxAnosContrato.greaterThan=" + DEFAULT_MAX_ANOS_CONTRATO);

        // Get all the presetLigaList where maxAnosContrato is greater than SMALLER_MAX_ANOS_CONTRATO
        defaultPresetLigaShouldBeFound("maxAnosContrato.greaterThan=" + SMALLER_MAX_ANOS_CONTRATO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByDiasMercadoIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where diasMercado equals to DEFAULT_DIAS_MERCADO
        defaultPresetLigaShouldBeFound("diasMercado.equals=" + DEFAULT_DIAS_MERCADO);

        // Get all the presetLigaList where diasMercado equals to UPDATED_DIAS_MERCADO
        defaultPresetLigaShouldNotBeFound("diasMercado.equals=" + UPDATED_DIAS_MERCADO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByDiasMercadoIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where diasMercado in DEFAULT_DIAS_MERCADO or UPDATED_DIAS_MERCADO
        defaultPresetLigaShouldBeFound("diasMercado.in=" + DEFAULT_DIAS_MERCADO + "," + UPDATED_DIAS_MERCADO);

        // Get all the presetLigaList where diasMercado equals to UPDATED_DIAS_MERCADO
        defaultPresetLigaShouldNotBeFound("diasMercado.in=" + UPDATED_DIAS_MERCADO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByDiasMercadoIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where diasMercado is not null
        defaultPresetLigaShouldBeFound("diasMercado.specified=true");

        // Get all the presetLigaList where diasMercado is null
        defaultPresetLigaShouldNotBeFound("diasMercado.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByDiasMercadoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where diasMercado is greater than or equal to DEFAULT_DIAS_MERCADO
        defaultPresetLigaShouldBeFound("diasMercado.greaterThanOrEqual=" + DEFAULT_DIAS_MERCADO);

        // Get all the presetLigaList where diasMercado is greater than or equal to (DEFAULT_DIAS_MERCADO + 1)
        defaultPresetLigaShouldNotBeFound("diasMercado.greaterThanOrEqual=" + (DEFAULT_DIAS_MERCADO + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByDiasMercadoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where diasMercado is less than or equal to DEFAULT_DIAS_MERCADO
        defaultPresetLigaShouldBeFound("diasMercado.lessThanOrEqual=" + DEFAULT_DIAS_MERCADO);

        // Get all the presetLigaList where diasMercado is less than or equal to SMALLER_DIAS_MERCADO
        defaultPresetLigaShouldNotBeFound("diasMercado.lessThanOrEqual=" + SMALLER_DIAS_MERCADO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByDiasMercadoIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where diasMercado is less than DEFAULT_DIAS_MERCADO
        defaultPresetLigaShouldNotBeFound("diasMercado.lessThan=" + DEFAULT_DIAS_MERCADO);

        // Get all the presetLigaList where diasMercado is less than (DEFAULT_DIAS_MERCADO + 1)
        defaultPresetLigaShouldBeFound("diasMercado.lessThan=" + (DEFAULT_DIAS_MERCADO + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByDiasMercadoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where diasMercado is greater than DEFAULT_DIAS_MERCADO
        defaultPresetLigaShouldNotBeFound("diasMercado.greaterThan=" + DEFAULT_DIAS_MERCADO);

        // Get all the presetLigaList where diasMercado is greater than SMALLER_DIAS_MERCADO
        defaultPresetLigaShouldBeFound("diasMercado.greaterThan=" + SMALLER_DIAS_MERCADO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreCopaEsIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreCopaEs equals to DEFAULT_NOMBRE_COPA_ES
        defaultPresetLigaShouldBeFound("nombreCopaEs.equals=" + DEFAULT_NOMBRE_COPA_ES);

        // Get all the presetLigaList where nombreCopaEs equals to UPDATED_NOMBRE_COPA_ES
        defaultPresetLigaShouldNotBeFound("nombreCopaEs.equals=" + UPDATED_NOMBRE_COPA_ES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreCopaEsIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreCopaEs in DEFAULT_NOMBRE_COPA_ES or UPDATED_NOMBRE_COPA_ES
        defaultPresetLigaShouldBeFound("nombreCopaEs.in=" + DEFAULT_NOMBRE_COPA_ES + "," + UPDATED_NOMBRE_COPA_ES);

        // Get all the presetLigaList where nombreCopaEs equals to UPDATED_NOMBRE_COPA_ES
        defaultPresetLigaShouldNotBeFound("nombreCopaEs.in=" + UPDATED_NOMBRE_COPA_ES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreCopaEsIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreCopaEs is not null
        defaultPresetLigaShouldBeFound("nombreCopaEs.specified=true");

        // Get all the presetLigaList where nombreCopaEs is null
        defaultPresetLigaShouldNotBeFound("nombreCopaEs.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreCopaEsContainsSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreCopaEs contains DEFAULT_NOMBRE_COPA_ES
        defaultPresetLigaShouldBeFound("nombreCopaEs.contains=" + DEFAULT_NOMBRE_COPA_ES);

        // Get all the presetLigaList where nombreCopaEs contains UPDATED_NOMBRE_COPA_ES
        defaultPresetLigaShouldNotBeFound("nombreCopaEs.contains=" + UPDATED_NOMBRE_COPA_ES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreCopaEsNotContainsSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreCopaEs does not contain DEFAULT_NOMBRE_COPA_ES
        defaultPresetLigaShouldNotBeFound("nombreCopaEs.doesNotContain=" + DEFAULT_NOMBRE_COPA_ES);

        // Get all the presetLigaList where nombreCopaEs does not contain UPDATED_NOMBRE_COPA_ES
        defaultPresetLigaShouldBeFound("nombreCopaEs.doesNotContain=" + UPDATED_NOMBRE_COPA_ES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreCopaEnIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreCopaEn equals to DEFAULT_NOMBRE_COPA_EN
        defaultPresetLigaShouldBeFound("nombreCopaEn.equals=" + DEFAULT_NOMBRE_COPA_EN);

        // Get all the presetLigaList where nombreCopaEn equals to UPDATED_NOMBRE_COPA_EN
        defaultPresetLigaShouldNotBeFound("nombreCopaEn.equals=" + UPDATED_NOMBRE_COPA_EN);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreCopaEnIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreCopaEn in DEFAULT_NOMBRE_COPA_EN or UPDATED_NOMBRE_COPA_EN
        defaultPresetLigaShouldBeFound("nombreCopaEn.in=" + DEFAULT_NOMBRE_COPA_EN + "," + UPDATED_NOMBRE_COPA_EN);

        // Get all the presetLigaList where nombreCopaEn equals to UPDATED_NOMBRE_COPA_EN
        defaultPresetLigaShouldNotBeFound("nombreCopaEn.in=" + UPDATED_NOMBRE_COPA_EN);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreCopaEnIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreCopaEn is not null
        defaultPresetLigaShouldBeFound("nombreCopaEn.specified=true");

        // Get all the presetLigaList where nombreCopaEn is null
        defaultPresetLigaShouldNotBeFound("nombreCopaEn.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreCopaEnContainsSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreCopaEn contains DEFAULT_NOMBRE_COPA_EN
        defaultPresetLigaShouldBeFound("nombreCopaEn.contains=" + DEFAULT_NOMBRE_COPA_EN);

        // Get all the presetLigaList where nombreCopaEn contains UPDATED_NOMBRE_COPA_EN
        defaultPresetLigaShouldNotBeFound("nombreCopaEn.contains=" + UPDATED_NOMBRE_COPA_EN);
    }

    @Test
    @Transactional
    void getAllPresetLigasByNombreCopaEnNotContainsSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where nombreCopaEn does not contain DEFAULT_NOMBRE_COPA_EN
        defaultPresetLigaShouldNotBeFound("nombreCopaEn.doesNotContain=" + DEFAULT_NOMBRE_COPA_EN);

        // Get all the presetLigaList where nombreCopaEn does not contain UPDATED_NOMBRE_COPA_EN
        defaultPresetLigaShouldBeFound("nombreCopaEn.doesNotContain=" + UPDATED_NOMBRE_COPA_EN);
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasCopaIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasCopa equals to DEFAULT_PLAZAS_COPA
        defaultPresetLigaShouldBeFound("plazasCopa.equals=" + DEFAULT_PLAZAS_COPA);

        // Get all the presetLigaList where plazasCopa equals to UPDATED_PLAZAS_COPA
        defaultPresetLigaShouldNotBeFound("plazasCopa.equals=" + UPDATED_PLAZAS_COPA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasCopaIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasCopa in DEFAULT_PLAZAS_COPA or UPDATED_PLAZAS_COPA
        defaultPresetLigaShouldBeFound("plazasCopa.in=" + DEFAULT_PLAZAS_COPA + "," + UPDATED_PLAZAS_COPA);

        // Get all the presetLigaList where plazasCopa equals to UPDATED_PLAZAS_COPA
        defaultPresetLigaShouldNotBeFound("plazasCopa.in=" + UPDATED_PLAZAS_COPA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasCopaIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasCopa is not null
        defaultPresetLigaShouldBeFound("plazasCopa.specified=true");

        // Get all the presetLigaList where plazasCopa is null
        defaultPresetLigaShouldNotBeFound("plazasCopa.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasCopaIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasCopa is greater than or equal to DEFAULT_PLAZAS_COPA
        defaultPresetLigaShouldBeFound("plazasCopa.greaterThanOrEqual=" + DEFAULT_PLAZAS_COPA);

        // Get all the presetLigaList where plazasCopa is greater than or equal to (DEFAULT_PLAZAS_COPA + 1)
        defaultPresetLigaShouldNotBeFound("plazasCopa.greaterThanOrEqual=" + (DEFAULT_PLAZAS_COPA + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasCopaIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasCopa is less than or equal to DEFAULT_PLAZAS_COPA
        defaultPresetLigaShouldBeFound("plazasCopa.lessThanOrEqual=" + DEFAULT_PLAZAS_COPA);

        // Get all the presetLigaList where plazasCopa is less than or equal to SMALLER_PLAZAS_COPA
        defaultPresetLigaShouldNotBeFound("plazasCopa.lessThanOrEqual=" + SMALLER_PLAZAS_COPA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasCopaIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasCopa is less than DEFAULT_PLAZAS_COPA
        defaultPresetLigaShouldNotBeFound("plazasCopa.lessThan=" + DEFAULT_PLAZAS_COPA);

        // Get all the presetLigaList where plazasCopa is less than (DEFAULT_PLAZAS_COPA + 1)
        defaultPresetLigaShouldBeFound("plazasCopa.lessThan=" + (DEFAULT_PLAZAS_COPA + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasCopaIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasCopa is greater than DEFAULT_PLAZAS_COPA
        defaultPresetLigaShouldNotBeFound("plazasCopa.greaterThan=" + DEFAULT_PLAZAS_COPA);

        // Get all the presetLigaList where plazasCopa is greater than SMALLER_PLAZAS_COPA
        defaultPresetLigaShouldBeFound("plazasCopa.greaterThan=" + SMALLER_PLAZAS_COPA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasPlayoffsIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasPlayoffs equals to DEFAULT_PLAZAS_PLAYOFFS
        defaultPresetLigaShouldBeFound("plazasPlayoffs.equals=" + DEFAULT_PLAZAS_PLAYOFFS);

        // Get all the presetLigaList where plazasPlayoffs equals to UPDATED_PLAZAS_PLAYOFFS
        defaultPresetLigaShouldNotBeFound("plazasPlayoffs.equals=" + UPDATED_PLAZAS_PLAYOFFS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasPlayoffsIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasPlayoffs in DEFAULT_PLAZAS_PLAYOFFS or UPDATED_PLAZAS_PLAYOFFS
        defaultPresetLigaShouldBeFound("plazasPlayoffs.in=" + DEFAULT_PLAZAS_PLAYOFFS + "," + UPDATED_PLAZAS_PLAYOFFS);

        // Get all the presetLigaList where plazasPlayoffs equals to UPDATED_PLAZAS_PLAYOFFS
        defaultPresetLigaShouldNotBeFound("plazasPlayoffs.in=" + UPDATED_PLAZAS_PLAYOFFS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasPlayoffsIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasPlayoffs is not null
        defaultPresetLigaShouldBeFound("plazasPlayoffs.specified=true");

        // Get all the presetLigaList where plazasPlayoffs is null
        defaultPresetLigaShouldNotBeFound("plazasPlayoffs.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasPlayoffsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasPlayoffs is greater than or equal to DEFAULT_PLAZAS_PLAYOFFS
        defaultPresetLigaShouldBeFound("plazasPlayoffs.greaterThanOrEqual=" + DEFAULT_PLAZAS_PLAYOFFS);

        // Get all the presetLigaList where plazasPlayoffs is greater than or equal to (DEFAULT_PLAZAS_PLAYOFFS + 1)
        defaultPresetLigaShouldNotBeFound("plazasPlayoffs.greaterThanOrEqual=" + (DEFAULT_PLAZAS_PLAYOFFS + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasPlayoffsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasPlayoffs is less than or equal to DEFAULT_PLAZAS_PLAYOFFS
        defaultPresetLigaShouldBeFound("plazasPlayoffs.lessThanOrEqual=" + DEFAULT_PLAZAS_PLAYOFFS);

        // Get all the presetLigaList where plazasPlayoffs is less than or equal to SMALLER_PLAZAS_PLAYOFFS
        defaultPresetLigaShouldNotBeFound("plazasPlayoffs.lessThanOrEqual=" + SMALLER_PLAZAS_PLAYOFFS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasPlayoffsIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasPlayoffs is less than DEFAULT_PLAZAS_PLAYOFFS
        defaultPresetLigaShouldNotBeFound("plazasPlayoffs.lessThan=" + DEFAULT_PLAZAS_PLAYOFFS);

        // Get all the presetLigaList where plazasPlayoffs is less than (DEFAULT_PLAZAS_PLAYOFFS + 1)
        defaultPresetLigaShouldBeFound("plazasPlayoffs.lessThan=" + (DEFAULT_PLAZAS_PLAYOFFS + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByPlazasPlayoffsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where plazasPlayoffs is greater than DEFAULT_PLAZAS_PLAYOFFS
        defaultPresetLigaShouldNotBeFound("plazasPlayoffs.greaterThan=" + DEFAULT_PLAZAS_PLAYOFFS);

        // Get all the presetLigaList where plazasPlayoffs is greater than SMALLER_PLAZAS_PLAYOFFS
        defaultPresetLigaShouldBeFound("plazasPlayoffs.greaterThan=" + SMALLER_PLAZAS_PLAYOFFS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMejorDePlayoffsIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mejorDePlayoffs equals to DEFAULT_MEJOR_DE_PLAYOFFS
        defaultPresetLigaShouldBeFound("mejorDePlayoffs.equals=" + DEFAULT_MEJOR_DE_PLAYOFFS);

        // Get all the presetLigaList where mejorDePlayoffs equals to UPDATED_MEJOR_DE_PLAYOFFS
        defaultPresetLigaShouldNotBeFound("mejorDePlayoffs.equals=" + UPDATED_MEJOR_DE_PLAYOFFS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMejorDePlayoffsIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mejorDePlayoffs in DEFAULT_MEJOR_DE_PLAYOFFS or UPDATED_MEJOR_DE_PLAYOFFS
        defaultPresetLigaShouldBeFound("mejorDePlayoffs.in=" + DEFAULT_MEJOR_DE_PLAYOFFS + "," + UPDATED_MEJOR_DE_PLAYOFFS);

        // Get all the presetLigaList where mejorDePlayoffs equals to UPDATED_MEJOR_DE_PLAYOFFS
        defaultPresetLigaShouldNotBeFound("mejorDePlayoffs.in=" + UPDATED_MEJOR_DE_PLAYOFFS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMejorDePlayoffsIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mejorDePlayoffs is not null
        defaultPresetLigaShouldBeFound("mejorDePlayoffs.specified=true");

        // Get all the presetLigaList where mejorDePlayoffs is null
        defaultPresetLigaShouldNotBeFound("mejorDePlayoffs.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByMejorDePlayoffsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mejorDePlayoffs is greater than or equal to DEFAULT_MEJOR_DE_PLAYOFFS
        defaultPresetLigaShouldBeFound("mejorDePlayoffs.greaterThanOrEqual=" + DEFAULT_MEJOR_DE_PLAYOFFS);

        // Get all the presetLigaList where mejorDePlayoffs is greater than or equal to (DEFAULT_MEJOR_DE_PLAYOFFS + 1)
        defaultPresetLigaShouldNotBeFound("mejorDePlayoffs.greaterThanOrEqual=" + (DEFAULT_MEJOR_DE_PLAYOFFS + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByMejorDePlayoffsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mejorDePlayoffs is less than or equal to DEFAULT_MEJOR_DE_PLAYOFFS
        defaultPresetLigaShouldBeFound("mejorDePlayoffs.lessThanOrEqual=" + DEFAULT_MEJOR_DE_PLAYOFFS);

        // Get all the presetLigaList where mejorDePlayoffs is less than or equal to SMALLER_MEJOR_DE_PLAYOFFS
        defaultPresetLigaShouldNotBeFound("mejorDePlayoffs.lessThanOrEqual=" + SMALLER_MEJOR_DE_PLAYOFFS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMejorDePlayoffsIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mejorDePlayoffs is less than DEFAULT_MEJOR_DE_PLAYOFFS
        defaultPresetLigaShouldNotBeFound("mejorDePlayoffs.lessThan=" + DEFAULT_MEJOR_DE_PLAYOFFS);

        // Get all the presetLigaList where mejorDePlayoffs is less than (DEFAULT_MEJOR_DE_PLAYOFFS + 1)
        defaultPresetLigaShouldBeFound("mejorDePlayoffs.lessThan=" + (DEFAULT_MEJOR_DE_PLAYOFFS + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByMejorDePlayoffsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mejorDePlayoffs is greater than DEFAULT_MEJOR_DE_PLAYOFFS
        defaultPresetLigaShouldNotBeFound("mejorDePlayoffs.greaterThan=" + DEFAULT_MEJOR_DE_PLAYOFFS);

        // Get all the presetLigaList where mejorDePlayoffs is greater than SMALLER_MEJOR_DE_PLAYOFFS
        defaultPresetLigaShouldBeFound("mejorDePlayoffs.greaterThan=" + SMALLER_MEJOR_DE_PLAYOFFS);
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelJugadoresIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelJugadores equals to DEFAULT_AJUSTE_NIVEL_JUGADORES
        defaultPresetLigaShouldBeFound("ajusteNivelJugadores.equals=" + DEFAULT_AJUSTE_NIVEL_JUGADORES);

        // Get all the presetLigaList where ajusteNivelJugadores equals to UPDATED_AJUSTE_NIVEL_JUGADORES
        defaultPresetLigaShouldNotBeFound("ajusteNivelJugadores.equals=" + UPDATED_AJUSTE_NIVEL_JUGADORES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelJugadoresIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelJugadores in DEFAULT_AJUSTE_NIVEL_JUGADORES or UPDATED_AJUSTE_NIVEL_JUGADORES
        defaultPresetLigaShouldBeFound("ajusteNivelJugadores.in=" + DEFAULT_AJUSTE_NIVEL_JUGADORES + "," + UPDATED_AJUSTE_NIVEL_JUGADORES);

        // Get all the presetLigaList where ajusteNivelJugadores equals to UPDATED_AJUSTE_NIVEL_JUGADORES
        defaultPresetLigaShouldNotBeFound("ajusteNivelJugadores.in=" + UPDATED_AJUSTE_NIVEL_JUGADORES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelJugadoresIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelJugadores is not null
        defaultPresetLigaShouldBeFound("ajusteNivelJugadores.specified=true");

        // Get all the presetLigaList where ajusteNivelJugadores is null
        defaultPresetLigaShouldNotBeFound("ajusteNivelJugadores.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelJugadoresIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelJugadores is greater than or equal to DEFAULT_AJUSTE_NIVEL_JUGADORES
        defaultPresetLigaShouldBeFound("ajusteNivelJugadores.greaterThanOrEqual=" + DEFAULT_AJUSTE_NIVEL_JUGADORES);

        // Get all the presetLigaList where ajusteNivelJugadores is greater than or equal to (DEFAULT_AJUSTE_NIVEL_JUGADORES + 1)
        defaultPresetLigaShouldNotBeFound("ajusteNivelJugadores.greaterThanOrEqual=" + (DEFAULT_AJUSTE_NIVEL_JUGADORES + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelJugadoresIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelJugadores is less than or equal to DEFAULT_AJUSTE_NIVEL_JUGADORES
        defaultPresetLigaShouldBeFound("ajusteNivelJugadores.lessThanOrEqual=" + DEFAULT_AJUSTE_NIVEL_JUGADORES);

        // Get all the presetLigaList where ajusteNivelJugadores is less than or equal to SMALLER_AJUSTE_NIVEL_JUGADORES
        defaultPresetLigaShouldNotBeFound("ajusteNivelJugadores.lessThanOrEqual=" + SMALLER_AJUSTE_NIVEL_JUGADORES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelJugadoresIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelJugadores is less than DEFAULT_AJUSTE_NIVEL_JUGADORES
        defaultPresetLigaShouldNotBeFound("ajusteNivelJugadores.lessThan=" + DEFAULT_AJUSTE_NIVEL_JUGADORES);

        // Get all the presetLigaList where ajusteNivelJugadores is less than (DEFAULT_AJUSTE_NIVEL_JUGADORES + 1)
        defaultPresetLigaShouldBeFound("ajusteNivelJugadores.lessThan=" + (DEFAULT_AJUSTE_NIVEL_JUGADORES + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelJugadoresIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelJugadores is greater than DEFAULT_AJUSTE_NIVEL_JUGADORES
        defaultPresetLigaShouldNotBeFound("ajusteNivelJugadores.greaterThan=" + DEFAULT_AJUSTE_NIVEL_JUGADORES);

        // Get all the presetLigaList where ajusteNivelJugadores is greater than SMALLER_AJUSTE_NIVEL_JUGADORES
        defaultPresetLigaShouldBeFound("ajusteNivelJugadores.greaterThan=" + SMALLER_AJUSTE_NIVEL_JUGADORES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelRookiesIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelRookies equals to DEFAULT_AJUSTE_NIVEL_ROOKIES
        defaultPresetLigaShouldBeFound("ajusteNivelRookies.equals=" + DEFAULT_AJUSTE_NIVEL_ROOKIES);

        // Get all the presetLigaList where ajusteNivelRookies equals to UPDATED_AJUSTE_NIVEL_ROOKIES
        defaultPresetLigaShouldNotBeFound("ajusteNivelRookies.equals=" + UPDATED_AJUSTE_NIVEL_ROOKIES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelRookiesIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelRookies in DEFAULT_AJUSTE_NIVEL_ROOKIES or UPDATED_AJUSTE_NIVEL_ROOKIES
        defaultPresetLigaShouldBeFound("ajusteNivelRookies.in=" + DEFAULT_AJUSTE_NIVEL_ROOKIES + "," + UPDATED_AJUSTE_NIVEL_ROOKIES);

        // Get all the presetLigaList where ajusteNivelRookies equals to UPDATED_AJUSTE_NIVEL_ROOKIES
        defaultPresetLigaShouldNotBeFound("ajusteNivelRookies.in=" + UPDATED_AJUSTE_NIVEL_ROOKIES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelRookiesIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelRookies is not null
        defaultPresetLigaShouldBeFound("ajusteNivelRookies.specified=true");

        // Get all the presetLigaList where ajusteNivelRookies is null
        defaultPresetLigaShouldNotBeFound("ajusteNivelRookies.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelRookiesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelRookies is greater than or equal to DEFAULT_AJUSTE_NIVEL_ROOKIES
        defaultPresetLigaShouldBeFound("ajusteNivelRookies.greaterThanOrEqual=" + DEFAULT_AJUSTE_NIVEL_ROOKIES);

        // Get all the presetLigaList where ajusteNivelRookies is greater than or equal to (DEFAULT_AJUSTE_NIVEL_ROOKIES + 1)
        defaultPresetLigaShouldNotBeFound("ajusteNivelRookies.greaterThanOrEqual=" + (DEFAULT_AJUSTE_NIVEL_ROOKIES + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelRookiesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelRookies is less than or equal to DEFAULT_AJUSTE_NIVEL_ROOKIES
        defaultPresetLigaShouldBeFound("ajusteNivelRookies.lessThanOrEqual=" + DEFAULT_AJUSTE_NIVEL_ROOKIES);

        // Get all the presetLigaList where ajusteNivelRookies is less than or equal to SMALLER_AJUSTE_NIVEL_ROOKIES
        defaultPresetLigaShouldNotBeFound("ajusteNivelRookies.lessThanOrEqual=" + SMALLER_AJUSTE_NIVEL_ROOKIES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelRookiesIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelRookies is less than DEFAULT_AJUSTE_NIVEL_ROOKIES
        defaultPresetLigaShouldNotBeFound("ajusteNivelRookies.lessThan=" + DEFAULT_AJUSTE_NIVEL_ROOKIES);

        // Get all the presetLigaList where ajusteNivelRookies is less than (DEFAULT_AJUSTE_NIVEL_ROOKIES + 1)
        defaultPresetLigaShouldBeFound("ajusteNivelRookies.lessThan=" + (DEFAULT_AJUSTE_NIVEL_ROOKIES + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByAjusteNivelRookiesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where ajusteNivelRookies is greater than DEFAULT_AJUSTE_NIVEL_ROOKIES
        defaultPresetLigaShouldNotBeFound("ajusteNivelRookies.greaterThan=" + DEFAULT_AJUSTE_NIVEL_ROOKIES);

        // Get all the presetLigaList where ajusteNivelRookies is greater than SMALLER_AJUSTE_NIVEL_ROOKIES
        defaultPresetLigaShouldBeFound("ajusteNivelRookies.greaterThan=" + SMALLER_AJUSTE_NIVEL_ROOKIES);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPrimeraEstrellaIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPrimeraEstrella equals to DEFAULT_MEDIA_PRIMERA_ESTRELLA
        defaultPresetLigaShouldBeFound("mediaPrimeraEstrella.equals=" + DEFAULT_MEDIA_PRIMERA_ESTRELLA);

        // Get all the presetLigaList where mediaPrimeraEstrella equals to UPDATED_MEDIA_PRIMERA_ESTRELLA
        defaultPresetLigaShouldNotBeFound("mediaPrimeraEstrella.equals=" + UPDATED_MEDIA_PRIMERA_ESTRELLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPrimeraEstrellaIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPrimeraEstrella in DEFAULT_MEDIA_PRIMERA_ESTRELLA or UPDATED_MEDIA_PRIMERA_ESTRELLA
        defaultPresetLigaShouldBeFound("mediaPrimeraEstrella.in=" + DEFAULT_MEDIA_PRIMERA_ESTRELLA + "," + UPDATED_MEDIA_PRIMERA_ESTRELLA);

        // Get all the presetLigaList where mediaPrimeraEstrella equals to UPDATED_MEDIA_PRIMERA_ESTRELLA
        defaultPresetLigaShouldNotBeFound("mediaPrimeraEstrella.in=" + UPDATED_MEDIA_PRIMERA_ESTRELLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPrimeraEstrellaIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPrimeraEstrella is not null
        defaultPresetLigaShouldBeFound("mediaPrimeraEstrella.specified=true");

        // Get all the presetLigaList where mediaPrimeraEstrella is null
        defaultPresetLigaShouldNotBeFound("mediaPrimeraEstrella.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPrimeraEstrellaIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPrimeraEstrella is greater than or equal to DEFAULT_MEDIA_PRIMERA_ESTRELLA
        defaultPresetLigaShouldBeFound("mediaPrimeraEstrella.greaterThanOrEqual=" + DEFAULT_MEDIA_PRIMERA_ESTRELLA);

        // Get all the presetLigaList where mediaPrimeraEstrella is greater than or equal to (DEFAULT_MEDIA_PRIMERA_ESTRELLA + 1)
        defaultPresetLigaShouldNotBeFound("mediaPrimeraEstrella.greaterThanOrEqual=" + (DEFAULT_MEDIA_PRIMERA_ESTRELLA + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPrimeraEstrellaIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPrimeraEstrella is less than or equal to DEFAULT_MEDIA_PRIMERA_ESTRELLA
        defaultPresetLigaShouldBeFound("mediaPrimeraEstrella.lessThanOrEqual=" + DEFAULT_MEDIA_PRIMERA_ESTRELLA);

        // Get all the presetLigaList where mediaPrimeraEstrella is less than or equal to SMALLER_MEDIA_PRIMERA_ESTRELLA
        defaultPresetLigaShouldNotBeFound("mediaPrimeraEstrella.lessThanOrEqual=" + SMALLER_MEDIA_PRIMERA_ESTRELLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPrimeraEstrellaIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPrimeraEstrella is less than DEFAULT_MEDIA_PRIMERA_ESTRELLA
        defaultPresetLigaShouldNotBeFound("mediaPrimeraEstrella.lessThan=" + DEFAULT_MEDIA_PRIMERA_ESTRELLA);

        // Get all the presetLigaList where mediaPrimeraEstrella is less than (DEFAULT_MEDIA_PRIMERA_ESTRELLA + 1)
        defaultPresetLigaShouldBeFound("mediaPrimeraEstrella.lessThan=" + (DEFAULT_MEDIA_PRIMERA_ESTRELLA + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPrimeraEstrellaIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPrimeraEstrella is greater than DEFAULT_MEDIA_PRIMERA_ESTRELLA
        defaultPresetLigaShouldNotBeFound("mediaPrimeraEstrella.greaterThan=" + DEFAULT_MEDIA_PRIMERA_ESTRELLA);

        // Get all the presetLigaList where mediaPrimeraEstrella is greater than SMALLER_MEDIA_PRIMERA_ESTRELLA
        defaultPresetLigaShouldBeFound("mediaPrimeraEstrella.greaterThan=" + SMALLER_MEDIA_PRIMERA_ESTRELLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPorEstrellaIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPorEstrella equals to DEFAULT_MEDIA_POR_ESTRELLA
        defaultPresetLigaShouldBeFound("mediaPorEstrella.equals=" + DEFAULT_MEDIA_POR_ESTRELLA);

        // Get all the presetLigaList where mediaPorEstrella equals to UPDATED_MEDIA_POR_ESTRELLA
        defaultPresetLigaShouldNotBeFound("mediaPorEstrella.equals=" + UPDATED_MEDIA_POR_ESTRELLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPorEstrellaIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPorEstrella in DEFAULT_MEDIA_POR_ESTRELLA or UPDATED_MEDIA_POR_ESTRELLA
        defaultPresetLigaShouldBeFound("mediaPorEstrella.in=" + DEFAULT_MEDIA_POR_ESTRELLA + "," + UPDATED_MEDIA_POR_ESTRELLA);

        // Get all the presetLigaList where mediaPorEstrella equals to UPDATED_MEDIA_POR_ESTRELLA
        defaultPresetLigaShouldNotBeFound("mediaPorEstrella.in=" + UPDATED_MEDIA_POR_ESTRELLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPorEstrellaIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPorEstrella is not null
        defaultPresetLigaShouldBeFound("mediaPorEstrella.specified=true");

        // Get all the presetLigaList where mediaPorEstrella is null
        defaultPresetLigaShouldNotBeFound("mediaPorEstrella.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPorEstrellaIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPorEstrella is greater than or equal to DEFAULT_MEDIA_POR_ESTRELLA
        defaultPresetLigaShouldBeFound("mediaPorEstrella.greaterThanOrEqual=" + DEFAULT_MEDIA_POR_ESTRELLA);

        // Get all the presetLigaList where mediaPorEstrella is greater than or equal to (DEFAULT_MEDIA_POR_ESTRELLA + 1)
        defaultPresetLigaShouldNotBeFound("mediaPorEstrella.greaterThanOrEqual=" + (DEFAULT_MEDIA_POR_ESTRELLA + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPorEstrellaIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPorEstrella is less than or equal to DEFAULT_MEDIA_POR_ESTRELLA
        defaultPresetLigaShouldBeFound("mediaPorEstrella.lessThanOrEqual=" + DEFAULT_MEDIA_POR_ESTRELLA);

        // Get all the presetLigaList where mediaPorEstrella is less than or equal to SMALLER_MEDIA_POR_ESTRELLA
        defaultPresetLigaShouldNotBeFound("mediaPorEstrella.lessThanOrEqual=" + SMALLER_MEDIA_POR_ESTRELLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPorEstrellaIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPorEstrella is less than DEFAULT_MEDIA_POR_ESTRELLA
        defaultPresetLigaShouldNotBeFound("mediaPorEstrella.lessThan=" + DEFAULT_MEDIA_POR_ESTRELLA);

        // Get all the presetLigaList where mediaPorEstrella is less than (DEFAULT_MEDIA_POR_ESTRELLA + 1)
        defaultPresetLigaShouldBeFound("mediaPorEstrella.lessThan=" + (DEFAULT_MEDIA_POR_ESTRELLA + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByMediaPorEstrellaIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where mediaPorEstrella is greater than DEFAULT_MEDIA_POR_ESTRELLA
        defaultPresetLigaShouldNotBeFound("mediaPorEstrella.greaterThan=" + DEFAULT_MEDIA_POR_ESTRELLA);

        // Get all the presetLigaList where mediaPorEstrella is greater than SMALLER_MEDIA_POR_ESTRELLA
        defaultPresetLigaShouldBeFound("mediaPorEstrella.greaterThan=" + SMALLER_MEDIA_POR_ESTRELLA);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadFinProgresionIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadFinProgresion equals to DEFAULT_EDAD_FIN_PROGRESION
        defaultPresetLigaShouldBeFound("edadFinProgresion.equals=" + DEFAULT_EDAD_FIN_PROGRESION);

        // Get all the presetLigaList where edadFinProgresion equals to UPDATED_EDAD_FIN_PROGRESION
        defaultPresetLigaShouldNotBeFound("edadFinProgresion.equals=" + UPDATED_EDAD_FIN_PROGRESION);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadFinProgresionIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadFinProgresion in DEFAULT_EDAD_FIN_PROGRESION or UPDATED_EDAD_FIN_PROGRESION
        defaultPresetLigaShouldBeFound("edadFinProgresion.in=" + DEFAULT_EDAD_FIN_PROGRESION + "," + UPDATED_EDAD_FIN_PROGRESION);

        // Get all the presetLigaList where edadFinProgresion equals to UPDATED_EDAD_FIN_PROGRESION
        defaultPresetLigaShouldNotBeFound("edadFinProgresion.in=" + UPDATED_EDAD_FIN_PROGRESION);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadFinProgresionIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadFinProgresion is not null
        defaultPresetLigaShouldBeFound("edadFinProgresion.specified=true");

        // Get all the presetLigaList where edadFinProgresion is null
        defaultPresetLigaShouldNotBeFound("edadFinProgresion.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadFinProgresionIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadFinProgresion is greater than or equal to DEFAULT_EDAD_FIN_PROGRESION
        defaultPresetLigaShouldBeFound("edadFinProgresion.greaterThanOrEqual=" + DEFAULT_EDAD_FIN_PROGRESION);

        // Get all the presetLigaList where edadFinProgresion is greater than or equal to (DEFAULT_EDAD_FIN_PROGRESION + 1)
        defaultPresetLigaShouldNotBeFound("edadFinProgresion.greaterThanOrEqual=" + (DEFAULT_EDAD_FIN_PROGRESION + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadFinProgresionIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadFinProgresion is less than or equal to DEFAULT_EDAD_FIN_PROGRESION
        defaultPresetLigaShouldBeFound("edadFinProgresion.lessThanOrEqual=" + DEFAULT_EDAD_FIN_PROGRESION);

        // Get all the presetLigaList where edadFinProgresion is less than or equal to SMALLER_EDAD_FIN_PROGRESION
        defaultPresetLigaShouldNotBeFound("edadFinProgresion.lessThanOrEqual=" + SMALLER_EDAD_FIN_PROGRESION);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadFinProgresionIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadFinProgresion is less than DEFAULT_EDAD_FIN_PROGRESION
        defaultPresetLigaShouldNotBeFound("edadFinProgresion.lessThan=" + DEFAULT_EDAD_FIN_PROGRESION);

        // Get all the presetLigaList where edadFinProgresion is less than (DEFAULT_EDAD_FIN_PROGRESION + 1)
        defaultPresetLigaShouldBeFound("edadFinProgresion.lessThan=" + (DEFAULT_EDAD_FIN_PROGRESION + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadFinProgresionIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadFinProgresion is greater than DEFAULT_EDAD_FIN_PROGRESION
        defaultPresetLigaShouldNotBeFound("edadFinProgresion.greaterThan=" + DEFAULT_EDAD_FIN_PROGRESION);

        // Get all the presetLigaList where edadFinProgresion is greater than SMALLER_EDAD_FIN_PROGRESION
        defaultPresetLigaShouldBeFound("edadFinProgresion.greaterThan=" + SMALLER_EDAD_FIN_PROGRESION);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadInicioDecliveIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadInicioDeclive equals to DEFAULT_EDAD_INICIO_DECLIVE
        defaultPresetLigaShouldBeFound("edadInicioDeclive.equals=" + DEFAULT_EDAD_INICIO_DECLIVE);

        // Get all the presetLigaList where edadInicioDeclive equals to UPDATED_EDAD_INICIO_DECLIVE
        defaultPresetLigaShouldNotBeFound("edadInicioDeclive.equals=" + UPDATED_EDAD_INICIO_DECLIVE);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadInicioDecliveIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadInicioDeclive in DEFAULT_EDAD_INICIO_DECLIVE or UPDATED_EDAD_INICIO_DECLIVE
        defaultPresetLigaShouldBeFound("edadInicioDeclive.in=" + DEFAULT_EDAD_INICIO_DECLIVE + "," + UPDATED_EDAD_INICIO_DECLIVE);

        // Get all the presetLigaList where edadInicioDeclive equals to UPDATED_EDAD_INICIO_DECLIVE
        defaultPresetLigaShouldNotBeFound("edadInicioDeclive.in=" + UPDATED_EDAD_INICIO_DECLIVE);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadInicioDecliveIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadInicioDeclive is not null
        defaultPresetLigaShouldBeFound("edadInicioDeclive.specified=true");

        // Get all the presetLigaList where edadInicioDeclive is null
        defaultPresetLigaShouldNotBeFound("edadInicioDeclive.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadInicioDecliveIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadInicioDeclive is greater than or equal to DEFAULT_EDAD_INICIO_DECLIVE
        defaultPresetLigaShouldBeFound("edadInicioDeclive.greaterThanOrEqual=" + DEFAULT_EDAD_INICIO_DECLIVE);

        // Get all the presetLigaList where edadInicioDeclive is greater than or equal to (DEFAULT_EDAD_INICIO_DECLIVE + 1)
        defaultPresetLigaShouldNotBeFound("edadInicioDeclive.greaterThanOrEqual=" + (DEFAULT_EDAD_INICIO_DECLIVE + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadInicioDecliveIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadInicioDeclive is less than or equal to DEFAULT_EDAD_INICIO_DECLIVE
        defaultPresetLigaShouldBeFound("edadInicioDeclive.lessThanOrEqual=" + DEFAULT_EDAD_INICIO_DECLIVE);

        // Get all the presetLigaList where edadInicioDeclive is less than or equal to SMALLER_EDAD_INICIO_DECLIVE
        defaultPresetLigaShouldNotBeFound("edadInicioDeclive.lessThanOrEqual=" + SMALLER_EDAD_INICIO_DECLIVE);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadInicioDecliveIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadInicioDeclive is less than DEFAULT_EDAD_INICIO_DECLIVE
        defaultPresetLigaShouldNotBeFound("edadInicioDeclive.lessThan=" + DEFAULT_EDAD_INICIO_DECLIVE);

        // Get all the presetLigaList where edadInicioDeclive is less than (DEFAULT_EDAD_INICIO_DECLIVE + 1)
        defaultPresetLigaShouldBeFound("edadInicioDeclive.lessThan=" + (DEFAULT_EDAD_INICIO_DECLIVE + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadInicioDecliveIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadInicioDeclive is greater than DEFAULT_EDAD_INICIO_DECLIVE
        defaultPresetLigaShouldNotBeFound("edadInicioDeclive.greaterThan=" + DEFAULT_EDAD_INICIO_DECLIVE);

        // Get all the presetLigaList where edadInicioDeclive is greater than SMALLER_EDAD_INICIO_DECLIVE
        defaultPresetLigaShouldBeFound("edadInicioDeclive.greaterThan=" + SMALLER_EDAD_INICIO_DECLIVE);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadMinRetiroIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadMinRetiro equals to DEFAULT_EDAD_MIN_RETIRO
        defaultPresetLigaShouldBeFound("edadMinRetiro.equals=" + DEFAULT_EDAD_MIN_RETIRO);

        // Get all the presetLigaList where edadMinRetiro equals to UPDATED_EDAD_MIN_RETIRO
        defaultPresetLigaShouldNotBeFound("edadMinRetiro.equals=" + UPDATED_EDAD_MIN_RETIRO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadMinRetiroIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadMinRetiro in DEFAULT_EDAD_MIN_RETIRO or UPDATED_EDAD_MIN_RETIRO
        defaultPresetLigaShouldBeFound("edadMinRetiro.in=" + DEFAULT_EDAD_MIN_RETIRO + "," + UPDATED_EDAD_MIN_RETIRO);

        // Get all the presetLigaList where edadMinRetiro equals to UPDATED_EDAD_MIN_RETIRO
        defaultPresetLigaShouldNotBeFound("edadMinRetiro.in=" + UPDATED_EDAD_MIN_RETIRO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadMinRetiroIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadMinRetiro is not null
        defaultPresetLigaShouldBeFound("edadMinRetiro.specified=true");

        // Get all the presetLigaList where edadMinRetiro is null
        defaultPresetLigaShouldNotBeFound("edadMinRetiro.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadMinRetiroIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadMinRetiro is greater than or equal to DEFAULT_EDAD_MIN_RETIRO
        defaultPresetLigaShouldBeFound("edadMinRetiro.greaterThanOrEqual=" + DEFAULT_EDAD_MIN_RETIRO);

        // Get all the presetLigaList where edadMinRetiro is greater than or equal to (DEFAULT_EDAD_MIN_RETIRO + 1)
        defaultPresetLigaShouldNotBeFound("edadMinRetiro.greaterThanOrEqual=" + (DEFAULT_EDAD_MIN_RETIRO + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadMinRetiroIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadMinRetiro is less than or equal to DEFAULT_EDAD_MIN_RETIRO
        defaultPresetLigaShouldBeFound("edadMinRetiro.lessThanOrEqual=" + DEFAULT_EDAD_MIN_RETIRO);

        // Get all the presetLigaList where edadMinRetiro is less than or equal to SMALLER_EDAD_MIN_RETIRO
        defaultPresetLigaShouldNotBeFound("edadMinRetiro.lessThanOrEqual=" + SMALLER_EDAD_MIN_RETIRO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadMinRetiroIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadMinRetiro is less than DEFAULT_EDAD_MIN_RETIRO
        defaultPresetLigaShouldNotBeFound("edadMinRetiro.lessThan=" + DEFAULT_EDAD_MIN_RETIRO);

        // Get all the presetLigaList where edadMinRetiro is less than (DEFAULT_EDAD_MIN_RETIRO + 1)
        defaultPresetLigaShouldBeFound("edadMinRetiro.lessThan=" + (DEFAULT_EDAD_MIN_RETIRO + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByEdadMinRetiroIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where edadMinRetiro is greater than DEFAULT_EDAD_MIN_RETIRO
        defaultPresetLigaShouldNotBeFound("edadMinRetiro.greaterThan=" + DEFAULT_EDAD_MIN_RETIRO);

        // Get all the presetLigaList where edadMinRetiro is greater than SMALLER_EDAD_MIN_RETIRO
        defaultPresetLigaShouldBeFound("edadMinRetiro.greaterThan=" + SMALLER_EDAD_MIN_RETIRO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByFactorRetiroIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where factorRetiro equals to DEFAULT_FACTOR_RETIRO
        defaultPresetLigaShouldBeFound("factorRetiro.equals=" + DEFAULT_FACTOR_RETIRO);

        // Get all the presetLigaList where factorRetiro equals to UPDATED_FACTOR_RETIRO
        defaultPresetLigaShouldNotBeFound("factorRetiro.equals=" + UPDATED_FACTOR_RETIRO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByFactorRetiroIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where factorRetiro in DEFAULT_FACTOR_RETIRO or UPDATED_FACTOR_RETIRO
        defaultPresetLigaShouldBeFound("factorRetiro.in=" + DEFAULT_FACTOR_RETIRO + "," + UPDATED_FACTOR_RETIRO);

        // Get all the presetLigaList where factorRetiro equals to UPDATED_FACTOR_RETIRO
        defaultPresetLigaShouldNotBeFound("factorRetiro.in=" + UPDATED_FACTOR_RETIRO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByFactorRetiroIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where factorRetiro is not null
        defaultPresetLigaShouldBeFound("factorRetiro.specified=true");

        // Get all the presetLigaList where factorRetiro is null
        defaultPresetLigaShouldNotBeFound("factorRetiro.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByFactorRetiroIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where factorRetiro is greater than or equal to DEFAULT_FACTOR_RETIRO
        defaultPresetLigaShouldBeFound("factorRetiro.greaterThanOrEqual=" + DEFAULT_FACTOR_RETIRO);

        // Get all the presetLigaList where factorRetiro is greater than or equal to (DEFAULT_FACTOR_RETIRO + 1)
        defaultPresetLigaShouldNotBeFound("factorRetiro.greaterThanOrEqual=" + (DEFAULT_FACTOR_RETIRO + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByFactorRetiroIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where factorRetiro is less than or equal to DEFAULT_FACTOR_RETIRO
        defaultPresetLigaShouldBeFound("factorRetiro.lessThanOrEqual=" + DEFAULT_FACTOR_RETIRO);

        // Get all the presetLigaList where factorRetiro is less than or equal to SMALLER_FACTOR_RETIRO
        defaultPresetLigaShouldNotBeFound("factorRetiro.lessThanOrEqual=" + SMALLER_FACTOR_RETIRO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByFactorRetiroIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where factorRetiro is less than DEFAULT_FACTOR_RETIRO
        defaultPresetLigaShouldNotBeFound("factorRetiro.lessThan=" + DEFAULT_FACTOR_RETIRO);

        // Get all the presetLigaList where factorRetiro is less than (DEFAULT_FACTOR_RETIRO + 1)
        defaultPresetLigaShouldBeFound("factorRetiro.lessThan=" + (DEFAULT_FACTOR_RETIRO + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByFactorRetiroIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where factorRetiro is greater than DEFAULT_FACTOR_RETIRO
        defaultPresetLigaShouldNotBeFound("factorRetiro.greaterThan=" + DEFAULT_FACTOR_RETIRO);

        // Get all the presetLigaList where factorRetiro is greater than SMALLER_FACTOR_RETIRO
        defaultPresetLigaShouldBeFound("factorRetiro.greaterThan=" + SMALLER_FACTOR_RETIRO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByExponenteAnotacionIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where exponenteAnotacion equals to DEFAULT_EXPONENTE_ANOTACION
        defaultPresetLigaShouldBeFound("exponenteAnotacion.equals=" + DEFAULT_EXPONENTE_ANOTACION);

        // Get all the presetLigaList where exponenteAnotacion equals to UPDATED_EXPONENTE_ANOTACION
        defaultPresetLigaShouldNotBeFound("exponenteAnotacion.equals=" + UPDATED_EXPONENTE_ANOTACION);
    }

    @Test
    @Transactional
    void getAllPresetLigasByExponenteAnotacionIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where exponenteAnotacion in DEFAULT_EXPONENTE_ANOTACION or UPDATED_EXPONENTE_ANOTACION
        defaultPresetLigaShouldBeFound("exponenteAnotacion.in=" + DEFAULT_EXPONENTE_ANOTACION + "," + UPDATED_EXPONENTE_ANOTACION);

        // Get all the presetLigaList where exponenteAnotacion equals to UPDATED_EXPONENTE_ANOTACION
        defaultPresetLigaShouldNotBeFound("exponenteAnotacion.in=" + UPDATED_EXPONENTE_ANOTACION);
    }

    @Test
    @Transactional
    void getAllPresetLigasByExponenteAnotacionIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where exponenteAnotacion is not null
        defaultPresetLigaShouldBeFound("exponenteAnotacion.specified=true");

        // Get all the presetLigaList where exponenteAnotacion is null
        defaultPresetLigaShouldNotBeFound("exponenteAnotacion.specified=false");
    }

    @Test
    @Transactional
    void getAllPresetLigasByExponenteAnotacionIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where exponenteAnotacion is greater than or equal to DEFAULT_EXPONENTE_ANOTACION
        defaultPresetLigaShouldBeFound("exponenteAnotacion.greaterThanOrEqual=" + DEFAULT_EXPONENTE_ANOTACION);

        // Get all the presetLigaList where exponenteAnotacion is greater than or equal to (DEFAULT_EXPONENTE_ANOTACION + 1)
        defaultPresetLigaShouldNotBeFound("exponenteAnotacion.greaterThanOrEqual=" + (DEFAULT_EXPONENTE_ANOTACION + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByExponenteAnotacionIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where exponenteAnotacion is less than or equal to DEFAULT_EXPONENTE_ANOTACION
        defaultPresetLigaShouldBeFound("exponenteAnotacion.lessThanOrEqual=" + DEFAULT_EXPONENTE_ANOTACION);

        // Get all the presetLigaList where exponenteAnotacion is less than or equal to SMALLER_EXPONENTE_ANOTACION
        defaultPresetLigaShouldNotBeFound("exponenteAnotacion.lessThanOrEqual=" + SMALLER_EXPONENTE_ANOTACION);
    }

    @Test
    @Transactional
    void getAllPresetLigasByExponenteAnotacionIsLessThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where exponenteAnotacion is less than DEFAULT_EXPONENTE_ANOTACION
        defaultPresetLigaShouldNotBeFound("exponenteAnotacion.lessThan=" + DEFAULT_EXPONENTE_ANOTACION);

        // Get all the presetLigaList where exponenteAnotacion is less than (DEFAULT_EXPONENTE_ANOTACION + 1)
        defaultPresetLigaShouldBeFound("exponenteAnotacion.lessThan=" + (DEFAULT_EXPONENTE_ANOTACION + 1));
    }

    @Test
    @Transactional
    void getAllPresetLigasByExponenteAnotacionIsGreaterThanSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where exponenteAnotacion is greater than DEFAULT_EXPONENTE_ANOTACION
        defaultPresetLigaShouldNotBeFound("exponenteAnotacion.greaterThan=" + DEFAULT_EXPONENTE_ANOTACION);

        // Get all the presetLigaList where exponenteAnotacion is greater than SMALLER_EXPONENTE_ANOTACION
        defaultPresetLigaShouldBeFound("exponenteAnotacion.greaterThan=" + SMALLER_EXPONENTE_ANOTACION);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEsDefectoIsEqualToSomething() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where esDefecto equals to DEFAULT_ES_DEFECTO
        defaultPresetLigaShouldBeFound("esDefecto.equals=" + DEFAULT_ES_DEFECTO);

        // Get all the presetLigaList where esDefecto equals to UPDATED_ES_DEFECTO
        defaultPresetLigaShouldNotBeFound("esDefecto.equals=" + UPDATED_ES_DEFECTO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEsDefectoIsInShouldWork() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where esDefecto in DEFAULT_ES_DEFECTO or UPDATED_ES_DEFECTO
        defaultPresetLigaShouldBeFound("esDefecto.in=" + DEFAULT_ES_DEFECTO + "," + UPDATED_ES_DEFECTO);

        // Get all the presetLigaList where esDefecto equals to UPDATED_ES_DEFECTO
        defaultPresetLigaShouldNotBeFound("esDefecto.in=" + UPDATED_ES_DEFECTO);
    }

    @Test
    @Transactional
    void getAllPresetLigasByEsDefectoIsNullOrNotNull() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        // Get all the presetLigaList where esDefecto is not null
        defaultPresetLigaShouldBeFound("esDefecto.specified=true");

        // Get all the presetLigaList where esDefecto is null
        defaultPresetLigaShouldNotBeFound("esDefecto.specified=false");
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPresetLigaShouldBeFound(String filter) throws Exception {
        restPresetLigaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(presetLiga.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigo").value(hasItem(DEFAULT_CODIGO)))
            .andExpect(jsonPath("$.[*].nombreEs").value(hasItem(DEFAULT_NOMBRE_ES)))
            .andExpect(jsonPath("$.[*].nombreEn").value(hasItem(DEFAULT_NOMBRE_EN)))
            .andExpect(jsonPath("$.[*].numEquipos").value(hasItem(DEFAULT_NUM_EQUIPOS)))
            .andExpect(jsonPath("$.[*].tamanoPlantilla").value(hasItem(DEFAULT_TAMANO_PLANTILLA)))
            .andExpect(jsonPath("$.[*].limiteEstrellas").value(hasItem(DEFAULT_LIMITE_ESTRELLAS)))
            .andExpect(jsonPath("$.[*].rondasDraft").value(hasItem(DEFAULT_RONDAS_DRAFT)))
            .andExpect(jsonPath("$.[*].rookiesExtra").value(hasItem(DEFAULT_ROOKIES_EXTRA)))
            .andExpect(jsonPath("$.[*].minJugadoresPlantilla").value(hasItem(DEFAULT_MIN_JUGADORES_PLANTILLA)))
            .andExpect(jsonPath("$.[*].maxAnosContrato").value(hasItem(DEFAULT_MAX_ANOS_CONTRATO)))
            .andExpect(jsonPath("$.[*].diasMercado").value(hasItem(DEFAULT_DIAS_MERCADO)))
            .andExpect(jsonPath("$.[*].nombreCopaEs").value(hasItem(DEFAULT_NOMBRE_COPA_ES)))
            .andExpect(jsonPath("$.[*].nombreCopaEn").value(hasItem(DEFAULT_NOMBRE_COPA_EN)))
            .andExpect(jsonPath("$.[*].plazasCopa").value(hasItem(DEFAULT_PLAZAS_COPA)))
            .andExpect(jsonPath("$.[*].plazasPlayoffs").value(hasItem(DEFAULT_PLAZAS_PLAYOFFS)))
            .andExpect(jsonPath("$.[*].mejorDePlayoffs").value(hasItem(DEFAULT_MEJOR_DE_PLAYOFFS)))
            .andExpect(jsonPath("$.[*].ajusteNivelJugadores").value(hasItem(DEFAULT_AJUSTE_NIVEL_JUGADORES)))
            .andExpect(jsonPath("$.[*].ajusteNivelRookies").value(hasItem(DEFAULT_AJUSTE_NIVEL_ROOKIES)))
            .andExpect(jsonPath("$.[*].mediaPrimeraEstrella").value(hasItem(DEFAULT_MEDIA_PRIMERA_ESTRELLA)))
            .andExpect(jsonPath("$.[*].mediaPorEstrella").value(hasItem(DEFAULT_MEDIA_POR_ESTRELLA)))
            .andExpect(jsonPath("$.[*].edadFinProgresion").value(hasItem(DEFAULT_EDAD_FIN_PROGRESION)))
            .andExpect(jsonPath("$.[*].edadInicioDeclive").value(hasItem(DEFAULT_EDAD_INICIO_DECLIVE)))
            .andExpect(jsonPath("$.[*].edadMinRetiro").value(hasItem(DEFAULT_EDAD_MIN_RETIRO)))
            .andExpect(jsonPath("$.[*].factorRetiro").value(hasItem(DEFAULT_FACTOR_RETIRO.doubleValue())))
            .andExpect(jsonPath("$.[*].exponenteAnotacion").value(hasItem(DEFAULT_EXPONENTE_ANOTACION.doubleValue())))
            .andExpect(jsonPath("$.[*].esDefecto").value(hasItem(DEFAULT_ES_DEFECTO.booleanValue())));

        // Check, that the count call also returns 1
        restPresetLigaMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPresetLigaShouldNotBeFound(String filter) throws Exception {
        restPresetLigaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPresetLigaMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingPresetLiga() throws Exception {
        // Get the presetLiga
        restPresetLigaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPresetLiga() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        int databaseSizeBeforeUpdate = presetLigaRepository.findAll().size();

        // Update the presetLiga
        PresetLiga updatedPresetLiga = presetLigaRepository.findById(presetLiga.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPresetLiga are not directly saved in db
        em.detach(updatedPresetLiga);
        updatedPresetLiga
            .codigo(UPDATED_CODIGO)
            .nombreEs(UPDATED_NOMBRE_ES)
            .nombreEn(UPDATED_NOMBRE_EN)
            .numEquipos(UPDATED_NUM_EQUIPOS)
            .tamanoPlantilla(UPDATED_TAMANO_PLANTILLA)
            .limiteEstrellas(UPDATED_LIMITE_ESTRELLAS)
            .rondasDraft(UPDATED_RONDAS_DRAFT)
            .rookiesExtra(UPDATED_ROOKIES_EXTRA)
            .minJugadoresPlantilla(UPDATED_MIN_JUGADORES_PLANTILLA)
            .maxAnosContrato(UPDATED_MAX_ANOS_CONTRATO)
            .diasMercado(UPDATED_DIAS_MERCADO)
            .nombreCopaEs(UPDATED_NOMBRE_COPA_ES)
            .nombreCopaEn(UPDATED_NOMBRE_COPA_EN)
            .plazasCopa(UPDATED_PLAZAS_COPA)
            .plazasPlayoffs(UPDATED_PLAZAS_PLAYOFFS)
            .mejorDePlayoffs(UPDATED_MEJOR_DE_PLAYOFFS)
            .ajusteNivelJugadores(UPDATED_AJUSTE_NIVEL_JUGADORES)
            .ajusteNivelRookies(UPDATED_AJUSTE_NIVEL_ROOKIES)
            .mediaPrimeraEstrella(UPDATED_MEDIA_PRIMERA_ESTRELLA)
            .mediaPorEstrella(UPDATED_MEDIA_POR_ESTRELLA)
            .edadFinProgresion(UPDATED_EDAD_FIN_PROGRESION)
            .edadInicioDeclive(UPDATED_EDAD_INICIO_DECLIVE)
            .edadMinRetiro(UPDATED_EDAD_MIN_RETIRO)
            .factorRetiro(UPDATED_FACTOR_RETIRO)
            .exponenteAnotacion(UPDATED_EXPONENTE_ANOTACION)
            .esDefecto(UPDATED_ES_DEFECTO);
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(updatedPresetLiga);

        restPresetLigaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, presetLigaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(presetLigaDTO))
            )
            .andExpect(status().isOk());

        // Validate the PresetLiga in the database
        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeUpdate);
        PresetLiga testPresetLiga = presetLigaList.get(presetLigaList.size() - 1);
        assertThat(testPresetLiga.getCodigo()).isEqualTo(UPDATED_CODIGO);
        assertThat(testPresetLiga.getNombreEs()).isEqualTo(UPDATED_NOMBRE_ES);
        assertThat(testPresetLiga.getNombreEn()).isEqualTo(UPDATED_NOMBRE_EN);
        assertThat(testPresetLiga.getNumEquipos()).isEqualTo(UPDATED_NUM_EQUIPOS);
        assertThat(testPresetLiga.getTamanoPlantilla()).isEqualTo(UPDATED_TAMANO_PLANTILLA);
        assertThat(testPresetLiga.getLimiteEstrellas()).isEqualTo(UPDATED_LIMITE_ESTRELLAS);
        assertThat(testPresetLiga.getRondasDraft()).isEqualTo(UPDATED_RONDAS_DRAFT);
        assertThat(testPresetLiga.getRookiesExtra()).isEqualTo(UPDATED_ROOKIES_EXTRA);
        assertThat(testPresetLiga.getMinJugadoresPlantilla()).isEqualTo(UPDATED_MIN_JUGADORES_PLANTILLA);
        assertThat(testPresetLiga.getMaxAnosContrato()).isEqualTo(UPDATED_MAX_ANOS_CONTRATO);
        assertThat(testPresetLiga.getDiasMercado()).isEqualTo(UPDATED_DIAS_MERCADO);
        assertThat(testPresetLiga.getNombreCopaEs()).isEqualTo(UPDATED_NOMBRE_COPA_ES);
        assertThat(testPresetLiga.getNombreCopaEn()).isEqualTo(UPDATED_NOMBRE_COPA_EN);
        assertThat(testPresetLiga.getPlazasCopa()).isEqualTo(UPDATED_PLAZAS_COPA);
        assertThat(testPresetLiga.getPlazasPlayoffs()).isEqualTo(UPDATED_PLAZAS_PLAYOFFS);
        assertThat(testPresetLiga.getMejorDePlayoffs()).isEqualTo(UPDATED_MEJOR_DE_PLAYOFFS);
        assertThat(testPresetLiga.getAjusteNivelJugadores()).isEqualTo(UPDATED_AJUSTE_NIVEL_JUGADORES);
        assertThat(testPresetLiga.getAjusteNivelRookies()).isEqualTo(UPDATED_AJUSTE_NIVEL_ROOKIES);
        assertThat(testPresetLiga.getMediaPrimeraEstrella()).isEqualTo(UPDATED_MEDIA_PRIMERA_ESTRELLA);
        assertThat(testPresetLiga.getMediaPorEstrella()).isEqualTo(UPDATED_MEDIA_POR_ESTRELLA);
        assertThat(testPresetLiga.getEdadFinProgresion()).isEqualTo(UPDATED_EDAD_FIN_PROGRESION);
        assertThat(testPresetLiga.getEdadInicioDeclive()).isEqualTo(UPDATED_EDAD_INICIO_DECLIVE);
        assertThat(testPresetLiga.getEdadMinRetiro()).isEqualTo(UPDATED_EDAD_MIN_RETIRO);
        assertThat(testPresetLiga.getFactorRetiro()).isEqualTo(UPDATED_FACTOR_RETIRO);
        assertThat(testPresetLiga.getExponenteAnotacion()).isEqualTo(UPDATED_EXPONENTE_ANOTACION);
        assertThat(testPresetLiga.getEsDefecto()).isEqualTo(UPDATED_ES_DEFECTO);
    }

    @Test
    @Transactional
    void putNonExistingPresetLiga() throws Exception {
        int databaseSizeBeforeUpdate = presetLigaRepository.findAll().size();
        presetLiga.setId(longCount.incrementAndGet());

        // Create the PresetLiga
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPresetLigaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, presetLigaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(presetLigaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PresetLiga in the database
        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPresetLiga() throws Exception {
        int databaseSizeBeforeUpdate = presetLigaRepository.findAll().size();
        presetLiga.setId(longCount.incrementAndGet());

        // Create the PresetLiga
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPresetLigaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(presetLigaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PresetLiga in the database
        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPresetLiga() throws Exception {
        int databaseSizeBeforeUpdate = presetLigaRepository.findAll().size();
        presetLiga.setId(longCount.incrementAndGet());

        // Create the PresetLiga
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPresetLigaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(presetLigaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PresetLiga in the database
        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePresetLigaWithPatch() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        int databaseSizeBeforeUpdate = presetLigaRepository.findAll().size();

        // Update the presetLiga using partial update
        PresetLiga partialUpdatedPresetLiga = new PresetLiga();
        partialUpdatedPresetLiga.setId(presetLiga.getId());

        partialUpdatedPresetLiga
            .codigo(UPDATED_CODIGO)
            .nombreEn(UPDATED_NOMBRE_EN)
            .numEquipos(UPDATED_NUM_EQUIPOS)
            .limiteEstrellas(UPDATED_LIMITE_ESTRELLAS)
            .rondasDraft(UPDATED_RONDAS_DRAFT)
            .nombreCopaEs(UPDATED_NOMBRE_COPA_ES)
            .ajusteNivelJugadores(UPDATED_AJUSTE_NIVEL_JUGADORES)
            .ajusteNivelRookies(UPDATED_AJUSTE_NIVEL_ROOKIES)
            .edadInicioDeclive(UPDATED_EDAD_INICIO_DECLIVE)
            .edadMinRetiro(UPDATED_EDAD_MIN_RETIRO)
            .exponenteAnotacion(UPDATED_EXPONENTE_ANOTACION)
            .esDefecto(UPDATED_ES_DEFECTO);

        restPresetLigaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPresetLiga.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedPresetLiga))
            )
            .andExpect(status().isOk());

        // Validate the PresetLiga in the database
        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeUpdate);
        PresetLiga testPresetLiga = presetLigaList.get(presetLigaList.size() - 1);
        assertThat(testPresetLiga.getCodigo()).isEqualTo(UPDATED_CODIGO);
        assertThat(testPresetLiga.getNombreEs()).isEqualTo(DEFAULT_NOMBRE_ES);
        assertThat(testPresetLiga.getNombreEn()).isEqualTo(UPDATED_NOMBRE_EN);
        assertThat(testPresetLiga.getNumEquipos()).isEqualTo(UPDATED_NUM_EQUIPOS);
        assertThat(testPresetLiga.getTamanoPlantilla()).isEqualTo(DEFAULT_TAMANO_PLANTILLA);
        assertThat(testPresetLiga.getLimiteEstrellas()).isEqualTo(UPDATED_LIMITE_ESTRELLAS);
        assertThat(testPresetLiga.getRondasDraft()).isEqualTo(UPDATED_RONDAS_DRAFT);
        assertThat(testPresetLiga.getRookiesExtra()).isEqualTo(DEFAULT_ROOKIES_EXTRA);
        assertThat(testPresetLiga.getMinJugadoresPlantilla()).isEqualTo(DEFAULT_MIN_JUGADORES_PLANTILLA);
        assertThat(testPresetLiga.getMaxAnosContrato()).isEqualTo(DEFAULT_MAX_ANOS_CONTRATO);
        assertThat(testPresetLiga.getDiasMercado()).isEqualTo(DEFAULT_DIAS_MERCADO);
        assertThat(testPresetLiga.getNombreCopaEs()).isEqualTo(UPDATED_NOMBRE_COPA_ES);
        assertThat(testPresetLiga.getNombreCopaEn()).isEqualTo(DEFAULT_NOMBRE_COPA_EN);
        assertThat(testPresetLiga.getPlazasCopa()).isEqualTo(DEFAULT_PLAZAS_COPA);
        assertThat(testPresetLiga.getPlazasPlayoffs()).isEqualTo(DEFAULT_PLAZAS_PLAYOFFS);
        assertThat(testPresetLiga.getMejorDePlayoffs()).isEqualTo(DEFAULT_MEJOR_DE_PLAYOFFS);
        assertThat(testPresetLiga.getAjusteNivelJugadores()).isEqualTo(UPDATED_AJUSTE_NIVEL_JUGADORES);
        assertThat(testPresetLiga.getAjusteNivelRookies()).isEqualTo(UPDATED_AJUSTE_NIVEL_ROOKIES);
        assertThat(testPresetLiga.getMediaPrimeraEstrella()).isEqualTo(DEFAULT_MEDIA_PRIMERA_ESTRELLA);
        assertThat(testPresetLiga.getMediaPorEstrella()).isEqualTo(DEFAULT_MEDIA_POR_ESTRELLA);
        assertThat(testPresetLiga.getEdadFinProgresion()).isEqualTo(DEFAULT_EDAD_FIN_PROGRESION);
        assertThat(testPresetLiga.getEdadInicioDeclive()).isEqualTo(UPDATED_EDAD_INICIO_DECLIVE);
        assertThat(testPresetLiga.getEdadMinRetiro()).isEqualTo(UPDATED_EDAD_MIN_RETIRO);
        assertThat(testPresetLiga.getFactorRetiro()).isEqualTo(DEFAULT_FACTOR_RETIRO);
        assertThat(testPresetLiga.getExponenteAnotacion()).isEqualTo(UPDATED_EXPONENTE_ANOTACION);
        assertThat(testPresetLiga.getEsDefecto()).isEqualTo(UPDATED_ES_DEFECTO);
    }

    @Test
    @Transactional
    void fullUpdatePresetLigaWithPatch() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        int databaseSizeBeforeUpdate = presetLigaRepository.findAll().size();

        // Update the presetLiga using partial update
        PresetLiga partialUpdatedPresetLiga = new PresetLiga();
        partialUpdatedPresetLiga.setId(presetLiga.getId());

        partialUpdatedPresetLiga
            .codigo(UPDATED_CODIGO)
            .nombreEs(UPDATED_NOMBRE_ES)
            .nombreEn(UPDATED_NOMBRE_EN)
            .numEquipos(UPDATED_NUM_EQUIPOS)
            .tamanoPlantilla(UPDATED_TAMANO_PLANTILLA)
            .limiteEstrellas(UPDATED_LIMITE_ESTRELLAS)
            .rondasDraft(UPDATED_RONDAS_DRAFT)
            .rookiesExtra(UPDATED_ROOKIES_EXTRA)
            .minJugadoresPlantilla(UPDATED_MIN_JUGADORES_PLANTILLA)
            .maxAnosContrato(UPDATED_MAX_ANOS_CONTRATO)
            .diasMercado(UPDATED_DIAS_MERCADO)
            .nombreCopaEs(UPDATED_NOMBRE_COPA_ES)
            .nombreCopaEn(UPDATED_NOMBRE_COPA_EN)
            .plazasCopa(UPDATED_PLAZAS_COPA)
            .plazasPlayoffs(UPDATED_PLAZAS_PLAYOFFS)
            .mejorDePlayoffs(UPDATED_MEJOR_DE_PLAYOFFS)
            .ajusteNivelJugadores(UPDATED_AJUSTE_NIVEL_JUGADORES)
            .ajusteNivelRookies(UPDATED_AJUSTE_NIVEL_ROOKIES)
            .mediaPrimeraEstrella(UPDATED_MEDIA_PRIMERA_ESTRELLA)
            .mediaPorEstrella(UPDATED_MEDIA_POR_ESTRELLA)
            .edadFinProgresion(UPDATED_EDAD_FIN_PROGRESION)
            .edadInicioDeclive(UPDATED_EDAD_INICIO_DECLIVE)
            .edadMinRetiro(UPDATED_EDAD_MIN_RETIRO)
            .factorRetiro(UPDATED_FACTOR_RETIRO)
            .exponenteAnotacion(UPDATED_EXPONENTE_ANOTACION)
            .esDefecto(UPDATED_ES_DEFECTO);

        restPresetLigaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPresetLiga.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedPresetLiga))
            )
            .andExpect(status().isOk());

        // Validate the PresetLiga in the database
        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeUpdate);
        PresetLiga testPresetLiga = presetLigaList.get(presetLigaList.size() - 1);
        assertThat(testPresetLiga.getCodigo()).isEqualTo(UPDATED_CODIGO);
        assertThat(testPresetLiga.getNombreEs()).isEqualTo(UPDATED_NOMBRE_ES);
        assertThat(testPresetLiga.getNombreEn()).isEqualTo(UPDATED_NOMBRE_EN);
        assertThat(testPresetLiga.getNumEquipos()).isEqualTo(UPDATED_NUM_EQUIPOS);
        assertThat(testPresetLiga.getTamanoPlantilla()).isEqualTo(UPDATED_TAMANO_PLANTILLA);
        assertThat(testPresetLiga.getLimiteEstrellas()).isEqualTo(UPDATED_LIMITE_ESTRELLAS);
        assertThat(testPresetLiga.getRondasDraft()).isEqualTo(UPDATED_RONDAS_DRAFT);
        assertThat(testPresetLiga.getRookiesExtra()).isEqualTo(UPDATED_ROOKIES_EXTRA);
        assertThat(testPresetLiga.getMinJugadoresPlantilla()).isEqualTo(UPDATED_MIN_JUGADORES_PLANTILLA);
        assertThat(testPresetLiga.getMaxAnosContrato()).isEqualTo(UPDATED_MAX_ANOS_CONTRATO);
        assertThat(testPresetLiga.getDiasMercado()).isEqualTo(UPDATED_DIAS_MERCADO);
        assertThat(testPresetLiga.getNombreCopaEs()).isEqualTo(UPDATED_NOMBRE_COPA_ES);
        assertThat(testPresetLiga.getNombreCopaEn()).isEqualTo(UPDATED_NOMBRE_COPA_EN);
        assertThat(testPresetLiga.getPlazasCopa()).isEqualTo(UPDATED_PLAZAS_COPA);
        assertThat(testPresetLiga.getPlazasPlayoffs()).isEqualTo(UPDATED_PLAZAS_PLAYOFFS);
        assertThat(testPresetLiga.getMejorDePlayoffs()).isEqualTo(UPDATED_MEJOR_DE_PLAYOFFS);
        assertThat(testPresetLiga.getAjusteNivelJugadores()).isEqualTo(UPDATED_AJUSTE_NIVEL_JUGADORES);
        assertThat(testPresetLiga.getAjusteNivelRookies()).isEqualTo(UPDATED_AJUSTE_NIVEL_ROOKIES);
        assertThat(testPresetLiga.getMediaPrimeraEstrella()).isEqualTo(UPDATED_MEDIA_PRIMERA_ESTRELLA);
        assertThat(testPresetLiga.getMediaPorEstrella()).isEqualTo(UPDATED_MEDIA_POR_ESTRELLA);
        assertThat(testPresetLiga.getEdadFinProgresion()).isEqualTo(UPDATED_EDAD_FIN_PROGRESION);
        assertThat(testPresetLiga.getEdadInicioDeclive()).isEqualTo(UPDATED_EDAD_INICIO_DECLIVE);
        assertThat(testPresetLiga.getEdadMinRetiro()).isEqualTo(UPDATED_EDAD_MIN_RETIRO);
        assertThat(testPresetLiga.getFactorRetiro()).isEqualTo(UPDATED_FACTOR_RETIRO);
        assertThat(testPresetLiga.getExponenteAnotacion()).isEqualTo(UPDATED_EXPONENTE_ANOTACION);
        assertThat(testPresetLiga.getEsDefecto()).isEqualTo(UPDATED_ES_DEFECTO);
    }

    @Test
    @Transactional
    void patchNonExistingPresetLiga() throws Exception {
        int databaseSizeBeforeUpdate = presetLigaRepository.findAll().size();
        presetLiga.setId(longCount.incrementAndGet());

        // Create the PresetLiga
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPresetLigaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, presetLigaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(presetLigaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PresetLiga in the database
        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPresetLiga() throws Exception {
        int databaseSizeBeforeUpdate = presetLigaRepository.findAll().size();
        presetLiga.setId(longCount.incrementAndGet());

        // Create the PresetLiga
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPresetLigaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(presetLigaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PresetLiga in the database
        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPresetLiga() throws Exception {
        int databaseSizeBeforeUpdate = presetLigaRepository.findAll().size();
        presetLiga.setId(longCount.incrementAndGet());

        // Create the PresetLiga
        PresetLigaDTO presetLigaDTO = presetLigaMapper.toDto(presetLiga);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPresetLigaMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(presetLigaDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the PresetLiga in the database
        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePresetLiga() throws Exception {
        // Initialize the database
        presetLigaRepository.saveAndFlush(presetLiga);

        int databaseSizeBeforeDelete = presetLigaRepository.findAll().size();

        // Delete the presetLiga
        restPresetLigaMockMvc
            .perform(delete(ENTITY_API_URL_ID, presetLiga.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<PresetLiga> presetLigaList = presetLigaRepository.findAll();
        assertThat(presetLigaList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
