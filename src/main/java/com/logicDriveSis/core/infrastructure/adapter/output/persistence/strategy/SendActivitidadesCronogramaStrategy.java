package com.logicDriveSis.core.infrastructure.adapter.output.persistence.strategy;

import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.EntregableConUsuario;
import com.logicDriveSis.core.domain.model.Response;
import com.logicDriveSis.core.domain.ports.output.EntregableRepositoryPort;
import com.logicDriveSis.core.domain.strategy.IFormularioStrategy;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import static com.logicDriveSis.core.domain.helpers.HelperNomalizarFecha.obtenerCadenaLimpia;

@AllArgsConstructor
@Service
public class SendActivitidadesCronogramaStrategy implements IFormularioStrategy {
    private final EntregableRepositoryPort repository;

    @Override
    public boolean soporta(String seccionCodigo) {
        return "TRAER_ACTIVIDADES_CRONOGRAMA".equalsIgnoreCase(seccionCodigo);
    }

    @Override
    public Response procesarReglasNegocio(Entregable entregable) {
        Map<String, Object> datos = entregable.getDatosDinamicosJson();

        // 1. Extraer fechas convirtiendo textos "null" o vacíos a null real
        String fechaInicio = obtenerCadenaLimpia(datos, "startDate");
        String fechaFin = obtenerCadenaLimpia(datos, "endDate");

        List<EntregableConUsuario> actividades = repository.obtenerActividadesCronograma(
                entregable.getTenantId(),
                fechaInicio,
                fechaFin,
                entregable.getFormularioId()
        );

        return Response.builder()
                .body(convertirActividadesARespuesta(actividades))
                .exito(true)
                .mensaje("Actividades obtenidas correctamente")
                .build();
    }

    private List<Map<String, Object>> convertirActividadesARespuesta(List<EntregableConUsuario> actividades) {
        if (actividades == null) return List.of();
        return actividades.stream().map(EntregableConUsuario::mapToJson).toList();
    }
}
