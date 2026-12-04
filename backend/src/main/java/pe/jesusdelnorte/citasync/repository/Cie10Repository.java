package pe.jesusdelnorte.citasync.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.jesusdelnorte.citasync.domain.Cie10;

/**
 * Spring Data JPA repository for the Cie10 entity.
 */
@SuppressWarnings("unused")
@Repository
public interface Cie10Repository extends JpaRepository<Cie10, Long>, JpaSpecificationExecutor<Cie10> {
    boolean existsByCodigo(String codigo);

    @Query(
        "select cie10 from Cie10 cie10 where lower(cie10.codigo) like lower(concat('%', :texto, '%')) or lower(cie10.descripcion) like lower(concat('%', :texto, '%'))"
    )
    Page<Cie10> buscar(@Param("texto") String texto, Pageable pageable);
}
