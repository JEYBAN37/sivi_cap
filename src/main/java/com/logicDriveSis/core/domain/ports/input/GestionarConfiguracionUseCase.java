package com.logicDriveSis.core.domain.ports.input;

import com.logicDriveSis.core.domain.model.Tenant;

public interface GestionarConfiguracionUseCase {
    Tenant obtenerConfiguracion(String tenantId);
}
