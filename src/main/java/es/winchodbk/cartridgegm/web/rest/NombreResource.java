package es.winchodbk.cartridgegm.web.rest;

import es.winchodbk.cartridgegm.repository.NombreRepository;
import es.winchodbk.cartridgegm.service.NombreQueryService;
import es.winchodbk.cartridgegm.service.NombreService;
import es.winchodbk.cartridgegm.service.criteria.NombreCriteria;
import es.winchodbk.cartridgegm.service.dto.NombreDTO;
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
 * REST controller for managing {@link es.winchodbk.cartridgegm.domain.Nombre}.
 */
@RestController
@RequestMapping("/api/nombres")
public class NombreResource {

    private final Logger log = LoggerFactory.getLogger(NombreResource.class);

    private static final String ENTITY_NAME = "nombre";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final NombreService nombreService;

    private final NombreRepository nombreRepository;

    private final NombreQueryService nombreQueryService;

    public NombreResource(NombreService nombreService, NombreRepository nombreRepository, NombreQueryService nombreQueryService) {
        this.nombreService = nombreService;
        this.nombreRepository = nombreRepository;
        this.nombreQueryService = nombreQueryService;
    }

    /**
     * {@code POST  /nombres} : Create a new nombre.
     *
     * @param nombreDTO the nombreDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new nombreDTO, or with status {@code 400 (Bad Request)} if the nombre has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<NombreDTO> createNombre(@Valid @RequestBody NombreDTO nombreDTO) throws URISyntaxException {
        log.debug("REST request to save Nombre : {}", nombreDTO);
        if (nombreDTO.getId() != null) {
            throw new BadRequestAlertException("A new nombre cannot already have an ID", ENTITY_NAME, "idexists");
        }
        NombreDTO result = nombreService.save(nombreDTO);
        return ResponseEntity
            .created(new URI("/api/nombres/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /nombres/:id} : Updates an existing nombre.
     *
     * @param id the id of the nombreDTO to save.
     * @param nombreDTO the nombreDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated nombreDTO,
     * or with status {@code 400 (Bad Request)} if the nombreDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the nombreDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<NombreDTO> updateNombre(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody NombreDTO nombreDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Nombre : {}, {}", id, nombreDTO);
        if (nombreDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, nombreDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!nombreRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        NombreDTO result = nombreService.update(nombreDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, nombreDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /nombres/:id} : Partial updates given fields of an existing nombre, field will ignore if it is null
     *
     * @param id the id of the nombreDTO to save.
     * @param nombreDTO the nombreDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated nombreDTO,
     * or with status {@code 400 (Bad Request)} if the nombreDTO is not valid,
     * or with status {@code 404 (Not Found)} if the nombreDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the nombreDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<NombreDTO> partialUpdateNombre(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody NombreDTO nombreDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Nombre partially : {}, {}", id, nombreDTO);
        if (nombreDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, nombreDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!nombreRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<NombreDTO> result = nombreService.partialUpdate(nombreDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, nombreDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /nombres} : get all the nombres.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of nombres in body.
     */
    @GetMapping("")
    public ResponseEntity<List<NombreDTO>> getAllNombres(
        NombreCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Nombres by criteria: {}", criteria);

        Page<NombreDTO> page = nombreQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /nombres/count} : count all the nombres.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countNombres(NombreCriteria criteria) {
        log.debug("REST request to count Nombres by criteria: {}", criteria);
        return ResponseEntity.ok().body(nombreQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /nombres/:id} : get the "id" nombre.
     *
     * @param id the id of the nombreDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the nombreDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<NombreDTO> getNombre(@PathVariable("id") Long id) {
        log.debug("REST request to get Nombre : {}", id);
        Optional<NombreDTO> nombreDTO = nombreService.findOne(id);
        return ResponseUtil.wrapOrNotFound(nombreDTO);
    }

    /**
     * {@code DELETE  /nombres/:id} : delete the "id" nombre.
     *
     * @param id the id of the nombreDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNombre(@PathVariable("id") Long id) {
        log.debug("REST request to delete Nombre : {}", id);
        nombreService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
