package com.logicDriveSis.core.domain.helpers;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;

public class HelperNomalizarFecha {
    public static String obtenerHoraInicioNormalizada(Map<String, Object> datos) {
        Object hora = datos.get("hora_inicio");
        if (hora != null && !hora.toString().isBlank() && !"null".equalsIgnoreCase(hora.toString())) {
            return hora.toString();
        }
        String jornada = String.valueOf(datos.getOrDefault("jornada", "")).toUpperCase();
        return switch (jornada) {
            case "TARDE" -> "13:00:00";
            case "NOCHE" -> "19:00:00";
            default -> "07:00:00"; // MAÑANA / COMPLETA
        };
    }

    public static String obtenerHoraFinNormalizada(Map<String, Object> datos) {
        Object hora = datos.get("hora_fin");
        if (hora != null && !hora.toString().isBlank() && !"null".equalsIgnoreCase(hora.toString())) {
            return hora.toString();
        }
        String jornada = String.valueOf(datos.getOrDefault("jornada", "")).toUpperCase();
        return switch (jornada) {
            case "MAÑANA" -> "12:00:00";
            case "TARDE" -> "18:00:00";
            default -> "17:00:00"; // COMPLETA / NOCHE
        };
    }

    public static List<Integer> convertTimeToList(String date) {

        LocalDateTime dateTime = LocalDateTime.parse(date);
        ZonedDateTime zdt = dateTime.atZone(ZoneId.of("America/Bogota"));
        LocalDateTime ldt = zdt.toLocalDateTime();

        return List.of(ldt.getYear(), ldt.getMonthValue(), ldt.getDayOfMonth(), ldt.getHour(), ldt.getMinute());
    }

    /**
     * Método auxiliar para evitar textos "null" o cadenas vacías producidas por String.valueOf()
     */
    public static String obtenerCadenaLimpia(Map<String, Object> map, String key) {
        if (map == null || !map.containsKey(key) || map.get(key) == null) {
            return null;
        }
        String valor = String.valueOf(map.get(key)).trim();
        return (valor.isEmpty() || "null".equalsIgnoreCase(valor)) ? null : valor;
    }
}
