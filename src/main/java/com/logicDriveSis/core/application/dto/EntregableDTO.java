package com.logicDriveSis.core.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class EntregableDTO{
    private String seccionCodigo;
    private String latSubmission;
    private String lonSubmission;
    private String formularioId;
    private Map<String, Object> datosDinamicosJson;
}