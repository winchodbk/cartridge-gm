package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.*; // for static metamodels
import es.winchodbk.cartridgegm.domain.PresetLiga;
import es.winchodbk.cartridgegm.repository.PresetLigaRepository;
import es.winchodbk.cartridgegm.service.criteria.PresetLigaCriteria;
import es.winchodbk.cartridgegm.service.dto.PresetLigaDTO;
import es.winchodbk.cartridgegm.service.mapper.PresetLigaMapper;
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
 * Service for executing complex queries for {@link PresetLiga} entities in the database.
 * The main input is a {@link PresetLigaCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link PresetLigaDTO} or a {@link Page} of {@link PresetLigaDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PresetLigaQueryService extends QueryService<PresetLiga> {

    private final Logger log = LoggerFactory.getLogger(PresetLigaQueryService.class);

    private final PresetLigaRepository presetLigaRepository;

    private final PresetLigaMapper presetLigaMapper;

    public PresetLigaQueryService(PresetLigaRepository presetLigaRepository, PresetLigaMapper presetLigaMapper) {
        this.presetLigaRepository = presetLigaRepository;
        this.presetLigaMapper = presetLigaMapper;
    }

    /**
     * Return a {@link List} of {@link PresetLigaDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<PresetLigaDTO> findByCriteria(PresetLigaCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<PresetLiga> specification = createSpecification(criteria);
        return presetLigaMapper.toDto(presetLigaRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link PresetLigaDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<PresetLigaDTO> findByCriteria(PresetLigaCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<PresetLiga> specification = createSpecification(criteria);
        return presetLigaRepository.findAll(specification, page).map(presetLigaMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PresetLigaCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<PresetLiga> specification = createSpecification(criteria);
        return presetLigaRepository.count(specification);
    }

    /**
     * Function to convert {@link PresetLigaCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<PresetLiga> createSpecification(PresetLigaCriteria criteria) {
        Specification<PresetLiga> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), PresetLiga_.id));
            }
            if (criteria.getCodigo() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCodigo(), PresetLiga_.codigo));
            }
            if (criteria.getNombreEs() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNombreEs(), PresetLiga_.nombreEs));
            }
            if (criteria.getNombreEn() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNombreEn(), PresetLiga_.nombreEn));
            }
            if (criteria.getNumEquipos() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getNumEquipos(), PresetLiga_.numEquipos));
            }
            if (criteria.getTamanoPlantilla() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getTamanoPlantilla(), PresetLiga_.tamanoPlantilla));
            }
            if (criteria.getLimiteEstrellas() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getLimiteEstrellas(), PresetLiga_.limiteEstrellas));
            }
            if (criteria.getRondasDraft() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getRondasDraft(), PresetLiga_.rondasDraft));
            }
            if (criteria.getRookiesExtra() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getRookiesExtra(), PresetLiga_.rookiesExtra));
            }
            if (criteria.getMinJugadoresPlantilla() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getMinJugadoresPlantilla(), PresetLiga_.minJugadoresPlantilla));
            }
            if (criteria.getMaxAnosContrato() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getMaxAnosContrato(), PresetLiga_.maxAnosContrato));
            }
            if (criteria.getDiasMercado() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getDiasMercado(), PresetLiga_.diasMercado));
            }
            if (criteria.getNombreCopaEs() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNombreCopaEs(), PresetLiga_.nombreCopaEs));
            }
            if (criteria.getNombreCopaEn() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNombreCopaEn(), PresetLiga_.nombreCopaEn));
            }
            if (criteria.getPlazasCopa() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPlazasCopa(), PresetLiga_.plazasCopa));
            }
            if (criteria.getPlazasPlayoffs() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPlazasPlayoffs(), PresetLiga_.plazasPlayoffs));
            }
            if (criteria.getMejorDePlayoffs() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getMejorDePlayoffs(), PresetLiga_.mejorDePlayoffs));
            }
            if (criteria.getAjusteNivelJugadores() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getAjusteNivelJugadores(), PresetLiga_.ajusteNivelJugadores));
            }
            if (criteria.getAjusteNivelRookies() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getAjusteNivelRookies(), PresetLiga_.ajusteNivelRookies));
            }
            if (criteria.getMediaPrimeraEstrella() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getMediaPrimeraEstrella(), PresetLiga_.mediaPrimeraEstrella));
            }
            if (criteria.getMediaPorEstrella() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getMediaPorEstrella(), PresetLiga_.mediaPorEstrella));
            }
            if (criteria.getEdadFinProgresion() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getEdadFinProgresion(), PresetLiga_.edadFinProgresion));
            }
            if (criteria.getEdadInicioDeclive() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getEdadInicioDeclive(), PresetLiga_.edadInicioDeclive));
            }
            if (criteria.getEdadMinRetiro() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getEdadMinRetiro(), PresetLiga_.edadMinRetiro));
            }
            if (criteria.getFactorRetiro() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getFactorRetiro(), PresetLiga_.factorRetiro));
            }
            if (criteria.getExponenteAnotacion() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getExponenteAnotacion(), PresetLiga_.exponenteAnotacion));
            }
            if (criteria.getEsDefecto() != null) {
                specification = specification.and(buildSpecification(criteria.getEsDefecto(), PresetLiga_.esDefecto));
            }
        }
        return specification;
    }
}
