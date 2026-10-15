package com.logicDriveSis.core.infrastructure.adapter.output.persistence;

import com.logicDriveSis.core.domain.model.Archivo;
import com.logicDriveSis.core.domain.ports.output.FileRepositoryPort;
import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.EntregableEntity;
import com.logicDriveSis.core.infrastructure.adapter.output.persistence.entity.FileEntity;
import com.logicDriveSis.core.infrastructure.repository.FileSpringRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PresignedPutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class FilePersistenceAdapter implements FileRepositoryPort {

    private final S3Presigner s3Presigner;
    private final FileSpringRepository repository;

    @Value("${spring.app.aws.s3.bucket-name}")
    private String bucketName;

    @Override
    public List<Map<String, Object>> generarUrl(List<Archivo> filePaths) {

        return filePaths.stream()
                .map(archivo -> {
                    var extension = archivo.getExtension();
                    var contentType = archivo.getContentType();
                    String fileKey = "evidencias/" + UUID.randomUUID() + "." + extension;

                    PutObjectRequest objectRequest = PutObjectRequest.builder()
                            .bucket(bucketName)
                            .key(fileKey)
                            .contentType(contentType)
                            .build();

                    // La URL firmada para subir vence en 10 minutos
                    PutObjectPresignRequest presignRequest = PutObjectPresignRequest.builder()
                            .signatureDuration(Duration.ofMinutes(10))
                            .putObjectRequest(objectRequest)
                            .build();

                    PresignedPutObjectRequest presignedRequest = s3Presigner.presignPutObject(presignRequest);
                    Map<String, Object> respuesta = new HashMap<>();
                    respuesta.put("uploadUrl", presignedRequest.url().toString());
                    respuesta.put("publicUrl", "https://" + bucketName + ".s3.amazonaws.com/" + fileKey);

                    return respuesta;
                })
                .toList();
    }

    @Override
    @Transactional
    public void guardarArchivos(List<Archivo> archivo, String entregableId) {
        EntregableEntity entregableEntity = EntregableEntity.builder().id(Long.parseLong(entregableId)).build();
        repository.saveAll(archivo.stream().map(a -> FileEntity.fromDomain(a,entregableEntity)).toList());
    }
}
