package com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity;

import com.logicDriveSis.core.domain.model.Archivo;
import com.logicDriveSis.core.domain.model.Entregable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Entity
@Table(name = "archivos")
public class FileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "url", nullable = false)
    private String url;
    private String tipo;
    private String coordenadas;
    private String extension;
    private String contentType;
    private OffsetDateTime fechaCreacion;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy, HH:mm:ss");

    @ManyToOne
    @JoinColumn(name = "entregable_id" ,referencedColumnName = "id")
    private EntregableEntity entregable;

    public static FileEntity fromDomain(Archivo archivo , EntregableEntity entregableEntity) {
        OffsetDateTime fechaFinal = OffsetDateTime.now(); // Valor por defecto si viene nulo

        if (archivo.getFechaCaptura() != null && !archivo.getFechaCaptura().isBlank()) {
            try {
                // 1. Parseamos el String con el formato de tu frontend a LocalDateTime
                LocalDateTime localDateTime = LocalDateTime.parse(archivo.getFechaCaptura(), FORMATTER);

                // 2. Lo convertimos a OffsetDateTime usando la zona horaria del servidor (o puedes usar ZoneOffset.UTC)
                fechaFinal = localDateTime.atZone(ZoneId.systemDefault()).toOffsetDateTime();
            } catch (Exception e) {
                // Si llega a fallar por algún formato inesperado, usa la fecha actual como respaldo
                fechaFinal = OffsetDateTime.now();
            }
        }
        return FileEntity.builder()
                .url(archivo.getUrl())
                .tipo(archivo.getContentType())
                .coordenadas(archivo.getCoordenadas() != null ? archivo.getCoordenadas() : null)
                .extension(archivo.getExtension() != null ? archivo.getExtension() : null)
                .contentType(archivo.getContentType())
                .fechaCreacion(fechaFinal)
                .entregable(entregableEntity)
                .build();
    }
}
