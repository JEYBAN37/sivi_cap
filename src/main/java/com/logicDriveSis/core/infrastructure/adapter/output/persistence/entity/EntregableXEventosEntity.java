package com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity;


import com.logicDriveSis.core.domain.model.EntregableXEventos;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class EntregableXEventosEntity {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private String userId;
    private String nombre;
    private String perfil;
    private String telefono;
    private String cedula;
    private String red;
    private String ebs;
    private String eventosJson;

    public static EntregableXEventos toDomain(EntregableXEventosEntity entity) {
        List<Map<String, Object>> jsonMap = Collections.emptyList();

        if (entity.getEventosJson() != null && !entity.getEventosJson().isBlank()) {
            try {
                // 1. Leemos como List<Map<...>> porque la SQL devuelve un Array JSON [...]
                jsonMap = MAPPER.readValue(
                        entity.getEventosJson(),
                        new TypeReference<List<Map<String, Object>>>() {}
                );
            } catch (Exception e) {
                // 2. Si falla el parseo, asignamos una lista vacía limpia
                jsonMap = Collections.emptyList();
            }
        }

        return EntregableXEventos.builder()
                .userId(entity.getUserId())
                .nombre(entity.getNombre())
                .perfil(entity.getPerfil())
                .telefono(entity.getTelefono())
                .cedula(entity.getCedula())
                .red(entity.getRed())
                .ebs(entity.getEbs())
                .eventos(jsonMap)
                .build();
    }
}