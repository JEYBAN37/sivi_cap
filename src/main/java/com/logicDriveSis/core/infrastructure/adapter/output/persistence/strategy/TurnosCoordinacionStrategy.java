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
public class TurnosCoordinacionStrategy implements IFormularioStrategy {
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
                        case "MODIFICAR":
                        case "ACTUALIZAR":

                            Optional<Entregable> actividadExistente = repository.buscarActividadSolapada(
                                    tenantId, cedula, fecha, horaInicio, horaFin);

                            if (actividadExistente.isPresent()) {
                                Entregable conflicto = actividadExistente.get();
                                Map<String, Object> datosConflicto = conflicto.getDatosDinamicosJson();

                                throw BusinessException.Type.CONFLICTO_HORARIO.build(
                                        String.format(
                                                "Conflicto de horario: La persona con cédula %s ya tiene asignada la actividad '%s' de %s a %s en la fecha %s.",
                                                cedula,
                                                datosConflicto.getOrDefault("titulo", "Turno previo"),
                                                datosConflicto.get("hora_inicio"),
                                                datosConflicto.get("hora_fin"),
                                                fecha
                                        )
                                );
                            }

                            repository.guardar(Entregable.builder().
                                    tenantId(entregable.getTenantId())
                                    .seccionCodigo(entregable.getSeccionCodigo())
                                    .formularioId(entregable.getFormularioId())
                                    .latSubmission(entregable.getLatSubmission())
                                    .lonSubmission(entregable.getLonSubmission())
                                    .statusFluxo(entregable.getStatusFluxo())
                                    .fechaCreacion(entregable.getFechaCreacion())
                                    .datosDinamicosJson(evento)
                                    .build()
                            );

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
