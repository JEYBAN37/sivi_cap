package com.logicDriveSis.core.application.dto;

import java.util.Map;

public record ConfiguracionDTO(String tenantId,
                               String nombreEmpresa,
                               Map<String, Object> branding,
                               Map<String, Object> reglasValidacion) {
}
