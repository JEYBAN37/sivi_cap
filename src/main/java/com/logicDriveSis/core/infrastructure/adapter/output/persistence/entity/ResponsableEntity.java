package com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity;

import com.logicDriveSis.core.domain.model.Responsable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ResponsableEntity {
    private Long id;
    private String nombre;
    private String perfil;

    public static Responsable toDomain(ResponsableEntity entity) {
        if (entity == null) {
            return null;
        }
        return Responsable.builder()
                .id(String.valueOf(entity.getId()))
                .nombre(entity.getNombre())
                .perfil(entity.getPerfil())
                .build();
    }
}

