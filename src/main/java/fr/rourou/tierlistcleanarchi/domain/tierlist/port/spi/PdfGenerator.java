package fr.rourou.tierlistcleanarchi.domain.tierlist.port.spi;

import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;

public interface PdfGenerator {
    byte[] generatePDF(TierList tierList);
}
