package com.logicDriveSis.core.infrastructure.adapter.output.persistence.strategy;

import com.logicDriveSis.core.domain.exception.BusinessException;
import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.EntregableConUsuario;
import com.logicDriveSis.core.domain.model.Response;
import com.logicDriveSis.core.domain.ports.output.EntregableRepositoryPort;
import com.logicDriveSis.core.domain.strategy.IFormularioStrategy;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

import static com.logicDriveSis.core.domain.model.EntregableConUsuario.mapToJson;

@AllArgsConstructor
@Service
public class GetActividadStrategy implements IFormularioStrategy {
    private final EntregableRepositoryPort repository;

    @Override
    public boolean soporta(String seccionCodigo) {
        return "TRAER_ACTIVIDAD_CRONOGRAMA".equalsIgnoreCase(seccionCodigo);
    }

    @Override
    public Response procesarReglasNegocio(Entregable entregable) {
        Map<String, Object> datos = entregable.getDatosDinamicosJson();
        if (datos != null && datos.containsKey("actividadId")) {
            Long actividadId = Long.valueOf(datos.get("actividadId").toString());

            EntregableConUsuario e =  repository.obtenerActividadPorClaveUnica(actividadId)
                    .orElseThrow(
                            () -> BusinessException.Type.CONFLICTO_HORARIO.build("Actividad no encontrada: " + actividadId)
                    );

            return Response.builder()
                    .exito(true)
                    .mensaje("Actividad encontrada")
                    .body(List.of(mapToJson(e)))
                    .build();
        }

        return null;
    }

}
