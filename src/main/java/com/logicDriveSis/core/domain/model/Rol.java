package com.logicDriveSis.core.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@AllArgsConstructor
@Getter
public class Rol {
    private final String codigo;
    private final String nombre;
    private List<String> permisos; // ej: ["LEER", "ESCRIBIR", "APROBAR"]

    public boolean tienePermiso(String permiso) {
        return permisos.contains(permiso);
    }
}
