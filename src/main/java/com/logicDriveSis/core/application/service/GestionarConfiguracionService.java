package com.logicDriveSis.core.application.service;

import com.logicDriveSis.core.domain.exception.BusinessException;
import com.logicDriveSis.core.domain.model.Tenant;
import com.logicDriveSis.core.domain.ports.input.GestionarConfiguracionUseCase;
import com.logicDriveSis.core.domain.ports.output.TenantRepositoryPort;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class GestionarConfiguracionService implements GestionarConfiguracionUseCase {

    private final TenantRepositoryPort tenantRepository;
    @Override
    public Tenant obtenerConfiguracion(String tenantId) {
        // El servicio orquesta la búsqueda a través del puerto de salida
        return tenantRepository.findById(tenantId)
                .orElseThrow(() -> BusinessException.Type.ERROR_BASE.build(
                        "Error el Tenad Id desconocido " + tenantId)
                );
    }
}