package com.logicDriveSis.core.infrastructure.config;

import com.logicDriveSis.core.application.service.ProcesarEntregableService;
import com.logicDriveSis.core.domain.ports.input.ProcesarEntregableUseCase;
import com.logicDriveSis.core.domain.strategy.FormularioStrategyFactory;
import com.logicDriveSis.core.domain.strategy.IFormularioStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ApplicationConfig {
    @Bean
    public ProcesarEntregableUseCase procesarEntregableUseCase(
                List<IFormularioStrategy> strategies) {

        // Inyectamos la lista de estrategias automáticamente
        FormularioStrategyFactory factory = new FormularioStrategyFactory(strategies);
        return new ProcesarEntregableService(factory);
    }
}
