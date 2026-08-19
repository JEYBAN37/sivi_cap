package com.logicDriveSis.core.domain.ports.output;

import com.logicDriveSis.core.domain.model.Tenant;

import java.util.Optional;

public interface TenantRepositoryPort {
    Optional<Tenant> findById(String tenantId);
}
