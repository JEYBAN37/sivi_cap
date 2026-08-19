package com.logicDriveSis.core.infrastructure.adapter.input;

import com.logicDriveSis.core.application.dto.EntregableDTO;
import com.logicDriveSis.core.domain.model.Response;
import com.logicDriveSis.core.domain.ports.input.ProcesarEntregableUseCase;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/entregables")
public class EntregableController {

    private final ProcesarEntregableUseCase procesarUseCase;

    public EntregableController(ProcesarEntregableUseCase procesarUseCase) {
        this.procesarUseCase = procesarUseCase;
    }

    @PostMapping( consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Response> crearEntregable(@RequestBody EntregableDTO dto) {
        // Obtenemos el tenant del contexto de seguridad (JWT)
       // String tenantId = SecurityContext.getTenantId();

        String tenantId = "1";

        return ResponseEntity.ok(procesarUseCase.ejecutar(
                tenantId,
                dto.getSeccionCodigo(),
                dto.getLatSubmission(),
                dto.getLonSubmission(),
                dto.getFormularioId(),
                dto.getDatosDinamicosJson()
        ));
    }
}