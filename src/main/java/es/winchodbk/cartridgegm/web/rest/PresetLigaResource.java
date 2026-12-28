package es.winchodbk.cartridgegm.web.rest;

import es.winchodbk.cartridgegm.repository.PresetLigaRepository;
import es.winchodbk.cartridgegm.service.PresetLigaQueryService;
import es.winchodbk.cartridgegm.service.PresetLigaService;
import es.winchodbk.cartridgegm.service.criteria.PresetLigaCriteria;
import es.winchodbk.cartridgegm.service.dto.PresetLigaDTO;
import es.winchodbk.cartridgegm.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link es.winchodbk.cartridgegm.domain.PresetLiga}.
 */
@RestController
@RequestMapping("/api/preset-ligas")
public class PresetLigaResource {

    private final Logger log = LoggerFactory.getLogger(PresetLigaResource.class);

    private static final String ENTITY_NAME = "presetLiga";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final PresetLigaService presetLigaService;

    private final PresetLigaRepository presetLigaRepository;

    private final PresetLigaQueryService presetLigaQueryService;

    public PresetLigaResource(
        PresetLigaService presetLigaService,
        PresetLigaRepository presetLigaRepository,
        PresetLigaQueryService presetLigaQueryService
    ) {
        this.presetLigaService = presetLigaService;
        this.presetLigaRepository = presetLigaRepository;
        this.presetLigaQueryService = presetLigaQueryService;
    }

    /**
     * {@code POST  /preset-ligas} : Create a new presetLiga.
     *
     * @param presetLigaDTO the presetLigaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new presetLigaDTO, or with status {@code 400 (Bad Request)} if the presetLiga has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PresetLigaDTO> createPresetLiga(@Valid @RequestBody PresetLigaDTO presetLigaDTO) throws URISyntaxException {
        log.debug("REST request to save PresetLiga : {}", presetLigaDTO);
        if (presetLigaDTO.getId() != null) {
            throw new BadRequestAlertException("A new presetLiga cannot already have an ID", ENTITY_NAME, "idexists");
        }
        PresetLigaDTO result = presetLigaService.save(presetLigaDTO);
        return ResponseEntity
            .created(new URI("/api/preset-ligas/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /preset-ligas/:id} : Updates an existing presetLiga.
     *
     * @param id the id of the presetLigaDTO to save.
     * @param presetLigaDTO the presetLigaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated presetLigaDTO,
     * or with status {@code 400 (Bad Request)} if the presetLigaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the presetLigaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PresetLigaDTO> updatePresetLiga(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody PresetLigaDTO presetLigaDTO
    ) throws URISyntaxException {
        log.debug("REST request to update PresetLiga : {}, {}", id, presetLigaDTO);
        if (presetLigaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, presetLigaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!presetLigaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        PresetLigaDTO result = presetLigaService.update(presetLigaDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, presetLigaDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /preset-ligas/:id} : Partial updates given fields of an existing presetLiga, field will ignore if it is null
     *
     * @param id the id of the presetLigaDTO to save.
     * @param presetLigaDTO the presetLigaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated presetLigaDTO,
     * or with status {@code 400 (Bad Request)} if the presetLigaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the presetLigaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the presetLigaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PresetLigaDTO> partialUpdatePresetLiga(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody PresetLigaDTO presetLigaDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update PresetLiga partially : {}, {}", id, presetLigaDTO);
        if (presetLigaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, presetLigaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!presetLigaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PresetLigaDTO> result = presetLigaService.partialUpdate(presetLigaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, presetLigaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /preset-ligas} : get all the presetLigas.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of presetLigas in body.
     */
    @GetMapping("")
    public ResponseEntity<List<PresetLigaDTO>> getAllPresetLigas(
        PresetLigaCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get PresetLigas by criteria: {}", criteria);

        Page<PresetLigaDTO> page = presetLigaQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /preset-ligas/count} : count all the presetLigas.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countPresetLigas(PresetLigaCriteria criteria) {
        log.debug("REST request to count PresetLigas by criteria: {}", criteria);
        return ResponseEntity.ok().body(presetLigaQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /preset-ligas/:id} : get the "id" presetLiga.
     *
     * @param id the id of the presetLigaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the presetLigaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PresetLigaDTO> getPresetLiga(@PathVariable("id") Long id) {
        log.debug("REST request to get PresetLiga : {}", id);
        Optional<PresetLigaDTO> presetLigaDTO = presetLigaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(presetLigaDTO);
    }

    /**
     * {@code DELETE  /preset-ligas/:id} : delete the "id" presetLiga.
     *
     * @param id the id of the presetLigaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePresetLiga(@PathVariable("id") Long id) {
        log.debug("REST request to delete PresetLiga : {}", id);
        presetLigaService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
