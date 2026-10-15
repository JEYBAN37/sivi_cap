package com.logicDriveSis.core.domain.ports.output;

import com.logicDriveSis.core.domain.model.Archivo;

import java.util.List;
import java.util.Map;

public interface FileRepositoryPort {
    List<Map<String, Object>> generarUrl(List<Archivo> filePaths);
    void guardarArchivos(List<Archivo> archivo, String id);
}
