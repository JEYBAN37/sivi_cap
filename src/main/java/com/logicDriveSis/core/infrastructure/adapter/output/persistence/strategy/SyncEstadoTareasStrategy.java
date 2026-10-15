package com.logicDriveSis.core.infrastructure.adapter.output.persistence.strategy;

import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.Response;
import com.logicDriveSis.core.domain.strategy.IFormularioStrategy;

public class SyncEstadoTareasStrategy implements IFormularioStrategy {



    @Override
    public boolean soporta(String seccionCodigo) {
        return "ESTADO_TAREA".equalsIgnoreCase(seccionCodigo);
    }

    @Override
    public Response procesarReglasNegocio(Entregable entregable) {
        return null;
    }

}
