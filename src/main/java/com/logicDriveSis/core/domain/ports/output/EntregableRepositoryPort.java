package com.logicDriveSis.core.domain.ports.output;

import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.EntregableConUsuario;
import com.logicDriveSis.core.domain.model.EntregableXEventos;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.Optional;

public interface EntregableRepositoryPort {
    void guardar(Entregable entregable);
    Optional<Entregable> buscarPorId(Long id, String tenantId);
    Optional<Entregable> buscarActividadSolapada(String tenantId, String cedula, String fecha, String horaInicio, String horaFin);
    void eliminarPorClaveUnica(String tenantId, String cedula, String fecha, String horaInicio);
    List<EntregableConUsuario> obtenerActividadesCronograma(String tenantId, String fechaInicio, String fechaFin, String formularioId);
    Optional<EntregableConUsuario> obtenerActividadPorClaveUnica(Long id);
    List<EntregableXEventos> obtenerActividadesXresponsable(String tenantId, String fechaInicio, String fechaFin, String usuarioId);
    void actualizarEstadoActividad(String id, String tenantId, String statusFluxo);
}
