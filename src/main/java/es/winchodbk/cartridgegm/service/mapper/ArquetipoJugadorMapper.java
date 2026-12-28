package es.winchodbk.cartridgegm.service.mapper;

import es.winchodbk.cartridgegm.domain.ArquetipoJugador;
import es.winchodbk.cartridgegm.service.dto.ArquetipoJugadorDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ArquetipoJugador} and its DTO {@link ArquetipoJugadorDTO}.
 */
@Mapper(componentModel = "spring")
public interface ArquetipoJugadorMapper extends EntityMapper<ArquetipoJugadorDTO, ArquetipoJugador> {}
