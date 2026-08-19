package com.logicDriveSis.core.application.mapper;

import com.logicDriveSis.core.application.dto.ConfiguracionDTO;
import com.logicDriveSis.core.domain.model.Tenant;

public class ConfiguracionMapper {
    public static ConfiguracionDTO toDTO(Tenant tenant) {
        return new ConfiguracionDTO(
                tenant.getId(),
                tenant.getNombre(),
                tenant.getConfiguracionBranding(), // Asumiendo que el modelo tiene estos getters
                tenant.getReglasValidacion()
        );
    }
}