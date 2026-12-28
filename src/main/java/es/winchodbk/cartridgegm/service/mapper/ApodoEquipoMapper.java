package es.winchodbk.cartridgegm.service.mapper;

import es.winchodbk.cartridgegm.domain.ApodoEquipo;
import es.winchodbk.cartridgegm.service.dto.ApodoEquipoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ApodoEquipo} and its DTO {@link ApodoEquipoDTO}.
 */
@Mapper(componentModel = "spring")
public interface ApodoEquipoMapper extends EntityMapper<ApodoEquipoDTO, ApodoEquipo> {}
