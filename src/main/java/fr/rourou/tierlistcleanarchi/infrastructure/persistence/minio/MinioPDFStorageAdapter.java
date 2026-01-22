package fr.rourou.tierlistcleanarchi.infrastructure.persistence.minio;

import fr.rourou.tierlistcleanarchi.domain.tierlist.port.spi.PdfStorage;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.http.Method;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class MinioPDFStorageAdapter implements PdfStorage {

    private final MinioClient minioClient;
    private final MinioProperties minioProperties;

    @Override
    public void store(UUID tierListId, byte[] pdfBytes) {
        try {
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(minioProperties.getBucket())
                            .object(getObjectName(tierListId))
                            .stream(new ByteArrayInputStream(pdfBytes), pdfBytes.length, -1)
                            .contentType("application/pdf")
                            .build()
            );
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'upload vers MinIO", e);
        }
    }

    @Override
    public String getPdfUrl(UUID tierListId) {
        try {
            return minioClient.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .method(Method.GET)
                            .bucket(minioProperties.getBucket())
                            .object(getObjectName(tierListId))
                            .expiry(7, TimeUnit.DAYS)
                            .build()
            );
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors du download depuis MinIO", e);
        }
    }

    private String getObjectName(UUID tierListId) {
        return "tierlists/" + tierListId + ".pdf";
    }
}
