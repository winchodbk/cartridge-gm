package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.*; // for static metamodels
import es.winchodbk.cartridgegm.domain.ApodoEquipo;
import es.winchodbk.cartridgegm.repository.ApodoEquipoRepository;
import es.winchodbk.cartridgegm.service.criteria.ApodoEquipoCriteria;
import es.winchodbk.cartridgegm.service.dto.ApodoEquipoDTO;
import es.winchodbk.cartridgegm.service.mapper.ApodoEquipoMapper;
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
 * Service for executing complex queries for {@link ApodoEquipo} entities in the database.
 * The main input is a {@link ApodoEquipoCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link ApodoEquipoDTO} or a {@link Page} of {@link ApodoEquipoDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ApodoEquipoQueryService extends QueryService<ApodoEquipo> {

    private final Logger log = LoggerFactory.getLogger(ApodoEquipoQueryService.class);

    private final ApodoEquipoRepository apodoEquipoRepository;

    private final ApodoEquipoMapper apodoEquipoMapper;

    public ApodoEquipoQueryService(ApodoEquipoRepository apodoEquipoRepository, ApodoEquipoMapper apodoEquipoMapper) {
        this.apodoEquipoRepository = apodoEquipoRepository;
        this.apodoEquipoMapper = apodoEquipoMapper;
    }

    /**
     * Return a {@link List} of {@link ApodoEquipoDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<ApodoEquipoDTO> findByCriteria(ApodoEquipoCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<ApodoEquipo> specification = createSpecification(criteria);
        return apodoEquipoMapper.toDto(apodoEquipoRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link ApodoEquipoDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ApodoEquipoDTO> findByCriteria(ApodoEquipoCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ApodoEquipo> specification = createSpecification(criteria);
        return apodoEquipoRepository.findAll(specification, page).map(apodoEquipoMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ApodoEquipoCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<ApodoEquipo> specification = createSpecification(criteria);
        return apodoEquipoRepository.count(specification);
    }

    /**
     * Function to convert {@link ApodoEquipoCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ApodoEquipo> createSpecification(ApodoEquipoCriteria criteria) {
        Specification<ApodoEquipo> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), ApodoEquipo_.id));
            }
            if (criteria.getNombre() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNombre(), ApodoEquipo_.nombre));
            }
            if (criteria.getActivo() != null) {
                specification = specification.and(buildSpecification(criteria.getActivo(), ApodoEquipo_.activo));
            }
        }
        return specification;
    }
}
