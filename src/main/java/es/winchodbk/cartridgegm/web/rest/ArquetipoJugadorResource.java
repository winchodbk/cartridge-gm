package es.winchodbk.cartridgegm.web.rest;

import es.winchodbk.cartridgegm.repository.ArquetipoJugadorRepository;
import es.winchodbk.cartridgegm.service.ArquetipoJugadorQueryService;
import es.winchodbk.cartridgegm.service.ArquetipoJugadorService;
import es.winchodbk.cartridgegm.service.criteria.ArquetipoJugadorCriteria;
import es.winchodbk.cartridgegm.service.dto.ArquetipoJugadorDTO;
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
 * REST controller for managing {@link es.winchodbk.cartridgegm.domain.ArquetipoJugador}.
 */
@RestController
@RequestMapping("/api/arquetipo-jugadors")
public class ArquetipoJugadorResource {

    private final Logger log = LoggerFactory.getLogger(ArquetipoJugadorResource.class);

    private static final String ENTITY_NAME = "arquetipoJugador";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ArquetipoJugadorService arquetipoJugadorService;

    private final ArquetipoJugadorRepository arquetipoJugadorRepository;

    private final ArquetipoJugadorQueryService arquetipoJugadorQueryService;

    public ArquetipoJugadorResource(
        ArquetipoJugadorService arquetipoJugadorService,
        ArquetipoJugadorRepository arquetipoJugadorRepository,
        ArquetipoJugadorQueryService arquetipoJugadorQueryService
    ) {
        this.arquetipoJugadorService = arquetipoJugadorService;
        this.arquetipoJugadorRepository = arquetipoJugadorRepository;
        this.arquetipoJugadorQueryService = arquetipoJugadorQueryService;
    }

    /**
     * {@code POST  /arquetipo-jugadors} : Create a new arquetipoJugador.
     *
     * @param arquetipoJugadorDTO the arquetipoJugadorDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new arquetipoJugadorDTO, or with status {@code 400 (Bad Request)} if the arquetipoJugador has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ArquetipoJugadorDTO> createArquetipoJugador(@Valid @RequestBody ArquetipoJugadorDTO arquetipoJugadorDTO)
        throws URISyntaxException {
        log.debug("REST request to save ArquetipoJugador : {}", arquetipoJugadorDTO);
        if (arquetipoJugadorDTO.getId() != null) {
            throw new BadRequestAlertException("A new arquetipoJugador cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ArquetipoJugadorDTO result = arquetipoJugadorService.save(arquetipoJugadorDTO);
        return ResponseEntity
            .created(new URI("/api/arquetipo-jugadors/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /arquetipo-jugadors/:id} : Updates an existing arquetipoJugador.
     *
     * @param id the id of the arquetipoJugadorDTO to save.
     * @param arquetipoJugadorDTO the arquetipoJugadorDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated arquetipoJugadorDTO,
     * or with status {@code 400 (Bad Request)} if the arquetipoJugadorDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the arquetipoJugadorDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ArquetipoJugadorDTO> updateArquetipoJugador(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ArquetipoJugadorDTO arquetipoJugadorDTO
    ) throws URISyntaxException {
        log.debug("REST request to update ArquetipoJugador : {}, {}", id, arquetipoJugadorDTO);
        if (arquetipoJugadorDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, arquetipoJugadorDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!arquetipoJugadorRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ArquetipoJugadorDTO result = arquetipoJugadorService.update(arquetipoJugadorDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, arquetipoJugadorDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /arquetipo-jugadors/:id} : Partial updates given fields of an existing arquetipoJugador, field will ignore if it is null
     *
     * @param id the id of the arquetipoJugadorDTO to save.
     * @param arquetipoJugadorDTO the arquetipoJugadorDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated arquetipoJugadorDTO,
     * or with status {@code 400 (Bad Request)} if the arquetipoJugadorDTO is not valid,
     * or with status {@code 404 (Not Found)} if the arquetipoJugadorDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the arquetipoJugadorDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ArquetipoJugadorDTO> partialUpdateArquetipoJugador(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ArquetipoJugadorDTO arquetipoJugadorDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update ArquetipoJugador partially : {}, {}", id, arquetipoJugadorDTO);
        if (arquetipoJugadorDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, arquetipoJugadorDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!arquetipoJugadorRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ArquetipoJugadorDTO> result = arquetipoJugadorService.partialUpdate(arquetipoJugadorDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, arquetipoJugadorDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /arquetipo-jugadors} : get all the arquetipoJugadors.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of arquetipoJugadors in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ArquetipoJugadorDTO>> getAllArquetipoJugadors(
        ArquetipoJugadorCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get ArquetipoJugadors by criteria: {}", criteria);

        Page<ArquetipoJugadorDTO> page = arquetipoJugadorQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /arquetipo-jugadors/count} : count all the arquetipoJugadors.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countArquetipoJugadors(ArquetipoJugadorCriteria criteria) {
        log.debug("REST request to count ArquetipoJugadors by criteria: {}", criteria);
        return ResponseEntity.ok().body(arquetipoJugadorQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /arquetipo-jugadors/:id} : get the "id" arquetipoJugador.
     *
     * @param id the id of the arquetipoJugadorDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the arquetipoJugadorDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ArquetipoJugadorDTO> getArquetipoJugador(@PathVariable("id") Long id) {
        log.debug("REST request to get ArquetipoJugador : {}", id);
        Optional<ArquetipoJugadorDTO> arquetipoJugadorDTO = arquetipoJugadorService.findOne(id);
        return ResponseUtil.wrapOrNotFound(arquetipoJugadorDTO);
    }

    /**
     * {@code DELETE  /arquetipo-jugadors/:id} : delete the "id" arquetipoJugador.
     *
     * @param id the id of the arquetipoJugadorDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArquetipoJugador(@PathVariable("id") Long id) {
        log.debug("REST request to delete ArquetipoJugador : {}", id);
        arquetipoJugadorService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
