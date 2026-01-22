package fr.rourou.tierlistcleanarchi.domain.tierlist.port.spi;

import java.util.UUID;

public interface PdfStorage {
    void store(UUID tierListId, byte[] file);
    String getPdfUrl(UUID tierListId);
}
