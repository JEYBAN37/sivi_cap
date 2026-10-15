package com.logicDriveSis.core.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Archivo {
    private String contentType; // Corregido de conentType a contentType
    private String extension;
    private String url;          // Opcional, por si necesitas leer la url pública despues
    private String fechaCaptura; // Opcional, por si lo mandas desde el frontend
    private String coordenadas; // Opcional, por si lo mandas desde el frontend
    private Long idEntregable; // Opcional, por si lo mandas desde el frontend

    @SuppressWarnings("unchecked")
    public static List<Archivo> fromList(Object archivoData) {
        if (archivoData == null) {
            return List.of();
        }

        // Si el JSON llega como una Lista directa (como lo envías desde el frontend)
        if (archivoData instanceof List<?>) {
            return ((List<?>) archivoData).stream()
                    .filter(item -> item instanceof Map)
                    .map(item -> {
                        Map<String, Object> archivoMap = (Map<String, Object>) item;
                        return Archivo.builder()
                                .contentType((String) archivoMap.get("contentType"))
                                .extension((String) archivoMap.get("extension"))
                                .url((String) archivoMap.get("url"))
                                .fechaCaptura((String) archivoMap.get("fechaCaptura"))
                                .build();
                    })
                    .collect(Collectors.toList());
        }
        return List.of();
    }
}
