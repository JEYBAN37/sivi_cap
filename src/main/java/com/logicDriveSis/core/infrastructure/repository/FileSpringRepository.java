package com.logicDriveSis.core.infrastructure.repository;

import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.FileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FileSpringRepository extends JpaRepository<FileEntity, Long> {
}
