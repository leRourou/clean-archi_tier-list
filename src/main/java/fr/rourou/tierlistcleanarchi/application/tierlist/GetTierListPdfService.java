package fr.rourou.tierlistcleanarchi.application.tierlist;

import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.api.GetTierListPdfUseCase;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.spi.PdfGenerator;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.spi.PdfStorage;
import org.springframework.stereotype.Service;

@Service
public class GetTierListPdfService implements GetTierListPdfUseCase {

    private final PdfGenerator pdfGenerator;
    private final PdfStorage pdfStorage;

    public GetTierListPdfService(PdfGenerator pdfGenerator, PdfStorage pdfStorage) {
        this.pdfGenerator = pdfGenerator;
        this.pdfStorage = pdfStorage;
    }

    @Override
    public String getDocument(TierList tierList) {
        byte[] pdfBytes = pdfGenerator.generatePDF(tierList);
        pdfStorage.store(tierList.getId(), pdfBytes);
        return pdfStorage.getPdfUrl(tierList.getId());
    }
}
