package es.winchodbk.cartridgegm.repository;

import es.winchodbk.cartridgegm.domain.Nombre;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Nombre entity.
 */
@SuppressWarnings("unused")
@Repository
public interface NombreRepository extends JpaRepository<Nombre, Long>, JpaSpecificationExecutor<Nombre> {}
