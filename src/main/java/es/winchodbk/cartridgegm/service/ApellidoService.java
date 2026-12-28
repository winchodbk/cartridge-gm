package es.winchodbk.cartridgegm.service;

import es.winchodbk.cartridgegm.domain.Apellido;
import es.winchodbk.cartridgegm.repository.ApellidoRepository;
import es.winchodbk.cartridgegm.service.dto.ApellidoDTO;
import es.winchodbk.cartridgegm.service.mapper.ApellidoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link es.winchodbk.cartridgegm.domain.Apellido}.
 */
@Service
@Transactional
public class ApellidoService {

    private final Logger log = LoggerFactory.getLogger(ApellidoService.class);

    private final ApellidoRepository apellidoRepository;

    private final ApellidoMapper apellidoMapper;

    public ApellidoService(ApellidoRepository apellidoRepository, ApellidoMapper apellidoMapper) {
        this.apellidoRepository = apellidoRepository;
        this.apellidoMapper = apellidoMapper;
    }

    /**
     * Save a apellido.
     *
     * @param apellidoDTO the entity to save.
     * @return the persisted entity.
     */
    public ApellidoDTO save(ApellidoDTO apellidoDTO) {
        log.debug("Request to save Apellido : {}", apellidoDTO);
        Apellido apellido = apellidoMapper.toEntity(apellidoDTO);
        apellido = apellidoRepository.save(apellido);
        return apellidoMapper.toDto(apellido);
    }

    /**
     * Update a apellido.
     *
     * @param apellidoDTO the entity to save.
     * @return the persisted entity.
     */
    public ApellidoDTO update(ApellidoDTO apellidoDTO) {
        log.debug("Request to update Apellido : {}", apellidoDTO);
        Apellido apellido = apellidoMapper.toEntity(apellidoDTO);
        apellido = apellidoRepository.save(apellido);
        return apellidoMapper.toDto(apellido);
    }

    /**
     * Partially update a apellido.
     *
     * @param apellidoDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ApellidoDTO> partialUpdate(ApellidoDTO apellidoDTO) {
        log.debug("Request to partially update Apellido : {}", apellidoDTO);

        return apellidoRepository
            .findById(apellidoDTO.getId())
            .map(existingApellido -> {
                apellidoMapper.partialUpdate(existingApellido, apellidoDTO);

                return existingApellido;
            })
            .map(apellidoRepository::save)
            .map(apellidoMapper::toDto);
    }

    /**
     * Get all the apellidos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ApellidoDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Apellidos");
        return apellidoRepository.findAll(pageable).map(apellidoMapper::toDto);
    }

    /**
     * Get one apellido by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ApellidoDTO> findOne(Long id) {
        log.debug("Request to get Apellido : {}", id);
        return apellidoRepository.findById(id).map(apellidoMapper::toDto);
    }

    /**
     * Delete the apellido by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Apellido : {}", id);
        apellidoRepository.deleteById(id);
    }
}
