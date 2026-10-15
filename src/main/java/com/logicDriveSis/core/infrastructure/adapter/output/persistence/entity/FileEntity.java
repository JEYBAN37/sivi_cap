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

    @ManyToOne
    @JoinColumn(name = "entregable_id" ,referencedColumnName = "id")
    private EntregableEntity entregable;

    public static FileEntity fromDomain(Archivo archivo , EntregableEntity entregableEntity) {

        return FileEntity.builder()
                .url(archivo.getUrl())
                .tipo(archivo.getContentType())
                .coordenadas(archivo.getCoordenadas() != null ? archivo.getCoordenadas() : null)
                .extension(archivo.getExtension() != null ? archivo.getExtension() : null)
                .contentType(archivo.getContentType())
                .fechaCreacion(archivo.getFechaCaptura() != null ? OffsetDateTime.parse(archivo.getFechaCaptura()) : OffsetDateTime.now())
                .entregable(entregableEntity)
                .build();
    }
}
