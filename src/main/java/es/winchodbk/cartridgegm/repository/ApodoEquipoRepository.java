package es.winchodbk.cartridgegm.repository;

import es.winchodbk.cartridgegm.domain.ApodoEquipo;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ApodoEquipo entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ApodoEquipoRepository extends JpaRepository<ApodoEquipo, Long>, JpaSpecificationExecutor<ApodoEquipo> {}
