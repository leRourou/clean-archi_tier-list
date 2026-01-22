package fr.rourou.tierlistcleanarchi.infrastructure.persistence.minio;

import io.minio.MinioClient;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.MinIOContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
class MinioPDFStorageAdapterIntegrationTest {

    private static final String BUCKET_NAME = "tierlist";

    @Container
    static MinIOContainer minio = new MinIOContainer("minio/minio:latest");

    static MinioPDFStorageAdapter adapter;

    @BeforeAll
    static void setUp() {
        MinioClient minioClient = MinioClient.builder()
                .endpoint(minio.getS3URL())
                .credentials(minio.getUserName(), minio.getPassword())
                .build();

        MinioProperties props = new MinioProperties();
        props.setEndpoint(minio.getS3URL());
        props.setAccessKey(minio.getUserName());
        props.setSecretKey(minio.getPassword());
        props.setBucket(BUCKET_NAME);

        adapter = new MinioPDFStorageAdapter(minioClient, props);
    }

    @Test
    void shouldStoreAndRetrievePdfUrl() {
        UUID tierListId = UUID.randomUUID();
        byte[] pdfContent = "Fake PDF content for testing".getBytes();

        adapter.store(tierListId, pdfContent);

        String url = adapter.getPdfUrl(tierListId);

        assertThat(url).isNotNull();
        assertThat(url).contains(tierListId.toString());
    }
}
