package com.logicDriveSis.core.infrastructure.adapter.output.persistence.strategy;

import com.logicDriveSis.core.domain.model.Archivo;
import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.Response;
import com.logicDriveSis.core.domain.ports.output.EntregableRepositoryPort;
import com.logicDriveSis.core.domain.ports.output.FileRepositoryPort;
import com.logicDriveSis.core.domain.strategy.IFormularioStrategy;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@Service
public class SyncFilePersistenceAdapter implements IFormularioStrategy {
    private final FileRepositoryPort fileRepositoryPort;
    private final EntregableRepositoryPort entregableRepositoryPort;
    @Override
    public boolean soporta(String seccionCodigo) {
        return "ENVIAR_ANEXO_ACTIVIDAD".equalsIgnoreCase(seccionCodigo);
    }

    @Override
    public Response procesarReglasNegocio(Entregable entregable) {
        Map<String, Object> datos = entregable.getDatosDinamicosJson();

        if (datos != null && datos.containsKey("id")) {

            String location = String.valueOf(datos.get("location"));
            String id = String.valueOf(datos.get("id"));
            String status = String.valueOf(datos.get("status"));

            // Pasamos el objeto directamente para que la clase Archivo lo procese con seguridad
            List<Archivo> archivos = Archivo.fromList(datos.get("archivos")).stream()
                    .peek(archivo -> archivo.setCoordenadas(location))
                    .toList();

            entregableRepositoryPort.actualizarEstadoActividad(id,"1", status);
            fileRepositoryPort.guardarArchivos(archivos, id);

            return Response.builder()
                    .exito(true)
                    .mensaje("URLs generadas correctamente")
                    .body(List.of(Map.of("id", id, "status", status, "location", location)))
                    .build();
        }
        return null;
    }


}
