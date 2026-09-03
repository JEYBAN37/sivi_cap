package com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity;

import com.logicDriveSis.core.domain.model.EntregableConUsuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class EntregableConUsuarioEntity {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private Long id;
    private String datosDinamicosJson;
    private String nombre;
    private String perfil;
    private String telefono;
    private String cedula;
    private String red;
    private Long userId;
    private String ebs;
    private String statusFluxo;

    public static EntregableConUsuario toDomain(EntregableConUsuarioEntity entity) {

        Map<String, Object> jsonMap = null;
        if (entity.getDatosDinamicosJson() != null) {
            try {
                jsonMap = MAPPER.readValue(entity.getDatosDinamicosJson(), new TypeReference<Map<String, Object>>() {});
            } catch (Exception e) {
                jsonMap = Map.of();
            }
        }

        return EntregableConUsuario.builder()
                .id(entity.getId())
                .datosDinamicosJson(jsonMap)
                .nombrePersona(entity.getNombre())
                .perfil(entity.getPerfil())
                .celular(entity.getTelefono())
                .cedula(entity.getCedula())
                .red(entity.getRed())
                .userId(entity.getUserId())
                .ebs(entity.getEbs())
                .status(entity.getStatusFluxo())
                .build();
    }

}
