package es.winchodbk.cartridgegm.repository;

import es.winchodbk.cartridgegm.domain.PresetLiga;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the PresetLiga entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PresetLigaRepository extends JpaRepository<PresetLiga, Long>, JpaSpecificationExecutor<PresetLiga> {}
