package es.winchodbk.cartridgegm.repository;

import es.winchodbk.cartridgegm.domain.ArquetipoJugador;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ArquetipoJugador entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ArquetipoJugadorRepository extends JpaRepository<ArquetipoJugador, Long>, JpaSpecificationExecutor<ArquetipoJugador> {}
