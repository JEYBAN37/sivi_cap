package com.logicDriveSis.core.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static com.logicDriveSis.core.domain.helpers.HelperNomalizarFecha.convertTimeToList;
import static com.logicDriveSis.core.domain.helpers.HelperNomalizarFecha.obtenerCadenaLimpia;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class EntregableConUsuario {
    private Long id;
    private Map<String, Object> datosDinamicosJson;
    private String nombrePersona;
    private String perfil;
    private String celular;
    private String cedula;
    private String red;
    private Long userId;
    private String ebs;
    private String status;
    private List<Archivo> archivos;

    public static Map<String,Object>  mapToJson (EntregableConUsuario actividad){
        Map<String, Object> json = Optional.ofNullable(actividad.getDatosDinamicosJson()).orElseGet(Map::of);

        String fecha = obtenerCadenaLimpia(json, "fecha");
        String horaInicio = Optional.ofNullable(obtenerCadenaLimpia(json, "hora_inicio")).orElse("00:00:00");
        String horaFin = Optional.ofNullable(obtenerCadenaLimpia(json, "hora_fin")).orElse("00:00:00");

        Map<String, Object> mapa = new HashMap<>();
        putNullable(mapa, "id", actividad.getId());
        putNullable(mapa, "title", json.get("titulo").toString().toUpperCase());

        // Solo convertir horas si existe una fecha válida
        if (fecha != null) {
            putNullable(mapa, "start", convertTimeToList(fecha + "T" + horaInicio));
            putNullable(mapa, "end", convertTimeToList(fecha + "T" + horaFin));
        } else {
            putNullable(mapa, "start", null);
            putNullable(mapa, "end", null);
        }

        putNullable(mapa, "novedad", json.get("observacion"));
        putNullable(mapa, "descripcion", json.get("descripcion"));
        putNullable(mapa, "ubicacion", json.get("ubicacion"));
        putNullable(mapa, "celular", actividad.getCelular());
        putNullable(mapa, "territorio", actividad.getEbs());

        // Construcción segura del submapa del responsable
        Map<String, Object> responsable = new HashMap<>();
        responsable.put("nombre", Optional.ofNullable(actividad.getNombrePersona()).orElse(""));
        responsable.put("id", actividad.userId);
        putNullable(mapa, "responsable", responsable);

        putNullable(mapa, "perfiles", actividad.getPerfil());
        putNullable(mapa, "equipo", actividad.getEbs());
        putNullable(mapa, "db", actividad.getRed());
        putNullable(mapa, "estado", actividad.getStatus());
        List<Map<String,Object>> archivoList = new java.util.ArrayList<>(List.of());
        if (actividad.getArchivos() != null) {
            for (Archivo archivo : actividad.getArchivos()) {
                archivoList.add(
                        Map.of(
                                "url", archivo.getUrl(),
                                "timeSregistered", archivo.getFechaCaptura(),
                                "location", archivo.getCoordenadas()
                        )
                );
            }
        }
        putNullable(mapa, "anexos", archivoList);

        return mapa;
    }


    private static void putNullable(Map<String, Object> map, String key, Object value) {
        map.put(key, value); // HashMap tolera llaves y valores nulos sin condiciones
    }
}
