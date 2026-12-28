package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.*; // for static metamodels
import es.winchodbk.cartridgegm.domain.Nombre;
import es.winchodbk.cartridgegm.repository.NombreRepository;
import es.winchodbk.cartridgegm.service.criteria.NombreCriteria;
import es.winchodbk.cartridgegm.service.dto.NombreDTO;
import es.winchodbk.cartridgegm.service.mapper.NombreMapper;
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
 * Service for executing complex queries for {@link Nombre} entities in the database.
 * The main input is a {@link NombreCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link NombreDTO} or a {@link Page} of {@link NombreDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class NombreQueryService extends QueryService<Nombre> {

    private final Logger log = LoggerFactory.getLogger(NombreQueryService.class);

    private final NombreRepository nombreRepository;

    private final NombreMapper nombreMapper;

    public NombreQueryService(NombreRepository nombreRepository, NombreMapper nombreMapper) {
        this.nombreRepository = nombreRepository;
        this.nombreMapper = nombreMapper;
    }

    /**
     * Return a {@link List} of {@link NombreDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<NombreDTO> findByCriteria(NombreCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Nombre> specification = createSpecification(criteria);
        return nombreMapper.toDto(nombreRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link NombreDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<NombreDTO> findByCriteria(NombreCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Nombre> specification = createSpecification(criteria);
        return nombreRepository.findAll(specification, page).map(nombreMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(NombreCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Nombre> specification = createSpecification(criteria);
        return nombreRepository.count(specification);
    }

    /**
     * Function to convert {@link NombreCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Nombre> createSpecification(NombreCriteria criteria) {
        Specification<Nombre> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Nombre_.id));
            }
            if (criteria.getValor() != null) {
                specification = specification.and(buildStringSpecification(criteria.getValor(), Nombre_.valor));
            }
            if (criteria.getActivo() != null) {
                specification = specification.and(buildSpecification(criteria.getActivo(), Nombre_.activo));
            }
        }
        return specification;
    }
}
