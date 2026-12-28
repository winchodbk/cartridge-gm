package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.ArquetipoJugador;
import es.winchodbk.cartridgegm.repository.ArquetipoJugadorRepository;
import es.winchodbk.cartridgegm.service.dto.ArquetipoJugadorDTO;
import es.winchodbk.cartridgegm.service.mapper.ArquetipoJugadorMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link es.winchodbk.cartridgegm.domain.ArquetipoJugador}.
 */
@Service
@Transactional
public class ArquetipoJugadorService {

    private final Logger log = LoggerFactory.getLogger(ArquetipoJugadorService.class);

    private final ArquetipoJugadorRepository arquetipoJugadorRepository;

    private final ArquetipoJugadorMapper arquetipoJugadorMapper;

    public ArquetipoJugadorService(ArquetipoJugadorRepository arquetipoJugadorRepository, ArquetipoJugadorMapper arquetipoJugadorMapper) {
        this.arquetipoJugadorRepository = arquetipoJugadorRepository;
        this.arquetipoJugadorMapper = arquetipoJugadorMapper;
    }

    /**
     * Save a arquetipoJugador.
     *
     * @param arquetipoJugadorDTO the entity to save.
     * @return the persisted entity.
     */
    public ArquetipoJugadorDTO save(ArquetipoJugadorDTO arquetipoJugadorDTO) {
        log.debug("Request to save ArquetipoJugador : {}", arquetipoJugadorDTO);
        ArquetipoJugador arquetipoJugador = arquetipoJugadorMapper.toEntity(arquetipoJugadorDTO);
        arquetipoJugador = arquetipoJugadorRepository.save(arquetipoJugador);
        return arquetipoJugadorMapper.toDto(arquetipoJugador);
    }

    /**
     * Update a arquetipoJugador.
     *
     * @param arquetipoJugadorDTO the entity to save.
     * @return the persisted entity.
     */
    public ArquetipoJugadorDTO update(ArquetipoJugadorDTO arquetipoJugadorDTO) {
        log.debug("Request to update ArquetipoJugador : {}", arquetipoJugadorDTO);
        ArquetipoJugador arquetipoJugador = arquetipoJugadorMapper.toEntity(arquetipoJugadorDTO);
        arquetipoJugador = arquetipoJugadorRepository.save(arquetipoJugador);
        return arquetipoJugadorMapper.toDto(arquetipoJugador);
    }

    /**
     * Partially update a arquetipoJugador.
     *
     * @param arquetipoJugadorDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ArquetipoJugadorDTO> partialUpdate(ArquetipoJugadorDTO arquetipoJugadorDTO) {
        log.debug("Request to partially update ArquetipoJugador : {}", arquetipoJugadorDTO);

        return arquetipoJugadorRepository
            .findById(arquetipoJugadorDTO.getId())
            .map(existingArquetipoJugador -> {
                arquetipoJugadorMapper.partialUpdate(existingArquetipoJugador, arquetipoJugadorDTO);

                return existingArquetipoJugador;
            })
            .map(arquetipoJugadorRepository::save)
            .map(arquetipoJugadorMapper::toDto);
    }

    /**
     * Get all the arquetipoJugadors.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ArquetipoJugadorDTO> findAll(Pageable pageable) {
        log.debug("Request to get all ArquetipoJugadors");
        return arquetipoJugadorRepository.findAll(pageable).map(arquetipoJugadorMapper::toDto);
    }

    /**
     * Get one arquetipoJugador by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ArquetipoJugadorDTO> findOne(Long id) {
        log.debug("Request to get ArquetipoJugador : {}", id);
        return arquetipoJugadorRepository.findById(id).map(arquetipoJugadorMapper::toDto);
    }

    /**
     * Delete the arquetipoJugador by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete ArquetipoJugador : {}", id);
        arquetipoJugadorRepository.deleteById(id);
    }
}
