package com.logicDriveSis.core.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Builder
@Getter
public class WorkflowFirma {
    private final Long id;
    private final Long entregableId;
    private final String usuarioId;
    private final String estadoAnterior;
    private final String estadoNuevo;
    private final String observacion;
    private final LocalDateTime fechaFirma;
}
