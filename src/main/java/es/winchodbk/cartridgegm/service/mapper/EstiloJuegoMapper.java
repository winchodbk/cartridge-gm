package es.winchodbk.cartridgegm.service.mapper;

import es.winchodbk.cartridgegm.domain.EstiloJuego;
import es.winchodbk.cartridgegm.service.dto.EstiloJuegoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EstiloJuego} and its DTO {@link EstiloJuegoDTO}.
 */
@Mapper(componentModel = "spring")
public interface EstiloJuegoMapper extends EntityMapper<EstiloJuegoDTO, EstiloJuego> {}
