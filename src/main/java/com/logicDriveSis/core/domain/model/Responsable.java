package com.logicDriveSis.core.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Map;

@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Responsable {
    private String nombre;
    private String id;
    private String perfil;

    public static Map<String,Object> toMap (Responsable json) {
        return Map.of(
                "nombre", json.getNombre(),
                "id", json.getId(),
                "perfil", json.getPerfil()
        );
    }
}
