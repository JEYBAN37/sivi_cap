package com.logicDriveSis.core.infrastructure.repository;

import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.EntregableConUsuarioEntity;
import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.EntregableEntity;
import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.EntregableXEventosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface EntregableSpringRepository
        extends JpaRepository<EntregableEntity, Long> {
    Optional<EntregableEntity> findByIdAndTenantId(Long id, String tenantId);


    // Buscar si existe un turno/actividad que colisione en horario para la misma persona
    @Query(value = "SELECT * FROM entregables e WHERE e.tenant_id = :tenantId " +
            "AND e.datos_dinamicos_json->>'cedula' = :cedula " +
            "AND e.datos_dinamicos_json->>'fecha' = :fecha " +
            "AND CAST(e.datos_dinamicos_json->>'hora_inicio' AS TIME) < CAST(:horaFin AS TIME) " +
            "AND CAST(e.datos_dinamicos_json->>'hora_fin' AS TIME) > CAST(:horaInicio AS TIME) " +
            "AND e.status_fluxo != 'CANCELADO'" +
            "LIMIT 1",
            nativeQuery = true)
    Optional<EntregableEntity> findActividadSolapada(
            @Param("tenantId") String tenantId,
            @Param("cedula") String cedula,
            @Param("fecha") String fecha,
            @Param("horaInicio") String horaInicio,
            @Param("horaFin") String horaFin);

    @Modifying
    @Query(value = "DELETE FROM entregables e WHERE e.tenant_id = :tenantId " +
            "AND TRIM(e.datos_dinamicos_json->>'cedula') = TRIM(:cedula) " +
            "AND (:fecha IS NULL OR TRIM(:fecha) = '' OR TRIM(e.datos_dinamicos_json->>'fecha') = TRIM(:fecha)) " +
            "AND (:horaInicio IS NULL OR TRIM(:horaInicio) = '' OR TRIM(e.datos_dinamicos_json->>'hora_inicio') = TRIM(:horaInicio))",
            nativeQuery = true)
    void deleteByClaveUnica(
            @Param("tenantId") String tenantId,
            @Param("cedula") String cedula,
            @Param("fecha") String fecha,
            @Param("horaInicio") String horaInicio);

    @Query(value = "SELECT " +
            "  e.id AS id, " +
            "  e.datos_dinamicos_json::text AS datosDinamicosJson, " +
            "  u.nombre AS nombre, " +
            "  u.perfil AS perfil, " +
            "  u.telefono AS telefono, " +
            "  u.cedula AS cedula, " +
            "  u.red AS red, " +
            "  u.id AS userId, " +
            "  u.ebs AS ebs, " +
            "  e.status_fluxo AS statusFluxo, " +
            "  '' AS archivos " +
            "FROM entregables e " +
            "LEFT JOIN usuarios u ON TRIM(e.datos_dinamicos_json->>'cedula') = TRIM(u.cedula) " +
            "WHERE e.tenant_id = :tenantId " +
            "  AND (CAST(:formularioId AS VARCHAR) IS NULL OR e.formulario_id = :formularioId) " +
            "  AND (CAST(:fechaInicio AS VARCHAR) IS NULL OR e.datos_dinamicos_json->>'fecha' >= :fechaInicio) " +
            "  AND (CAST(:fechaFin AS VARCHAR) IS NULL OR e.datos_dinamicos_json->>'fecha' <= :fechaFin)",
            nativeQuery = true)
    List<EntregableConUsuarioEntity> findActividadesCronograma(
            @Param("tenantId") String tenantId,
            @Param("formularioId") String formularioId,
            @Param("fechaInicio") String fechaInicio,
            @Param("fechaFin") String fechaFin
    );

    @Query(value = "SELECT " +
            "  e.id AS id, " +
            "  e.datos_dinamicos_json::text AS \"datosDinamicosJson\", " +
            "  u.nombre AS nombre, " +
            "  u.perfil AS perfil, " +
            "  u.telefono AS telefono, " +
            "  u.cedula AS cedula, " +
            "  u.red AS red, " +
            "  u.id AS userId, " +
            "  u.ebs AS ebs, " +
            "  e.status_fluxo AS statusFluxo, " +
            "  (SELECT COALESCE(jsonb_agg(jsonb_build_object( " +
            "        'url', a.url, " +
            "        'fechaCaptura', a.fecha_creacion, " +
            "        'coordenadas', a.coordenadas " +
            "      )), '[]'::jsonb)::text " +
            "   FROM archivos a WHERE a.entregable_id = e.id) AS archivos " +
            "FROM entregables e " +
            "LEFT JOIN usuarios u ON TRIM(e.datos_dinamicos_json->>'cedula') = TRIM(u.cedula) " +
            "WHERE e.id = :actividadId",
            nativeQuery = true)
    Optional<EntregableConUsuarioEntity> findByIdAndTenantIdActividad(@Param("actividadId") Long actividadId);

    @Query(value = "SELECT " +
            "  u.id::text AS userId, " +
            "  u.nombre AS nombre, " +
            "  u.perfil AS perfil, " +
            "  u.telefono AS telefono, " +
            "  u.cedula AS cedula, " +
            "  u.red AS red, " +
            "  u.ebs AS ebs, " +
            "  COALESCE( " +
            "    json_agg( " +
            "      json_build_object( " +
            "        'id', e.id, " +
            "        'datosDinamicosJson', e.datos_dinamicos_json, " +
            "        'statusFluxo', e.status_fluxo " +
            "      ) " +
            "    ) FILTER (WHERE e.id IS NOT NULL), '[]'::json " +
            "  )::text AS eventosJson " +
            "FROM usuarios u " +
            "LEFT JOIN entregables e " +
            "  ON TRIM(e.datos_dinamicos_json->>'cedula') = TRIM(u.cedula) " +
            "  AND e.tenant_id = :formularioId " +
            "  AND (CAST(:fechaInicio AS text) IS NULL OR e.datos_dinamicos_json->>'fecha' >= :fechaInicio) " +
            "  AND (CAST(:fechaFin AS text) IS NULL OR e.datos_dinamicos_json->>'fecha' <= :fechaFin) " +
            "WHERE TRIM(u.id::text) = TRIM(:userId) " +
            "GROUP BY u.id, u.nombre, u.perfil, u.telefono, u.cedula, u.red",
            nativeQuery = true)
    List<EntregableXEventosEntity> findActividadesXresponsable (
                                                @Param("formularioId") String formularioId,
                                                @Param("fechaInicio") String fechaInicio,
                                                @Param("fechaFin") String fechaFin,
                                                @Param("userId") String userId
    );
}