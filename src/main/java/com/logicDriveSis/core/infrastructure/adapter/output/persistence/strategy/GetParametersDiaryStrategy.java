package com.logicDriveSis.core.infrastructure.adapter.output.persistence.strategy;

import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.Responsable;
import com.logicDriveSis.core.domain.model.Response;
import com.logicDriveSis.core.domain.ports.output.UsuariosRepositoryPort;
import com.logicDriveSis.core.domain.strategy.IFormularioStrategy;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@Service
public class GetParametersDiaryStrategy implements IFormularioStrategy {
    private final UsuariosRepositoryPort repository;
    @Override
    public boolean soporta(String seccionCodigo) {
        return "PARAMETROS_DIARIOS".equals(seccionCodigo);
    }

    @Override
    public Response procesarReglasNegocio(Entregable entregable) {


        Map<String, Object> datos = entregable.getDatosDinamicosJson();
        if (datos != null && datos.containsKey("fecha")) {
            String fecha = datos.get("fecha").toString();
            List<Map<String,Object>> responsables = repository.encontrarResponsablesActivos(fecha).stream().map(Responsable::toMap).toList();

            Map<String, Object> responseBody = Map.of(
                    "responsables", responsables
            );


            return Response.builder()
                    .exito(true)
                    .mensaje("Responsables encontrados")
                    .body(List.of(responseBody))
                    .build();
        }

        return null;
    }

}
