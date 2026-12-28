package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.ApodoEquipo;
import es.winchodbk.cartridgegm.repository.ApodoEquipoRepository;
import es.winchodbk.cartridgegm.service.dto.ApodoEquipoDTO;
import es.winchodbk.cartridgegm.service.mapper.ApodoEquipoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link es.winchodbk.cartridgegm.domain.ApodoEquipo}.
 */
@Service
@Transactional
public class ApodoEquipoService {

    private final Logger log = LoggerFactory.getLogger(ApodoEquipoService.class);

    private final ApodoEquipoRepository apodoEquipoRepository;

    private final ApodoEquipoMapper apodoEquipoMapper;

    public ApodoEquipoService(ApodoEquipoRepository apodoEquipoRepository, ApodoEquipoMapper apodoEquipoMapper) {
        this.apodoEquipoRepository = apodoEquipoRepository;
        this.apodoEquipoMapper = apodoEquipoMapper;
    }

    /**
     * Save a apodoEquipo.
     *
     * @param apodoEquipoDTO the entity to save.
     * @return the persisted entity.
     */
    public ApodoEquipoDTO save(ApodoEquipoDTO apodoEquipoDTO) {
        log.debug("Request to save ApodoEquipo : {}", apodoEquipoDTO);
        ApodoEquipo apodoEquipo = apodoEquipoMapper.toEntity(apodoEquipoDTO);
        apodoEquipo = apodoEquipoRepository.save(apodoEquipo);
        return apodoEquipoMapper.toDto(apodoEquipo);
    }

    /**
     * Update a apodoEquipo.
     *
     * @param apodoEquipoDTO the entity to save.
     * @return the persisted entity.
     */
    public ApodoEquipoDTO update(ApodoEquipoDTO apodoEquipoDTO) {
        log.debug("Request to update ApodoEquipo : {}", apodoEquipoDTO);
        ApodoEquipo apodoEquipo = apodoEquipoMapper.toEntity(apodoEquipoDTO);
        apodoEquipo = apodoEquipoRepository.save(apodoEquipo);
        return apodoEquipoMapper.toDto(apodoEquipo);
    }

    /**
     * Partially update a apodoEquipo.
     *
     * @param apodoEquipoDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ApodoEquipoDTO> partialUpdate(ApodoEquipoDTO apodoEquipoDTO) {
        log.debug("Request to partially update ApodoEquipo : {}", apodoEquipoDTO);

        return apodoEquipoRepository
            .findById(apodoEquipoDTO.getId())
            .map(existingApodoEquipo -> {
                apodoEquipoMapper.partialUpdate(existingApodoEquipo, apodoEquipoDTO);

                return existingApodoEquipo;
            })
            .map(apodoEquipoRepository::save)
            .map(apodoEquipoMapper::toDto);
    }

    /**
     * Get all the apodoEquipos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ApodoEquipoDTO> findAll(Pageable pageable) {
        log.debug("Request to get all ApodoEquipos");
        return apodoEquipoRepository.findAll(pageable).map(apodoEquipoMapper::toDto);
    }

    /**
     * Get one apodoEquipo by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ApodoEquipoDTO> findOne(Long id) {
        log.debug("Request to get ApodoEquipo : {}", id);
        return apodoEquipoRepository.findById(id).map(apodoEquipoMapper::toDto);
    }

    /**
     * Delete the apodoEquipo by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete ApodoEquipo : {}", id);
        apodoEquipoRepository.deleteById(id);
    }
}
