package com.logicDriveSis.core.infrastructure.adapter.output.persistence.strategy;


import com.logicDriveSis.core.domain.exception.BusinessException;
import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.Response;
import com.logicDriveSis.core.domain.ports.output.EntregableRepositoryPort;
import com.logicDriveSis.core.domain.strategy.IFormularioStrategy;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static com.logicDriveSis.core.domain.helpers.HelperNomalizarFecha.obtenerHoraFinNormalizada;
import static com.logicDriveSis.core.domain.helpers.HelperNomalizarFecha.obtenerHoraInicioNormalizada;
import static com.logicDriveSis.core.domain.helpers.HelperTaducirJson.toObjects;

@AllArgsConstructor
@Service
public class SyncTurnosCoordinacionStrategy implements IFormularioStrategy {
    private final EntregableRepositoryPort repository;

    @Override
    public boolean soporta(String seccionCodigo) {
        return "CRONOGRAMA_TURNOS".equalsIgnoreCase(seccionCodigo);

    }

    @Override
    public Response procesarReglasNegocio(Entregable entregable) {
        Map<String, Object> datos = entregable.getDatosDinamicosJson();
        List<Map<String, Object>> eventos = toObjects(datos,"eventos");

        eventos.forEach(evento -> {

                    String accion = String.valueOf(evento.getOrDefault("accion", "CREAR")).toUpperCase(); //
                    String cedula = String.valueOf(evento.get("cedula")); //
                    String fecha = String.valueOf(evento.get("fecha")); //
                    String tenantId = entregable.getTenantId(); //

                    String horaInicio = obtenerHoraInicioNormalizada(evento); //
                    String horaFin = obtenerHoraFinNormalizada(evento); //

                    evento.put("hora_inicio", horaInicio); //
                    evento.put("hora_fin", horaFin); //

                    switch (accion) {
                        case "CANCELAR":
                        case "ELIMINAR":

                            String allJurney = horaInicio.equalsIgnoreCase("07:00:00") ? null : horaInicio;
                            repository.eliminarPorClaveUnica(tenantId, cedula, fecha, allJurney);

                            break;


                        case "CREAR":
                            Optional<Entregable> actividadSolapadaCrear = repository.buscarActividadSolapada(
                                    tenantId, cedula, fecha, horaInicio, horaFin);

                            if (actividadSolapadaCrear.isPresent()) {
                                throw BusinessException.Type.CONFLICTO_HORARIO.build(
                                        "Ya existe una actividad solapada para el usuario " + cedula + " en la fecha " + fecha);
                            }

                            repository.guardar(Entregable.builder()
                                    .tenantId(entregable.getTenantId())
                                    .seccionCodigo(entregable.getSeccionCodigo())
                                    .formularioId(entregable.getFormularioId())
                                    .latSubmission(entregable.getLatSubmission())
                                    .lonSubmission(entregable.getLonSubmission())
                                    .statusFluxo(entregable.getStatusFluxo())
                                    .fechaCreacion(entregable.getFechaCreacion())
                                    .datosDinamicosJson(evento)
                                    .build());
                            break;

                        case "MODIFICAR":
                        case "ACTUALIZAR":
                            // 1. Intentamos obtener el ID del entregable que viene en la petición,
                            // o si viene nulo, buscamos la entidad existente en la BD.
                            Long idExistente = evento.get("id") != null ? Long.valueOf(evento.get("id").toString()) : null;

                            if (idExistente == null) {
                                idExistente = repository.buscarActividadSolapada(tenantId, cedula, fecha, horaInicio, horaFin)
                                        .map(Entregable::getId)
                                        .orElseThrow(() -> BusinessException.Type.ERROR_BASE.build(
                                                "No se encontró la actividad para actualizar."));
                            }

                            // 2. Construimos el objeto asignando explícitamente el ID recuperado
                            Entregable sendEntregable = Entregable.builder()
                                    .id(idExistente) // <--- AL PASAR EL ID, JPA EJECUTARÁ UN 'UPDATE'
                                    .tenantId(entregable.getTenantId())
                                    .seccionCodigo(entregable.getSeccionCodigo())
                                    .formularioId(entregable.getFormularioId())
                                    .latSubmission(entregable.getLatSubmission())
                                    .lonSubmission(entregable.getLonSubmission())
                                    .statusFluxo(entregable.getStatusFluxo())
                                    .fechaCreacion(entregable.getFechaCreacion())
                                    .datosDinamicosJson(evento)
                                    .build();

                            repository.guardar(sendEntregable);
                            break;

                        default:
                            throw BusinessException.Type.ERROR_BASE.build("Acción no soportada: " + accion);
                    }
                }
        );

        return Response.builder()
                .exito(true)
                .mensaje("Procesamiento de turnos completado exitosamente.")
                .build();
    }


}
