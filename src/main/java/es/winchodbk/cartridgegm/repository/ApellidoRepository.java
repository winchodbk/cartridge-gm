package es.winchodbk.cartridgegm.repository;

import es.winchodbk.cartridgegm.domain.Apellido;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Apellido entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ApellidoRepository extends JpaRepository<Apellido, Long>, JpaSpecificationExecutor<Apellido> {}
