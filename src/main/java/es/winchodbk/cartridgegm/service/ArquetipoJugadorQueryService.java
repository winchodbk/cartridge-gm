package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.*; // for static metamodels
import es.winchodbk.cartridgegm.domain.ArquetipoJugador;
import es.winchodbk.cartridgegm.repository.ArquetipoJugadorRepository;
import es.winchodbk.cartridgegm.service.criteria.ArquetipoJugadorCriteria;
import es.winchodbk.cartridgegm.service.dto.ArquetipoJugadorDTO;
import es.winchodbk.cartridgegm.service.mapper.ArquetipoJugadorMapper;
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
 * Service for executing complex queries for {@link ArquetipoJugador} entities in the database.
 * The main input is a {@link ArquetipoJugadorCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link ArquetipoJugadorDTO} or a {@link Page} of {@link ArquetipoJugadorDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ArquetipoJugadorQueryService extends QueryService<ArquetipoJugador> {

    private final Logger log = LoggerFactory.getLogger(ArquetipoJugadorQueryService.class);

    private final ArquetipoJugadorRepository arquetipoJugadorRepository;

    private final ArquetipoJugadorMapper arquetipoJugadorMapper;

    public ArquetipoJugadorQueryService(
        ArquetipoJugadorRepository arquetipoJugadorRepository,
        ArquetipoJugadorMapper arquetipoJugadorMapper
    ) {
        this.arquetipoJugadorRepository = arquetipoJugadorRepository;
        this.arquetipoJugadorMapper = arquetipoJugadorMapper;
    }

    /**
     * Return a {@link List} of {@link ArquetipoJugadorDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<ArquetipoJugadorDTO> findByCriteria(ArquetipoJugadorCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<ArquetipoJugador> specification = createSpecification(criteria);
        return arquetipoJugadorMapper.toDto(arquetipoJugadorRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link ArquetipoJugadorDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ArquetipoJugadorDTO> findByCriteria(ArquetipoJugadorCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ArquetipoJugador> specification = createSpecification(criteria);
        return arquetipoJugadorRepository.findAll(specification, page).map(arquetipoJugadorMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ArquetipoJugadorCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<ArquetipoJugador> specification = createSpecification(criteria);
        return arquetipoJugadorRepository.count(specification);
    }

    /**
     * Function to convert {@link ArquetipoJugadorCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ArquetipoJugador> createSpecification(ArquetipoJugadorCriteria criteria) {
        Specification<ArquetipoJugador> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), ArquetipoJugador_.id));
            }
            if (criteria.getCodigo() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCodigo(), ArquetipoJugador_.codigo));
            }
            if (criteria.getPosicion() != null) {
                specification = specification.and(buildSpecification(criteria.getPosicion(), ArquetipoJugador_.posicion));
            }
            if (criteria.getNombreEs() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNombreEs(), ArquetipoJugador_.nombreEs));
            }
            if (criteria.getNombreEn() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNombreEn(), ArquetipoJugador_.nombreEn));
            }
            if (criteria.getPesoAparicion() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoAparicion(), ArquetipoJugador_.pesoAparicion));
            }
            if (criteria.getAlturaMinCm() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getAlturaMinCm(), ArquetipoJugador_.alturaMinCm));
            }
            if (criteria.getAlturaMaxCm() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getAlturaMaxCm(), ArquetipoJugador_.alturaMaxCm));
            }
            if (criteria.getPesoMinKg() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoMinKg(), ArquetipoJugador_.pesoMinKg));
            }
            if (criteria.getPesoMaxKg() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoMaxKg(), ArquetipoJugador_.pesoMaxKg));
            }
            if (criteria.getPesoTiroExt() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoTiroExt(), ArquetipoJugador_.pesoTiroExt));
            }
            if (criteria.getPesoTiroInt() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoTiroInt(), ArquetipoJugador_.pesoTiroInt));
            }
            if (criteria.getPesoPase() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoPase(), ArquetipoJugador_.pesoPase));
            }
            if (criteria.getPesoDefensa() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoDefensa(), ArquetipoJugador_.pesoDefensa));
            }
            if (criteria.getPesoRebote() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoRebote(), ArquetipoJugador_.pesoRebote));
            }
            if (criteria.getPesoFisico() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPesoFisico(), ArquetipoJugador_.pesoFisico));
            }
            if (criteria.getActivo() != null) {
                specification = specification.and(buildSpecification(criteria.getActivo(), ArquetipoJugador_.activo));
            }
        }
        return specification;
    }
}
