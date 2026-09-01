package com.logicDriveSis.core.infrastructure.adapter.output.persistence.strategy;

import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.EntregableConUsuario;
import com.logicDriveSis.core.domain.model.EntregableXEventos;
import com.logicDriveSis.core.domain.model.Response;
import com.logicDriveSis.core.domain.ports.output.EntregableRepositoryPort;
import com.logicDriveSis.core.domain.strategy.IFormularioStrategy;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

import static com.logicDriveSis.core.domain.helpers.HelperNomalizarFecha.obtenerCadenaLimpia;

@Service
@AllArgsConstructor
public class GetActividadByResponsable implements IFormularioStrategy {
    private final EntregableRepositoryPort repository;

    @Override
    public boolean soporta(String seccionCodigo) {
        return "ACTIVIDADES_BY_RESPONSABLE".equalsIgnoreCase(seccionCodigo);
    }

    @Override
    public Response procesarReglasNegocio(Entregable entregable) {
        Map<String, Object> datos = entregable.getDatosDinamicosJson();
        if (datos != null && datos.containsKey("startDate") && datos.containsKey("responsableId")) {

            String fechaInicio = obtenerCadenaLimpia(datos, "startDate");
            String fechaFin = obtenerCadenaLimpia(datos, "endDate");
            String responsableId = datos.get("responsableId").toString();

            List<EntregableXEventos> actividades = repository.obtenerActividadesXresponsable(entregable.getTenantId(), fechaInicio, fechaFin, responsableId);

            return Response.builder()
                    .body(convertirActividadesARespuesta(actividades))
                    .exito(true)
                    .mensaje("Actividades obtenidas correctamente")
                    .build();
        }
        return Response.builder()
                .exito(false)
                .mensaje("Faltan parámetros requeridos: fecha y responsableId")
                .build();
    }

    private List<Map<String, Object>> convertirActividadesARespuesta(List<EntregableXEventos> actividades) {
        if (actividades == null) return List.of();
        return actividades.stream().map(EntregableXEventos::mapToJson).toList();
    }

}
