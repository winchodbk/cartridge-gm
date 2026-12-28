package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.EstiloJuego;
import es.winchodbk.cartridgegm.repository.EstiloJuegoRepository;
import es.winchodbk.cartridgegm.service.dto.EstiloJuegoDTO;
import es.winchodbk.cartridgegm.service.mapper.EstiloJuegoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link es.winchodbk.cartridgegm.domain.EstiloJuego}.
 */
@Service
@Transactional
public class EstiloJuegoService {

    private final Logger log = LoggerFactory.getLogger(EstiloJuegoService.class);

    private final EstiloJuegoRepository estiloJuegoRepository;

    private final EstiloJuegoMapper estiloJuegoMapper;

    public EstiloJuegoService(EstiloJuegoRepository estiloJuegoRepository, EstiloJuegoMapper estiloJuegoMapper) {
        this.estiloJuegoRepository = estiloJuegoRepository;
        this.estiloJuegoMapper = estiloJuegoMapper;
    }

    /**
     * Save a estiloJuego.
     *
     * @param estiloJuegoDTO the entity to save.
     * @return the persisted entity.
     */
    public EstiloJuegoDTO save(EstiloJuegoDTO estiloJuegoDTO) {
        log.debug("Request to save EstiloJuego : {}", estiloJuegoDTO);
        EstiloJuego estiloJuego = estiloJuegoMapper.toEntity(estiloJuegoDTO);
        estiloJuego = estiloJuegoRepository.save(estiloJuego);
        return estiloJuegoMapper.toDto(estiloJuego);
    }

    /**
     * Update a estiloJuego.
     *
     * @param estiloJuegoDTO the entity to save.
     * @return the persisted entity.
     */
    public EstiloJuegoDTO update(EstiloJuegoDTO estiloJuegoDTO) {
        log.debug("Request to update EstiloJuego : {}", estiloJuegoDTO);
        EstiloJuego estiloJuego = estiloJuegoMapper.toEntity(estiloJuegoDTO);
        estiloJuego = estiloJuegoRepository.save(estiloJuego);
        return estiloJuegoMapper.toDto(estiloJuego);
    }

    /**
     * Partially update a estiloJuego.
     *
     * @param estiloJuegoDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<EstiloJuegoDTO> partialUpdate(EstiloJuegoDTO estiloJuegoDTO) {
        log.debug("Request to partially update EstiloJuego : {}", estiloJuegoDTO);

        return estiloJuegoRepository
            .findById(estiloJuegoDTO.getId())
            .map(existingEstiloJuego -> {
                estiloJuegoMapper.partialUpdate(existingEstiloJuego, estiloJuegoDTO);

                return existingEstiloJuego;
            })
            .map(estiloJuegoRepository::save)
            .map(estiloJuegoMapper::toDto);
    }

    /**
     * Get all the estiloJuegos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<EstiloJuegoDTO> findAll(Pageable pageable) {
        log.debug("Request to get all EstiloJuegos");
        return estiloJuegoRepository.findAll(pageable).map(estiloJuegoMapper::toDto);
    }

    /**
     * Get one estiloJuego by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<EstiloJuegoDTO> findOne(Long id) {
        log.debug("Request to get EstiloJuego : {}", id);
        return estiloJuegoRepository.findById(id).map(estiloJuegoMapper::toDto);
    }

    /**
     * Delete the estiloJuego by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete EstiloJuego : {}", id);
        estiloJuegoRepository.deleteById(id);
    }
}
