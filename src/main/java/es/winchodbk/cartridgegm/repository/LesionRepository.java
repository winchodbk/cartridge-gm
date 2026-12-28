package es.winchodbk.cartridgegm.repository;

import es.winchodbk.cartridgegm.domain.Lesion;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Lesion entity.
 */
@SuppressWarnings("unused")
@Repository
public interface LesionRepository extends JpaRepository<Lesion, Long>, JpaSpecificationExecutor<Lesion> {}
