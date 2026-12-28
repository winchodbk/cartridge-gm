package es.winchodbk.cartridgegm.web.rest;

import es.winchodbk.cartridgegm.repository.LesionRepository;
import es.winchodbk.cartridgegm.service.LesionQueryService;
import es.winchodbk.cartridgegm.service.LesionService;
import es.winchodbk.cartridgegm.service.criteria.LesionCriteria;
import es.winchodbk.cartridgegm.service.dto.LesionDTO;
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
 * REST controller for managing {@link es.winchodbk.cartridgegm.domain.Lesion}.
 */
@RestController
@RequestMapping("/api/lesions")
public class LesionResource {

    private final Logger log = LoggerFactory.getLogger(LesionResource.class);

    private static final String ENTITY_NAME = "lesion";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final LesionService lesionService;

    private final LesionRepository lesionRepository;

    private final LesionQueryService lesionQueryService;

    public LesionResource(LesionService lesionService, LesionRepository lesionRepository, LesionQueryService lesionQueryService) {
        this.lesionService = lesionService;
        this.lesionRepository = lesionRepository;
        this.lesionQueryService = lesionQueryService;
    }

    /**
     * {@code POST  /lesions} : Create a new lesion.
     *
     * @param lesionDTO the lesionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new lesionDTO, or with status {@code 400 (Bad Request)} if the lesion has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<LesionDTO> createLesion(@Valid @RequestBody LesionDTO lesionDTO) throws URISyntaxException {
        log.debug("REST request to save Lesion : {}", lesionDTO);
        if (lesionDTO.getId() != null) {
            throw new BadRequestAlertException("A new lesion cannot already have an ID", ENTITY_NAME, "idexists");
        }
        LesionDTO result = lesionService.save(lesionDTO);
        return ResponseEntity
            .created(new URI("/api/lesions/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /lesions/:id} : Updates an existing lesion.
     *
     * @param id the id of the lesionDTO to save.
     * @param lesionDTO the lesionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lesionDTO,
     * or with status {@code 400 (Bad Request)} if the lesionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the lesionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<LesionDTO> updateLesion(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody LesionDTO lesionDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Lesion : {}, {}", id, lesionDTO);
        if (lesionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lesionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lesionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        LesionDTO result = lesionService.update(lesionDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, lesionDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /lesions/:id} : Partial updates given fields of an existing lesion, field will ignore if it is null
     *
     * @param id the id of the lesionDTO to save.
     * @param lesionDTO the lesionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lesionDTO,
     * or with status {@code 400 (Bad Request)} if the lesionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the lesionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the lesionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<LesionDTO> partialUpdateLesion(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody LesionDTO lesionDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Lesion partially : {}, {}", id, lesionDTO);
        if (lesionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lesionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lesionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<LesionDTO> result = lesionService.partialUpdate(lesionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, lesionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /lesions} : get all the lesions.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of lesions in body.
     */
    @GetMapping("")
    public ResponseEntity<List<LesionDTO>> getAllLesions(
        LesionCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Lesions by criteria: {}", criteria);

        Page<LesionDTO> page = lesionQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /lesions/count} : count all the lesions.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countLesions(LesionCriteria criteria) {
        log.debug("REST request to count Lesions by criteria: {}", criteria);
        return ResponseEntity.ok().body(lesionQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /lesions/:id} : get the "id" lesion.
     *
     * @param id the id of the lesionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the lesionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<LesionDTO> getLesion(@PathVariable("id") Long id) {
        log.debug("REST request to get Lesion : {}", id);
        Optional<LesionDTO> lesionDTO = lesionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(lesionDTO);
    }

    /**
     * {@code DELETE  /lesions/:id} : delete the "id" lesion.
     *
     * @param id the id of the lesionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLesion(@PathVariable("id") Long id) {
        log.debug("REST request to delete Lesion : {}", id);
        lesionService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
