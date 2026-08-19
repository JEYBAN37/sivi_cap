package com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity;

import com.logicDriveSis.core.domain.model.Usuario;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "password", nullable = false)
    private String password;
    @Column(name = "contrato", length = 50)
    private String contrato;
    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;
    @Column(name = "cedula", nullable = false, length = 20, unique = true)
    private String cedula;
    @Column(name = "telefono", length = 20)
    private String telefono;
    @Column(name = "correo", length = 100)
    private String correo;
    @Column(name = "perfil", length = 50)
    private String perfil;
    @Column(name = "red", length = 50)
    private String red;
    @Column(name = "ebs", length = 100)
    private String ebs;
    @Column(name = "fecha_ultima_sincronizacion")
    private LocalDateTime fechaUltimaSincronizacion;
    @Column(name = "cuenta_bloqueada")
    private boolean cuentaBloqueada;

    public static UsuarioEntity fromDomain(Usuario usuario) {
        return UsuarioEntity.builder()
                .id(usuario.getId())
                .password("")
                .contrato(usuario.getContrato())
                .nombre(usuario.getNombre().toUpperCase())
                .cedula(usuario.getCedula())
                .telefono(usuario.getTelefono())
                .correo(usuario.getCorreo())
                .perfil(usuario.getPerfil().toUpperCase())
                .red(usuario.getRed().toUpperCase())
                .ebs(usuario.getEbs().toUpperCase())
                .fechaUltimaSincronizacion(usuario.getFechaUltimaSincronizacion())
                .cuentaBloqueada(usuario.isCuentaBloqueada())
                .build();
    }

    public Usuario toDomain() {
        return Usuario.builder()
                .id(this.id)
                .contrato(this.contrato)
                .nombre(this.nombre)
                .cedula(this.cedula)
                .telefono(this.telefono)
                .correo(this.correo)
                .perfil(this.perfil)
                .red(this.red)
                .ebs(this.ebs)
                .fechaUltimaSincronizacion(this.fechaUltimaSincronizacion)
                .cuentaBloqueada(this.cuentaBloqueada)
                .build();
    }
}