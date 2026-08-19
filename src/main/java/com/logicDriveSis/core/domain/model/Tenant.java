package com.logicDriveSis.core.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.Map;

@Builder
@AllArgsConstructor
@Getter
public class Tenant {

    private final String id;
    private String nombre;
    private Map<String, Object> configuracionBranding;
    private Map<String, Object> reglasValidacion;
    private boolean activo;


    // Lógica para actualizar configuración sin modificar la DB directamente
    public void actualizarConfiguracion(Map<String, Object> nuevaConfig) {
        this.configuracionBranding = nuevaConfig;
    }
}