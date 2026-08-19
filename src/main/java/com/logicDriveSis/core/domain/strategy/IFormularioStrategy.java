package com.logicDriveSis.core.domain.strategy;

import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.Response;

public interface IFormularioStrategy {
    // Lógica pura de validación y transformación
    Response procesarReglasNegocio(Entregable entregable);

    // Identificador para que la factoría sepa cuál inyectar
    boolean soporta(String seccionCodigo);
}
