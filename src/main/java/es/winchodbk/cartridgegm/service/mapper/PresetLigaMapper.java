package es.winchodbk.cartridgegm.service.mapper;

import es.winchodbk.cartridgegm.domain.PresetLiga;
import es.winchodbk.cartridgegm.service.dto.PresetLigaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link PresetLiga} and its DTO {@link PresetLigaDTO}.
 */
@Mapper(componentModel = "spring")
public interface PresetLigaMapper extends EntityMapper<PresetLigaDTO, PresetLiga> {}
