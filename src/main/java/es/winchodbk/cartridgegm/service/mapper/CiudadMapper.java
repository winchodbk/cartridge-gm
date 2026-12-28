package es.winchodbk.cartridgegm.service.mapper;

import es.winchodbk.cartridgegm.domain.Ciudad;
import es.winchodbk.cartridgegm.service.dto.CiudadDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Ciudad} and its DTO {@link CiudadDTO}.
 */
@Mapper(componentModel = "spring")
public interface CiudadMapper extends EntityMapper<CiudadDTO, Ciudad> {}
