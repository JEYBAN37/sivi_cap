package com.logicDriveSis.core.domain.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.Map;
import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@Getter
public class Entregable {
    private final Long id;
    private final String tenantId;
    private final String formularioId;
    private final String latSubmission;
    private final String lonSubmission;
    private final String seccionCodigo;
    private Map<String, Object> datosDinamicosJson;
    private String statusFluxo;
    private final LocalDateTime fechaCreacion;


    // Método de negocio para transicionar estado
    public void transicionarEstado(String nuevoEstado) {
        // Aquí podrías agregar validaciones: ¿Es el estado válido según el workflow?
        this.statusFluxo = nuevoEstado;
    }

}