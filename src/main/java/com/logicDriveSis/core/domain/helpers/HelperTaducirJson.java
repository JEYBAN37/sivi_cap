package com.logicDriveSis.core.domain.helpers;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

public class HelperTaducirJson {
    public static List<Map<String, Object>> toObjects (Map<String, Object> datos, String toTranslate){
        ObjectMapper mapper = new ObjectMapper();
        return mapper.convertValue(
                datos.get(toTranslate),
                new TypeReference<>() {}
        );
    }

    public static String obtenerTexto(Object obj) {
        return (obj != null) ? obj.toString().trim() : null;
    }



}
