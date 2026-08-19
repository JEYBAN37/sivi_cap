package com.logicDriveSis.core.domain.exception;


import com.logicDriveSis.core.domain.exception.codigos.TipoError;

public record Error(
        String id,
        TipoError tipo,
        String mensaje,
        String detalle) {
}
