package es.winchodbk.cartridgegm.web.rest;

import es.winchodbk.cartridgegm.repository.ApellidoRepository;
import es.winchodbk.cartridgegm.service.ApellidoQueryService;
import es.winchodbk.cartridgegm.service.ApellidoService;
import es.winchodbk.cartridgegm.service.criteria.ApellidoCriteria;
import es.winchodbk.cartridgegm.service.dto.ApellidoDTO;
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
 * REST controller for managing {@link es.winchodbk.cartridgegm.domain.Apellido}.
 */
@RestController
@RequestMapping("/api/apellidos")
public class ApellidoResource {

    private final Logger log = LoggerFactory.getLogger(ApellidoResource.class);

    private static final String ENTITY_NAME = "apellido";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ApellidoService apellidoService;

    private final ApellidoRepository apellidoRepository;

    private final ApellidoQueryService apellidoQueryService;

    public ApellidoResource(
        ApellidoService apellidoService,
        ApellidoRepository apellidoRepository,
        ApellidoQueryService apellidoQueryService
    ) {
        this.apellidoService = apellidoService;
        this.apellidoRepository = apellidoRepository;
        this.apellidoQueryService = apellidoQueryService;
    }

    /**
     * {@code POST  /apellidos} : Create a new apellido.
     *
     * @param apellidoDTO the apellidoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new apellidoDTO, or with status {@code 400 (Bad Request)} if the apellido has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ApellidoDTO> createApellido(@Valid @RequestBody ApellidoDTO apellidoDTO) throws URISyntaxException {
        log.debug("REST request to save Apellido : {}", apellidoDTO);
        if (apellidoDTO.getId() != null) {
            throw new BadRequestAlertException("A new apellido cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ApellidoDTO result = apellidoService.save(apellidoDTO);
        return ResponseEntity
            .created(new URI("/api/apellidos/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /apellidos/:id} : Updates an existing apellido.
     *
     * @param id the id of the apellidoDTO to save.
     * @param apellidoDTO the apellidoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated apellidoDTO,
     * or with status {@code 400 (Bad Request)} if the apellidoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the apellidoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApellidoDTO> updateApellido(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ApellidoDTO apellidoDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Apellido : {}, {}", id, apellidoDTO);
        if (apellidoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, apellidoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!apellidoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ApellidoDTO result = apellidoService.update(apellidoDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, apellidoDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /apellidos/:id} : Partial updates given fields of an existing apellido, field will ignore if it is null
     *
     * @param id the id of the apellidoDTO to save.
     * @param apellidoDTO the apellidoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated apellidoDTO,
     * or with status {@code 400 (Bad Request)} if the apellidoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the apellidoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the apellidoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ApellidoDTO> partialUpdateApellido(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ApellidoDTO apellidoDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Apellido partially : {}, {}", id, apellidoDTO);
        if (apellidoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, apellidoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!apellidoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ApellidoDTO> result = apellidoService.partialUpdate(apellidoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, apellidoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /apellidos} : get all the apellidos.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of apellidos in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ApellidoDTO>> getAllApellidos(
        ApellidoCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Apellidos by criteria: {}", criteria);

        Page<ApellidoDTO> page = apellidoQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /apellidos/count} : count all the apellidos.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countApellidos(ApellidoCriteria criteria) {
        log.debug("REST request to count Apellidos by criteria: {}", criteria);
        return ResponseEntity.ok().body(apellidoQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /apellidos/:id} : get the "id" apellido.
     *
     * @param id the id of the apellidoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the apellidoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApellidoDTO> getApellido(@PathVariable("id") Long id) {
        log.debug("REST request to get Apellido : {}", id);
        Optional<ApellidoDTO> apellidoDTO = apellidoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(apellidoDTO);
    }

    /**
     * {@code DELETE  /apellidos/:id} : delete the "id" apellido.
     *
     * @param id the id of the apellidoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApellido(@PathVariable("id") Long id) {
        log.debug("REST request to delete Apellido : {}", id);
        apellidoService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
