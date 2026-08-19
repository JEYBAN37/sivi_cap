package com.logicDriveSis.core.domain.ports.output;

import com.logicDriveSis.core.domain.model.Responsable;
import com.logicDriveSis.core.domain.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuariosRepositoryPort {
    void guardarTodos(List<Usuario> usuarios);
    List<Usuario> encontrarTodasPorCedula(List<String> cedula);
    List<Responsable> encontrarResponsablesActivos( String fecha);
}
