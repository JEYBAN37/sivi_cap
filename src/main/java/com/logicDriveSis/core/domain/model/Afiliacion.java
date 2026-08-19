package com.logicDriveSis.core.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Builder
@AllArgsConstructor
@Getter
public class Afiliacion {
    private final Long id;
    private final String usuarioId;
    private final String tenantId;
    private final String rolCodigo;
    private boolean activo;


    // Lógica de validación de contexto
    public boolean puedeAcceder(String seccionCodigo) {
        // Aquí se consultaría la configuración del Rol
        return this.activo;
    }
}