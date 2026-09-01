package com.logicDriveSis.core.domain.model;


import lombok.*;

import java.util.Map;
import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Entregable {
    private Long id;
    private String tenantId;
    private String formularioId;
    private String latSubmission;
    private String lonSubmission;
    private String seccionCodigo;
    private Map<String, Object> datosDinamicosJson;
    private String statusFluxo;
    private  LocalDateTime fechaCreacion;


    // Método de negocio para transicionar estado
    public void transicionarEstado(String nuevoEstado) {
        // Aquí podrías agregar validaciones: ¿Es el estado válido según el workflow?
        this.statusFluxo = nuevoEstado;
    }

}