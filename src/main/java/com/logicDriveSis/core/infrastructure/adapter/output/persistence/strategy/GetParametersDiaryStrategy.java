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
                    "responsables", responsables,
                    "equipos", new String[]{"56", "72", "41","51",
                            "69","52","70","54","64","61","59","50","65","53","60","63","55","13","24","57"},
                    "territorios", new String[]{"56", "72", "41","51",
                            "69","52","70","54","64","61","59","50","65","53","60","63","55","13","24","57"},
                    "actividades", new String[]{
                            "Acercamiento con la comunidad",
                            "Cartografía",
                            "Reunión con lideres",
                            "Atención intramural por medico",
                            "Atención intramural por enfermería",
                            "Atención intramural por psicología",
                            "Atención Domiciliaria",
                            "Concertación de planes de cuidado",
                            "Jornada de Salud",
                            "Sesión educativa e informativas",
                            "Jornada administrativa",
                            "Demanda inducida",
                            "Seguimiento a pacientes crónicos",
                            "Caracterizaciones",
                            "Seguimiento Plan de Cuidado",
                            "Inducciones y Reinducción",
                            "Otra"
                    },
                    "lugares", new String[]{"Lugar 1", "Lugar 2", "Lugar 3"}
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
