package com.logicDriveSis.core.domain.model;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class Usuario {
    private  Long id; // UUID o identificador global
    private  String contrato;  // Columna C: Numero contrato
    private  String nombre;  // Columna D: Nombre
    private  String cedula;  // Columna E: Cedula
    private  String telefono;// Columna F: Telefono
    private  String correo;  // Columna G: Correo
    private  String perfil;  // Columna H: Pefil
    private  String red;     // Columna H: Red
    private  String ebs;     // Columna C: EBS / Sede
    private LocalDateTime fechaUltimaSincronizacion;
    private boolean cuentaBloqueada;

    public void bloquear() {
        this.cuentaBloqueada = true;
    }
}
