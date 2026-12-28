package es.winchodbk.cartridgegm.service.mapper;

import es.winchodbk.cartridgegm.domain.Lesion;
import es.winchodbk.cartridgegm.service.dto.LesionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Lesion} and its DTO {@link LesionDTO}.
 */
@Mapper(componentModel = "spring")
public interface LesionMapper extends EntityMapper<LesionDTO, Lesion> {}
