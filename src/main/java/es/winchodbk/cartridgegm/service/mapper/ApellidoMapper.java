package es.winchodbk.cartridgegm.service.mapper;

import es.winchodbk.cartridgegm.domain.Apellido;
import es.winchodbk.cartridgegm.service.dto.ApellidoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Apellido} and its DTO {@link ApellidoDTO}.
 */
@Mapper(componentModel = "spring")
public interface ApellidoMapper extends EntityMapper<ApellidoDTO, Apellido> {}
