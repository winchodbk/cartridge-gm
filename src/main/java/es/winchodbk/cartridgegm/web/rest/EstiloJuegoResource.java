package es.winchodbk.cartridgegm.web.rest;

import es.winchodbk.cartridgegm.repository.EstiloJuegoRepository;
import es.winchodbk.cartridgegm.service.EstiloJuegoQueryService;
import es.winchodbk.cartridgegm.service.EstiloJuegoService;
import es.winchodbk.cartridgegm.service.criteria.EstiloJuegoCriteria;
import es.winchodbk.cartridgegm.service.dto.EstiloJuegoDTO;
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
 * REST controller for managing {@link es.winchodbk.cartridgegm.domain.EstiloJuego}.
 */
@RestController
@RequestMapping("/api/estilo-juegos")
public class EstiloJuegoResource {

    private final Logger log = LoggerFactory.getLogger(EstiloJuegoResource.class);

    private static final String ENTITY_NAME = "estiloJuego";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final EstiloJuegoService estiloJuegoService;

    private final EstiloJuegoRepository estiloJuegoRepository;

    private final EstiloJuegoQueryService estiloJuegoQueryService;

    public EstiloJuegoResource(
        EstiloJuegoService estiloJuegoService,
        EstiloJuegoRepository estiloJuegoRepository,
        EstiloJuegoQueryService estiloJuegoQueryService
    ) {
        this.estiloJuegoService = estiloJuegoService;
        this.estiloJuegoRepository = estiloJuegoRepository;
        this.estiloJuegoQueryService = estiloJuegoQueryService;
    }

    /**
     * {@code POST  /estilo-juegos} : Create a new estiloJuego.
     *
     * @param estiloJuegoDTO the estiloJuegoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new estiloJuegoDTO, or with status {@code 400 (Bad Request)} if the estiloJuego has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EstiloJuegoDTO> createEstiloJuego(@Valid @RequestBody EstiloJuegoDTO estiloJuegoDTO) throws URISyntaxException {
        log.debug("REST request to save EstiloJuego : {}", estiloJuegoDTO);
        if (estiloJuegoDTO.getId() != null) {
            throw new BadRequestAlertException("A new estiloJuego cannot already have an ID", ENTITY_NAME, "idexists");
        }
        EstiloJuegoDTO result = estiloJuegoService.save(estiloJuegoDTO);
        return ResponseEntity
            .created(new URI("/api/estilo-juegos/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /estilo-juegos/:id} : Updates an existing estiloJuego.
     *
     * @param id the id of the estiloJuegoDTO to save.
     * @param estiloJuegoDTO the estiloJuegoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated estiloJuegoDTO,
     * or with status {@code 400 (Bad Request)} if the estiloJuegoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the estiloJuegoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EstiloJuegoDTO> updateEstiloJuego(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody EstiloJuegoDTO estiloJuegoDTO
    ) throws URISyntaxException {
        log.debug("REST request to update EstiloJuego : {}, {}", id, estiloJuegoDTO);
        if (estiloJuegoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, estiloJuegoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!estiloJuegoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        EstiloJuegoDTO result = estiloJuegoService.update(estiloJuegoDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, estiloJuegoDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /estilo-juegos/:id} : Partial updates given fields of an existing estiloJuego, field will ignore if it is null
     *
     * @param id the id of the estiloJuegoDTO to save.
     * @param estiloJuegoDTO the estiloJuegoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated estiloJuegoDTO,
     * or with status {@code 400 (Bad Request)} if the estiloJuegoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the estiloJuegoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the estiloJuegoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EstiloJuegoDTO> partialUpdateEstiloJuego(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody EstiloJuegoDTO estiloJuegoDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update EstiloJuego partially : {}, {}", id, estiloJuegoDTO);
        if (estiloJuegoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, estiloJuegoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!estiloJuegoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EstiloJuegoDTO> result = estiloJuegoService.partialUpdate(estiloJuegoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, estiloJuegoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /estilo-juegos} : get all the estiloJuegos.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of estiloJuegos in body.
     */
    @GetMapping("")
    public ResponseEntity<List<EstiloJuegoDTO>> getAllEstiloJuegos(
        EstiloJuegoCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get EstiloJuegos by criteria: {}", criteria);

        Page<EstiloJuegoDTO> page = estiloJuegoQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /estilo-juegos/count} : count all the estiloJuegos.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countEstiloJuegos(EstiloJuegoCriteria criteria) {
        log.debug("REST request to count EstiloJuegos by criteria: {}", criteria);
        return ResponseEntity.ok().body(estiloJuegoQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /estilo-juegos/:id} : get the "id" estiloJuego.
     *
     * @param id the id of the estiloJuegoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the estiloJuegoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EstiloJuegoDTO> getEstiloJuego(@PathVariable("id") Long id) {
        log.debug("REST request to get EstiloJuego : {}", id);
        Optional<EstiloJuegoDTO> estiloJuegoDTO = estiloJuegoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(estiloJuegoDTO);
    }

    /**
     * {@code DELETE  /estilo-juegos/:id} : delete the "id" estiloJuego.
     *
     * @param id the id of the estiloJuegoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEstiloJuego(@PathVariable("id") Long id) {
        log.debug("REST request to delete EstiloJuego : {}", id);
        estiloJuegoService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
