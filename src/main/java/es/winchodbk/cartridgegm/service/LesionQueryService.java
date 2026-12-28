package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.*; // for static metamodels
import es.winchodbk.cartridgegm.domain.Lesion;
import es.winchodbk.cartridgegm.repository.LesionRepository;
import es.winchodbk.cartridgegm.service.criteria.LesionCriteria;
import es.winchodbk.cartridgegm.service.dto.LesionDTO;
import es.winchodbk.cartridgegm.service.mapper.LesionMapper;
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
 * Service for executing complex queries for {@link Lesion} entities in the database.
 * The main input is a {@link LesionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link LesionDTO} or a {@link Page} of {@link LesionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class LesionQueryService extends QueryService<Lesion> {

    private final Logger log = LoggerFactory.getLogger(LesionQueryService.class);

    private final LesionRepository lesionRepository;

    private final LesionMapper lesionMapper;

    public LesionQueryService(LesionRepository lesionRepository, LesionMapper lesionMapper) {
        this.lesionRepository = lesionRepository;
        this.lesionMapper = lesionMapper;
    }

    /**
     * Return a {@link List} of {@link LesionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<LesionDTO> findByCriteria(LesionCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Lesion> specification = createSpecification(criteria);
        return lesionMapper.toDto(lesionRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link LesionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<LesionDTO> findByCriteria(LesionCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Lesion> specification = createSpecification(criteria);
        return lesionRepository.findAll(specification, page).map(lesionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(LesionCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Lesion> specification = createSpecification(criteria);
        return lesionRepository.count(specification);
    }

    /**
     * Function to convert {@link LesionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Lesion> createSpecification(LesionCriteria criteria) {
        Specification<Lesion> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Lesion_.id));
            }
            if (criteria.getCodigo() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCodigo(), Lesion_.codigo));
            }
            if (criteria.getNombreEs() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNombreEs(), Lesion_.nombreEs));
            }
            if (criteria.getNombreEn() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNombreEn(), Lesion_.nombreEn));
            }
            if (criteria.getProbabilidad() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getProbabilidad(), Lesion_.probabilidad));
            }
            if (criteria.getDuracionMinJornadas() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getDuracionMinJornadas(), Lesion_.duracionMinJornadas));
            }
            if (criteria.getDuracionMaxJornadas() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getDuracionMaxJornadas(), Lesion_.duracionMaxJornadas));
            }
            if (criteria.getPenalizacionRating() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPenalizacionRating(), Lesion_.penalizacionRating));
            }
            if (criteria.getActivo() != null) {
                specification = specification.and(buildSpecification(criteria.getActivo(), Lesion_.activo));
            }
        }
        return specification;
    }
}
