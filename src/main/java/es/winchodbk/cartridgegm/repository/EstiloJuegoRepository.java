package es.winchodbk.cartridgegm.repository;

import es.winchodbk.cartridgegm.domain.EstiloJuego;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the EstiloJuego entity.
 */
@SuppressWarnings("unused")
@Repository
public interface EstiloJuegoRepository extends JpaRepository<EstiloJuego, Long>, JpaSpecificationExecutor<EstiloJuego> {}
