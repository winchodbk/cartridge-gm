package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.PresetLiga;
import es.winchodbk.cartridgegm.repository.PresetLigaRepository;
import es.winchodbk.cartridgegm.service.dto.PresetLigaDTO;
import es.winchodbk.cartridgegm.service.mapper.PresetLigaMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link es.winchodbk.cartridgegm.domain.PresetLiga}.
 */
@Service
@Transactional
public class PresetLigaService {

    private final Logger log = LoggerFactory.getLogger(PresetLigaService.class);

    private final PresetLigaRepository presetLigaRepository;

    private final PresetLigaMapper presetLigaMapper;

    public PresetLigaService(PresetLigaRepository presetLigaRepository, PresetLigaMapper presetLigaMapper) {
        this.presetLigaRepository = presetLigaRepository;
        this.presetLigaMapper = presetLigaMapper;
    }

    /**
     * Save a presetLiga.
     *
     * @param presetLigaDTO the entity to save.
     * @return the persisted entity.
     */
    public PresetLigaDTO save(PresetLigaDTO presetLigaDTO) {
        log.debug("Request to save PresetLiga : {}", presetLigaDTO);
        PresetLiga presetLiga = presetLigaMapper.toEntity(presetLigaDTO);
        presetLiga = presetLigaRepository.save(presetLiga);
        return presetLigaMapper.toDto(presetLiga);
    }

    /**
     * Update a presetLiga.
     *
     * @param presetLigaDTO the entity to save.
     * @return the persisted entity.
     */
    public PresetLigaDTO update(PresetLigaDTO presetLigaDTO) {
        log.debug("Request to update PresetLiga : {}", presetLigaDTO);
        PresetLiga presetLiga = presetLigaMapper.toEntity(presetLigaDTO);
        presetLiga = presetLigaRepository.save(presetLiga);
        return presetLigaMapper.toDto(presetLiga);
    }

    /**
     * Partially update a presetLiga.
     *
     * @param presetLigaDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<PresetLigaDTO> partialUpdate(PresetLigaDTO presetLigaDTO) {
        log.debug("Request to partially update PresetLiga : {}", presetLigaDTO);

        return presetLigaRepository
            .findById(presetLigaDTO.getId())
            .map(existingPresetLiga -> {
                presetLigaMapper.partialUpdate(existingPresetLiga, presetLigaDTO);

                return existingPresetLiga;
            })
            .map(presetLigaRepository::save)
            .map(presetLigaMapper::toDto);
    }

    /**
     * Get all the presetLigas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<PresetLigaDTO> findAll(Pageable pageable) {
        log.debug("Request to get all PresetLigas");
        return presetLigaRepository.findAll(pageable).map(presetLigaMapper::toDto);
    }

    /**
     * Get one presetLiga by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PresetLigaDTO> findOne(Long id) {
        log.debug("Request to get PresetLiga : {}", id);
        return presetLigaRepository.findById(id).map(presetLigaMapper::toDto);
    }

    /**
     * Delete the presetLiga by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete PresetLiga : {}", id);
        presetLigaRepository.deleteById(id);
    }
}
