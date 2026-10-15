package com.logicDriveSis.core.infrastructure.adapter.output.persistence.strategy;

import com.logicDriveSis.core.domain.model.Archivo;
import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.Response;
import com.logicDriveSis.core.domain.ports.output.FileRepositoryPort;
import com.logicDriveSis.core.domain.strategy.IFormularioStrategy;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@Service
public class SendUrlDocumentStrategy implements IFormularioStrategy {

    private final FileRepositoryPort repository;

    @Override
    public boolean soporta(String seccionCodigo) {
        return "ENVIAR_URL_DOCUMENTO".equalsIgnoreCase(seccionCodigo);
    }

    @Override
    public Response procesarReglasNegocio(Entregable entregable) {
        Map<String, Object> datos = entregable.getDatosDinamicosJson();

        if (datos != null && datos.containsKey("archivos")) {
            // Pasamos el objeto directamente para que la clase Archivo lo procese con seguridad
            List<Archivo> archivos = Archivo.fromList(datos.get("archivos"));

            List<Map<String, Object>> urls = repository.generarUrl(archivos);

            return Response.builder()
                    .exito(true)
                    .mensaje("URLs generadas correctamente")
                    .body(urls)
                    .build();
        }
        return null;
    }

}
