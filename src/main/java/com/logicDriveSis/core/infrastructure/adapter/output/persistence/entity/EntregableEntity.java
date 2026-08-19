package com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity;

import com.logicDriveSis.core.domain.model.Entregable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;

@Entity
@Table(name = "entregables")
@Builder
@AllArgsConstructor
@NoArgsConstructor  // <--- ¡ESTA TE FALTA!
public class EntregableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tenantId;
    private String formularioId;
    private String latSubmission;
    private String lonSubmission;
    private String seccionCodigo;


    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private Map<String, Object> datosDinamicosJson;

    private String statusFluxo;
    private LocalDateTime fechaCreacion;


    public static EntregableEntity fromDomain(Entregable entregable) {
        return EntregableEntity.builder()
                .id(entregable.getId())
                .tenantId(entregable.getTenantId())
                .formularioId(entregable.getFormularioId())
                .latSubmission(entregable.getLatSubmission())
                .lonSubmission(entregable.getLonSubmission())
                .seccionCodigo(entregable.getSeccionCodigo())
                .datosDinamicosJson(entregable.getDatosDinamicosJson())
                .statusFluxo(entregable.getStatusFluxo())
                .fechaCreacion(entregable.getFechaCreacion())
                .build();
    }

    public Entregable toDomain() {
        return Entregable.builder()
                .id(this.id)
                .tenantId(this.tenantId)
                .formularioId(this.formularioId)
                .latSubmission(this.latSubmission)
                .lonSubmission(this.lonSubmission)
                .seccionCodigo(this.seccionCodigo)
                .datosDinamicosJson(this.datosDinamicosJson)
                .statusFluxo(this.statusFluxo)
                .fechaCreacion(this.fechaCreacion)
                .build();
    }
}

