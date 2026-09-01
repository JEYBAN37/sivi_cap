package com.logicDriveSis.core.infrastructure.repository;
import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.ResponsableEntity;
import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UsuarioSpringRepository extends JpaRepository<UsuarioEntity, Long> {
    List<UsuarioEntity> findAllByCedulaIn(List<String> usuarios);

    @Query(value = "SELECT DISTINCT " +
            "  u.id AS id, " +
            "  u.nombre AS nombre, " +
            "  u.perfil " +
            "FROM usuarios u " +
            "LEFT JOIN entregables e ON TRIM(e.datos_dinamicos_json->>'cedula') = TRIM(u.cedula) " +
            "WHERE (:fechaActvidad IS NULL OR :fechaActvidad = '' OR e.datos_dinamicos_json->>'fecha' >= :fechaActvidad)" +
            "AND u.cuenta_bloqueada = false " ,
            nativeQuery = true)
    List<ResponsableEntity> findWithActiviesInDate(@Param("fechaActvidad") String fechaActvidad);
}
