package com.logicDriveSis.core.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Response {
    private boolean exito;
    private String mensaje;
    private int creados;
    private int eliminados;
    private int errores;
    private List<Map<String, Object>> body;
}
