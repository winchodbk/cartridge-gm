package es.winchodbk.cartridgegm.web.rest;

import es.winchodbk.cartridgegm.repository.ApodoEquipoRepository;
import es.winchodbk.cartridgegm.service.ApodoEquipoQueryService;
import es.winchodbk.cartridgegm.service.ApodoEquipoService;
import es.winchodbk.cartridgegm.service.criteria.ApodoEquipoCriteria;
import es.winchodbk.cartridgegm.service.dto.ApodoEquipoDTO;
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
 * REST controller for managing {@link es.winchodbk.cartridgegm.domain.ApodoEquipo}.
 */
@RestController
@RequestMapping("/api/apodo-equipos")
public class ApodoEquipoResource {

    private final Logger log = LoggerFactory.getLogger(ApodoEquipoResource.class);

    private static final String ENTITY_NAME = "apodoEquipo";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ApodoEquipoService apodoEquipoService;

    private final ApodoEquipoRepository apodoEquipoRepository;

    private final ApodoEquipoQueryService apodoEquipoQueryService;

    public ApodoEquipoResource(
        ApodoEquipoService apodoEquipoService,
        ApodoEquipoRepository apodoEquipoRepository,
        ApodoEquipoQueryService apodoEquipoQueryService
    ) {
        this.apodoEquipoService = apodoEquipoService;
        this.apodoEquipoRepository = apodoEquipoRepository;
        this.apodoEquipoQueryService = apodoEquipoQueryService;
    }

    /**
     * {@code POST  /apodo-equipos} : Create a new apodoEquipo.
     *
     * @param apodoEquipoDTO the apodoEquipoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new apodoEquipoDTO, or with status {@code 400 (Bad Request)} if the apodoEquipo has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ApodoEquipoDTO> createApodoEquipo(@Valid @RequestBody ApodoEquipoDTO apodoEquipoDTO) throws URISyntaxException {
        log.debug("REST request to save ApodoEquipo : {}", apodoEquipoDTO);
        if (apodoEquipoDTO.getId() != null) {
            throw new BadRequestAlertException("A new apodoEquipo cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ApodoEquipoDTO result = apodoEquipoService.save(apodoEquipoDTO);
        return ResponseEntity
            .created(new URI("/api/apodo-equipos/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /apodo-equipos/:id} : Updates an existing apodoEquipo.
     *
     * @param id the id of the apodoEquipoDTO to save.
     * @param apodoEquipoDTO the apodoEquipoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated apodoEquipoDTO,
     * or with status {@code 400 (Bad Request)} if the apodoEquipoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the apodoEquipoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApodoEquipoDTO> updateApodoEquipo(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ApodoEquipoDTO apodoEquipoDTO
    ) throws URISyntaxException {
        log.debug("REST request to update ApodoEquipo : {}, {}", id, apodoEquipoDTO);
        if (apodoEquipoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, apodoEquipoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!apodoEquipoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ApodoEquipoDTO result = apodoEquipoService.update(apodoEquipoDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, apodoEquipoDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /apodo-equipos/:id} : Partial updates given fields of an existing apodoEquipo, field will ignore if it is null
     *
     * @param id the id of the apodoEquipoDTO to save.
     * @param apodoEquipoDTO the apodoEquipoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated apodoEquipoDTO,
     * or with status {@code 400 (Bad Request)} if the apodoEquipoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the apodoEquipoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the apodoEquipoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ApodoEquipoDTO> partialUpdateApodoEquipo(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ApodoEquipoDTO apodoEquipoDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update ApodoEquipo partially : {}, {}", id, apodoEquipoDTO);
        if (apodoEquipoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, apodoEquipoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!apodoEquipoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ApodoEquipoDTO> result = apodoEquipoService.partialUpdate(apodoEquipoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, apodoEquipoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /apodo-equipos} : get all the apodoEquipos.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of apodoEquipos in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ApodoEquipoDTO>> getAllApodoEquipos(
        ApodoEquipoCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get ApodoEquipos by criteria: {}", criteria);

        Page<ApodoEquipoDTO> page = apodoEquipoQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /apodo-equipos/count} : count all the apodoEquipos.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countApodoEquipos(ApodoEquipoCriteria criteria) {
        log.debug("REST request to count ApodoEquipos by criteria: {}", criteria);
        return ResponseEntity.ok().body(apodoEquipoQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /apodo-equipos/:id} : get the "id" apodoEquipo.
     *
     * @param id the id of the apodoEquipoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the apodoEquipoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApodoEquipoDTO> getApodoEquipo(@PathVariable("id") Long id) {
        log.debug("REST request to get ApodoEquipo : {}", id);
        Optional<ApodoEquipoDTO> apodoEquipoDTO = apodoEquipoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(apodoEquipoDTO);
    }

    /**
     * {@code DELETE  /apodo-equipos/:id} : delete the "id" apodoEquipo.
     *
     * @param id the id of the apodoEquipoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApodoEquipo(@PathVariable("id") Long id) {
        log.debug("REST request to delete ApodoEquipo : {}", id);
        apodoEquipoService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
