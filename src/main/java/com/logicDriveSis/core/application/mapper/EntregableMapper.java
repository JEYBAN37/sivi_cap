package com.logicDriveSis.core.application.mapper;

import com.logicDriveSis.core.application.dto.EntregableDTO;
import com.logicDriveSis.core.domain.model.Entregable;

public class EntregableMapper {
    public static Entregable toDomain (EntregableDTO dto , String tenantId){
        return Entregable.builder()
                .id(null)
                .tenantId(tenantId)
                .seccionCodigo(dto.getSeccionCodigo())
                .datosDinamicosJson(dto.getDatosDinamicosJson())
                .build();
    }


}
