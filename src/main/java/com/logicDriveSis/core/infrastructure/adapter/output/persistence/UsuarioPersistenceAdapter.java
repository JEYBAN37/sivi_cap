package com.logicDriveSis.core.infrastructure.adapter.output.persistence;

import com.logicDriveSis.core.domain.model.Responsable;
import com.logicDriveSis.core.domain.model.Usuario;
import com.logicDriveSis.core.domain.ports.output.UsuariosRepositoryPort;
import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.ResponsableEntity;
import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.UsuarioEntity;
import com.logicDriveSis.core.infrastructure.repository.UsuarioSpringRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class UsuarioPersistenceAdapter implements UsuariosRepositoryPort {
    private final UsuarioSpringRepository repository;

    @Override
    @Transactional
    public void guardarTodos(List<Usuario> usuarios) {
        repository.saveAll(usuarios.stream().map(UsuarioEntity::fromDomain).toList());
    }

    @Override
    public List<Usuario> encontrarTodasPorCedula(List<String> cedulas) {
        return repository.findAllByCedulaIn(cedulas).stream().map(UsuarioEntity::toDomain).toList();
    }

    @Override
    public List<Responsable> encontrarResponsablesActivos(String fecha) {
        return repository.findWithActiviesInDate(fecha).stream().map(ResponsableEntity::toDomain).toList();
    }


}
