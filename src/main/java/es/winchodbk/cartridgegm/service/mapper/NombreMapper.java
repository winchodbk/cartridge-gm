package es.winchodbk.cartridgegm.service.mapper;

import es.winchodbk.cartridgegm.domain.Nombre;
import es.winchodbk.cartridgegm.service.dto.NombreDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Nombre} and its DTO {@link NombreDTO}.
 */
@Mapper(componentModel = "spring")
public interface NombreMapper extends EntityMapper<NombreDTO, Nombre> {}
