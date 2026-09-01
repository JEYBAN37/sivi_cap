package com.logicDriveSis.core.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.*;
import java.util.stream.Collectors;

import static com.logicDriveSis.core.domain.helpers.HelperNomalizarFecha.convertTimeToList;
import static com.logicDriveSis.core.domain.helpers.HelperNomalizarFecha.obtenerCadenaLimpia;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class EntregableXEventos {
    private String userId;
    private String nombre;
    private String perfil;
    private String telefono;
    private String cedula;
    private String red;
    private String ebs;
    private List<Map<String,Object>> eventos;


    public static Map<String, Object> mapToJson(EntregableXEventos actividad) {
        Map<String, Object> mapaRespuesta = new HashMap<>();

        if (actividad == null) {
            return mapaRespuesta;
        }

        // 1. Datos principales del Usuario
        mapaRespuesta.put("userId", actividad.getUserId());
        mapaRespuesta.put("nombre", actividad.getNombre());
        mapaRespuesta.put("perfil", actividad.getPerfil());
        mapaRespuesta.put("telefono", actividad.getTelefono());
        mapaRespuesta.put("cedula", actividad.getCedula());
        mapaRespuesta.put("red", actividad.getRed());
        mapaRespuesta.put("ebs", actividad.getEbs());

        // 2. Mapeo y transformación de la lista de eventos
        List<Map<String, Object>> eventosRaw = Optional.ofNullable(actividad.getEventos()).orElseGet(Collections::emptyList);

        List<Map<String, Object>> eventosTransformados = eventosRaw.stream().map(evento -> {
            Map<String, Object> eventoMapa = new HashMap<>();

            // Obtener datosDinamicosJson asegurando que sea un Map
            Object datosDinamicosObj = evento.get("datosDinamicosJson");
            Map<String, Object> json = (datosDinamicosObj instanceof Map)
                    ? (Map<String, Object>) datosDinamicosObj
                    : Collections.emptyMap();

            String fecha = obtenerCadenaLimpia(json, "fecha");
            String horaInicio = Optional.ofNullable(obtenerCadenaLimpia(json, "hora_inicio")).orElse("00:00:00");
            String horaFin = Optional.ofNullable(obtenerCadenaLimpia(json, "hora_fin")).orElse("00:00:00");
            String descripcion = Optional.ofNullable(obtenerCadenaLimpia(json, "descripcion")).orElse("");

            putNullable(eventoMapa, "id", evento.get("id"));

            // Título seguro contra NullPointerException
            Object tituloObj = json.get("titulo");
            putNullable(eventoMapa, "title", tituloObj != null ? tituloObj.toString().toUpperCase() : "");

            if (fecha != null) {
                putNullable(eventoMapa, "start", convertTimeToList(fecha + "T" + horaInicio));
                putNullable(eventoMapa, "end", convertTimeToList(fecha + "T" + horaFin));
            } else {
                putNullable(eventoMapa, "start", null);
                putNullable(eventoMapa, "end", null);
            }

            putNullable(eventoMapa, "novedad", json.get("observacion"));
            putNullable(eventoMapa, "ubicacion", json.get("ubicacion"));
            putNullable(eventoMapa, "celular", actividad.getTelefono());
            putNullable(eventoMapa, "territorio", actividad.getEbs().toUpperCase());
            putNullable(eventoMapa, "descripcion", descripcion);

            Map<String, Object> responsable = new HashMap<>();
            responsable.put("nombre", Optional.ofNullable(actividad.getNombre()).orElse(""));
            responsable.put("cedula", actividad.getCedula());
            responsable.put("perfil", actividad.getPerfil());
            responsable.put("id", actividad.getUserId());
            putNullable(eventoMapa, "responsable", responsable);

            putNullable(eventoMapa, "perfiles", actividad.getPerfil());
            putNullable(eventoMapa, "equipo", json.get("ebs").toString().toUpperCase());
            putNullable(eventoMapa, "db", actividad.getRed());
            putNullable(eventoMapa, "estado", evento.get("statusFluxo"));


            return eventoMapa;
        }).collect(Collectors.toList());

        // 3. Asignar la lista mapeada al mapa de respuesta
        mapaRespuesta.put("eventos", eventosTransformados);

        return mapaRespuesta;
    }

    private static void putNullable(Map<String, Object> map, String key, Object value) {
        map.put(key, value); // HashMap tolera llaves y valores nulos sin condiciones
    }

}
