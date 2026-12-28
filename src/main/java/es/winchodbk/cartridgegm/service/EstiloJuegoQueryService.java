package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.*; // for static metamodels
import es.winchodbk.cartridgegm.domain.EstiloJuego;
import es.winchodbk.cartridgegm.repository.EstiloJuegoRepository;
import es.winchodbk.cartridgegm.service.criteria.EstiloJuegoCriteria;
import es.winchodbk.cartridgegm.service.dto.EstiloJuegoDTO;
import es.winchodbk.cartridgegm.service.mapper.EstiloJuegoMapper;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link EstiloJuego} entities in the database.
 * The main input is a {@link EstiloJuegoCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link EstiloJuegoDTO} or a {@link Page} of {@link EstiloJuegoDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class EstiloJuegoQueryService extends QueryService<EstiloJuego> {

    private final Logger log = LoggerFactory.getLogger(EstiloJuegoQueryService.class);

    private final EstiloJuegoRepository estiloJuegoRepository;

    private final EstiloJuegoMapper estiloJuegoMapper;

    public EstiloJuegoQueryService(EstiloJuegoRepository estiloJuegoRepository, EstiloJuegoMapper estiloJuegoMapper) {
        this.estiloJuegoRepository = estiloJuegoRepository;
        this.estiloJuegoMapper = estiloJuegoMapper;
    }

    /**
     * Return a {@link List} of {@link EstiloJuegoDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<EstiloJuegoDTO> findByCriteria(EstiloJuegoCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<EstiloJuego> specification = createSpecification(criteria);
        return estiloJuegoMapper.toDto(estiloJuegoRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link EstiloJuegoDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<EstiloJuegoDTO> findByCriteria(EstiloJuegoCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<EstiloJuego> specification = createSpecification(criteria);
        return estiloJuegoRepository.findAll(specification, page).map(estiloJuegoMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(EstiloJuegoCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<EstiloJuego> specification = createSpecification(criteria);
        return estiloJuegoRepository.count(specification);
    }

    /**
     * Function to convert {@link EstiloJuegoCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<EstiloJuego> createSpecification(EstiloJuegoCriteria criteria) {
        Specification<EstiloJuego> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), EstiloJuego_.id));
            }
            if (criteria.getCodigo() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCodigo(), EstiloJuego_.codigo));
            }
            if (criteria.getNombreEs() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNombreEs(), EstiloJuego_.nombreEs));
            }
            if (criteria.getNombreEn() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNombreEn(), EstiloJuego_.nombreEn));
            }
            if (criteria.getDescripcionEs() != null) {
                specification = specification.and(buildStringSpecification(criteria.getDescripcionEs(), EstiloJuego_.descripcionEs));
            }
            if (criteria.getDescripcionEn() != null) {
                specification = specification.and(buildStringSpecification(criteria.getDescripcionEn(), EstiloJuego_.descripcionEn));
            }
            if (criteria.getRitmo() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getRitmo(), EstiloJuego_.ritmo));
            }
            if (criteria.getMultiplicadorDefensa() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getMultiplicadorDefensa(), EstiloJuego_.multiplicadorDefensa));
            }
            if (criteria.getPesoAtaqueTiroExt() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoAtaqueTiroExt(), EstiloJuego_.pesoAtaqueTiroExt));
            }
            if (criteria.getPesoAtaqueTiroInt() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoAtaqueTiroInt(), EstiloJuego_.pesoAtaqueTiroInt));
            }
            if (criteria.getPesoAtaquePase() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoAtaquePase(), EstiloJuego_.pesoAtaquePase));
            }
            if (criteria.getPesoAtaqueRebote() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoAtaqueRebote(), EstiloJuego_.pesoAtaqueRebote));
            }
            if (criteria.getPesoPuntosTiroExt() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoPuntosTiroExt(), EstiloJuego_.pesoPuntosTiroExt));
            }
            if (criteria.getPesoPuntosTiroInt() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoPuntosTiroInt(), EstiloJuego_.pesoPuntosTiroInt));
            }
            if (criteria.getActivo() != null) {
                specification = specification.and(buildSpecification(criteria.getActivo(), EstiloJuego_.activo));
            }
        }
        return specification;
    }
}
