package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.Nombre;
import es.winchodbk.cartridgegm.repository.NombreRepository;
import es.winchodbk.cartridgegm.service.dto.NombreDTO;
import es.winchodbk.cartridgegm.service.mapper.NombreMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link es.winchodbk.cartridgegm.domain.Nombre}.
 */
@Service
@Transactional
public class NombreService {

    private final Logger log = LoggerFactory.getLogger(NombreService.class);

    private final NombreRepository nombreRepository;

    private final NombreMapper nombreMapper;

    public NombreService(NombreRepository nombreRepository, NombreMapper nombreMapper) {
        this.nombreRepository = nombreRepository;
        this.nombreMapper = nombreMapper;
    }

    /**
     * Save a nombre.
     *
     * @param nombreDTO the entity to save.
     * @return the persisted entity.
     */
    public NombreDTO save(NombreDTO nombreDTO) {
        log.debug("Request to save Nombre : {}", nombreDTO);
        Nombre nombre = nombreMapper.toEntity(nombreDTO);
        nombre = nombreRepository.save(nombre);
        return nombreMapper.toDto(nombre);
    }

    /**
     * Update a nombre.
     *
     * @param nombreDTO the entity to save.
     * @return the persisted entity.
     */
    public NombreDTO update(NombreDTO nombreDTO) {
        log.debug("Request to update Nombre : {}", nombreDTO);
        Nombre nombre = nombreMapper.toEntity(nombreDTO);
        nombre = nombreRepository.save(nombre);
        return nombreMapper.toDto(nombre);
    }

    /**
     * Partially update a nombre.
     *
     * @param nombreDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<NombreDTO> partialUpdate(NombreDTO nombreDTO) {
        log.debug("Request to partially update Nombre : {}", nombreDTO);

        return nombreRepository
            .findById(nombreDTO.getId())
            .map(existingNombre -> {
                nombreMapper.partialUpdate(existingNombre, nombreDTO);

                return existingNombre;
            })
            .map(nombreRepository::save)
            .map(nombreMapper::toDto);
    }

    /**
     * Get all the nombres.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<NombreDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Nombres");
        return nombreRepository.findAll(pageable).map(nombreMapper::toDto);
    }

    /**
     * Get one nombre by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<NombreDTO> findOne(Long id) {
        log.debug("Request to get Nombre : {}", id);
        return nombreRepository.findById(id).map(nombreMapper::toDto);
    }

    /**
     * Delete the nombre by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Nombre : {}", id);
        nombreRepository.deleteById(id);
    }
}
