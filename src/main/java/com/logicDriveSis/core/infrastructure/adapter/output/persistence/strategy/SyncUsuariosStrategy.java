package com.logicDriveSis.core.infrastructure.adapter.output.persistence.strategy;

import com.logicDriveSis.core.domain.model.Entregable;
import com.logicDriveSis.core.domain.model.Response;
import com.logicDriveSis.core.domain.model.Usuario;
import com.logicDriveSis.core.domain.ports.output.UsuariosRepositoryPort;
import com.logicDriveSis.core.domain.strategy.IFormularioStrategy;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import static com.logicDriveSis.core.domain.helpers.HelperTaducirJson.obtenerTexto;
import static com.logicDriveSis.core.domain.helpers.HelperTaducirJson.toObjects;

@Service
@AllArgsConstructor
public class SyncUsuariosStrategy implements IFormularioStrategy {
    private final UsuariosRepositoryPort repository;

    @Override
    public boolean soporta(String seccionCodigo) {
        return "SINCRONIZACION_USUARIOS".equalsIgnoreCase(seccionCodigo);
    }

    @Override
    public Response procesarReglasNegocio(Entregable entregable) {
        Map<String, Object> datos = entregable.getDatosDinamicosJson(); //
        List<Map<String, Object>> usuarios = toObjects(datos,"usuarios");

        List<String> cedulasEntrantes = usuarios.stream()
                .map(u -> obtenerTexto(u.get("cedula")))
                .filter(Objects::nonNull)
                .toList();


        Map<String, Usuario> mapaExistentes = repository.encontrarTodasPorCedula(cedulasEntrantes)
                .stream()
                .collect(Collectors.toMap(Usuario::getCedula, u -> u));


        List<Usuario> usuariosAProcesar = usuarios.stream().map(usr -> {
            String cedula = obtenerTexto(usr.get("cedula"));

            Usuario usuario = mapaExistentes.getOrDefault(cedula, new Usuario());


            if (usuario.getCedula() == null) {
                usuario.setCedula(cedula);
            }


            usuario.setCorreo(obtenerTexto(usr.get("correo")));
            usuario.setContrato(obtenerTexto(usr.get("contrato")));
            usuario.setNombre(obtenerTexto(usr.get("nombre")));
            usuario.setTelefono(obtenerTexto(usr.get("telefono")));
            usuario.setPerfil(obtenerTexto(usr.get("perfil")));
            usuario.setRed(obtenerTexto(usr.get("red")));
            usuario.setEbs(obtenerTexto(usr.get("ebs")));
            usuario.setFechaUltimaSincronizacion(entregable.getFechaCreacion());

            return usuario;
        }).toList();


        repository.guardarTodos(usuariosAProcesar);

        return Response.builder()
                .exito(true)
                .mensaje("Usuarios sincronizados correctamente")
                .build();
    }



}
