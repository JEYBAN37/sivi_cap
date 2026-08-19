package com.logicDriveSis.core.domain.ports.input;

import com.logicDriveSis.core.domain.model.Response;

import java.util.Map;

public interface ProcesarEntregableUseCase {
    Response ejecutar(
            String tenantId,
            String seccionCodigo,
            String latSubmission,
            String lonSubmission,
            String formularioId,
            Map<String, Object> datos);
}
