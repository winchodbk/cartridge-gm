package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.Lesion;
import es.winchodbk.cartridgegm.repository.LesionRepository;
import es.winchodbk.cartridgegm.service.dto.LesionDTO;
import es.winchodbk.cartridgegm.service.mapper.LesionMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link es.winchodbk.cartridgegm.domain.Lesion}.
 */
@Service
@Transactional
public class LesionService {

    private final Logger log = LoggerFactory.getLogger(LesionService.class);

    private final LesionRepository lesionRepository;

    private final LesionMapper lesionMapper;

    public LesionService(LesionRepository lesionRepository, LesionMapper lesionMapper) {
        this.lesionRepository = lesionRepository;
        this.lesionMapper = lesionMapper;
    }

    /**
     * Save a lesion.
     *
     * @param lesionDTO the entity to save.
     * @return the persisted entity.
     */
    public LesionDTO save(LesionDTO lesionDTO) {
        log.debug("Request to save Lesion : {}", lesionDTO);
        Lesion lesion = lesionMapper.toEntity(lesionDTO);
        lesion = lesionRepository.save(lesion);
        return lesionMapper.toDto(lesion);
    }

    /**
     * Update a lesion.
     *
     * @param lesionDTO the entity to save.
     * @return the persisted entity.
     */
    public LesionDTO update(LesionDTO lesionDTO) {
        log.debug("Request to update Lesion : {}", lesionDTO);
        Lesion lesion = lesionMapper.toEntity(lesionDTO);
        lesion = lesionRepository.save(lesion);
        return lesionMapper.toDto(lesion);
    }

    /**
     * Partially update a lesion.
     *
     * @param lesionDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<LesionDTO> partialUpdate(LesionDTO lesionDTO) {
        log.debug("Request to partially update Lesion : {}", lesionDTO);

        return lesionRepository
            .findById(lesionDTO.getId())
            .map(existingLesion -> {
                lesionMapper.partialUpdate(existingLesion, lesionDTO);

                return existingLesion;
            })
            .map(lesionRepository::save)
            .map(lesionMapper::toDto);
    }

    /**
     * Get all the lesions.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<LesionDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Lesions");
        return lesionRepository.findAll(pageable).map(lesionMapper::toDto);
    }

    /**
     * Get one lesion by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<LesionDTO> findOne(Long id) {
        log.debug("Request to get Lesion : {}", id);
        return lesionRepository.findById(id).map(lesionMapper::toDto);
    }

    /**
     * Delete the lesion by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Lesion : {}", id);
        lesionRepository.deleteById(id);
    }
}
