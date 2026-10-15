package com.logicDriveSis.core.infrastructure.adapter.output.persistence;

import com.logicDriveSis.core.domain.exception.BusinessException;
import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.EntregableConUsuario;
import com.logicDriveSis.core.domain.model.EntregableXEventos;
import com.logicDriveSis.core.domain.ports.output.EntregableRepositoryPort;
import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.EntregableConUsuarioEntity;
import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.EntregableEntity;
import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.EntregableXEventosEntity;
import com.logicDriveSis.core.infrastructure.repository.EntregableSpringRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class EntregablePersistenceAdapter implements EntregableRepositoryPort {
    private final EntregableSpringRepository repository;

    @Override
    public void guardar(Entregable entregable) {
        // Convertimos el modelo de dominio a Entidad JPA
        EntregableEntity entity = EntregableEntity.fromDomain(entregable);
        repository.save(entity);
    }

    @Override
    public Optional<Entregable> buscarPorId(Long id, String tenantId) {
        return repository.findByIdAndTenantId(id, tenantId)
                .map(EntregableEntity::toDomain);
    }

    @Override
    public Optional<Entregable> buscarActividadSolapada(String tenantId, String cedula, String fecha, String horaInicio, String horaFin) {
        return repository.findActividadSolapada(tenantId, cedula, fecha, horaInicio, horaFin)
                .map(EntregableEntity::toDomain);
    }


    @Override
    @Transactional
    public void eliminarPorClaveUnica(String tenantId, String cedula, String fecha, String horaInicio) {
        repository.deleteByClaveUnica(tenantId, cedula, fecha, horaInicio);
    }

    @Override
    public List<EntregableConUsuario> obtenerActividadesCronograma(String tenantId, String fechaInicio, String fechaFin, String formularioId) {
        return repository.findActividadesCronograma(tenantId, formularioId, fechaInicio, fechaFin).stream()
                .map(EntregableConUsuarioEntity::toDomain)
                .toList();
    }

    @Override
    public Optional<EntregableConUsuario> obtenerActividadPorClaveUnica(Long id) {
        return repository.findByIdAndTenantIdActividad(id)
                .map(EntregableConUsuarioEntity::toDomain);
    }

    @Override
    public List<EntregableXEventos> obtenerActividadesXresponsable(String tenantId, String fechaInicio, String fechaFin, String userId) {
        return repository.findActividadesXresponsable(tenantId, fechaInicio, fechaFin, userId).stream()
                .map(EntregableXEventosEntity::toDomain)
                .toList();
    }

    @Override
    @Transactional
    public void actualizarEstadoActividad(String id, String tenantId, String statusFluxo) {
        Optional<EntregableEntity> optionalEntity = repository.findByIdAndTenantId(Long.parseLong(id), tenantId);
        if (optionalEntity.isPresent()) {
            EntregableEntity entity = optionalEntity.get();
            entity.setStatusFluxo(statusFluxo);
            repository.save(entity);
        } else {
            throw BusinessException.Type.ERROR_BASE.build("No se encontró la actividad con id: " + id + " y tenantId: " + tenantId);
        }
    }

}
