package com.logicDriveSis.core.application.service;

import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.Response;
import com.logicDriveSis.core.domain.ports.input.ProcesarEntregableUseCase;
import com.logicDriveSis.core.domain.strategy.FormularioStrategyFactory;
import com.logicDriveSis.core.domain.strategy.IFormularioStrategy;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@AllArgsConstructor
public class ProcesarEntregableService implements ProcesarEntregableUseCase {
    private final FormularioStrategyFactory strategyFactory;


    @Override
    public Response ejecutar(String tenantId,
                             String seccionCodigo,
                             String latSubmission,
                             String lonSubmission,
                             String formularioId,
                             Map<String, Object> datos) {

        // 1. Crear el objeto de dominio
        Entregable entregable = Entregable.builder()
                .id(null)
                .tenantId(tenantId)
                .seccionCodigo(seccionCodigo)
                .formularioId(formularioId)
                .latSubmission(latSubmission)
                .lonSubmission(lonSubmission)
                .statusFluxo("PENDIENTE")
                .fechaCreacion(LocalDateTime.now())
                .datosDinamicosJson(datos)
                .build();


        // 2. Inyectar estrategia dinámica
        IFormularioStrategy strategy = strategyFactory.getStrategy(seccionCodigo);

        // 3. Procesar reglas de negocio
        return strategy.procesarReglasNegocio(entregable);

    }
}
