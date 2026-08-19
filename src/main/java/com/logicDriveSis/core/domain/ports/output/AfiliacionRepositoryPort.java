package com.logicDriveSis.core.domain.ports.output;

import com.logicDriveSis.core.domain.model.Afiliacion;
import java.util.Optional;

public interface AfiliacionRepositoryPort {
    Optional<Afiliacion> buscarAfiliacion(String usuarioId, String tenantId);
}
