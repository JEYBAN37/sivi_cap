package com.logicDriveSis.core.domain.strategy;

import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class FormularioStrategyFactory {
    private final List<IFormularioStrategy> strategies;

    public IFormularioStrategy getStrategy(String seccionCodigo) {
        return strategies.stream()
                .filter(s -> s.soporta(seccionCodigo))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No hay estrategia para: " + seccionCodigo));
    }
}
