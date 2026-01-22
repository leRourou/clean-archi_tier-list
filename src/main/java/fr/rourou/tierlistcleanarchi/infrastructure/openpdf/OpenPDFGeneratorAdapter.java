package fr.rourou.tierlistcleanarchi.infrastructure.openpdf;

import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.spi.PdfGenerator;
import org.openpdf.text.Document;
import org.openpdf.text.DocumentException;
import org.openpdf.text.Element;
import org.openpdf.text.Font;
import org.openpdf.text.PageSize;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfName;
import org.openpdf.text.pdf.PdfString;
import org.openpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class OpenPDFGeneratorAdapter implements PdfGenerator {

    private final TierListTableBuilder tableBuilder;

    public OpenPDFGeneratorAdapter(TierListTableBuilder tableBuilder) {
        this.tableBuilder = tableBuilder;
    }

    @Override
    public byte[] generatePDF(TierList tierList) {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            PdfWriter writer = PdfWriter.getInstance(document, output);
            writer.getInfo().put(PdfName.CREATOR, new PdfString(Document.getVersion()));
            document.open();

            document.add(buildTitle());
            document.add(tableBuilder.build(tierList));

        } catch (DocumentException e) {
            throw new RuntimeException("Erreur lors de la génération du PDF", e);
        } finally {
            document.close();
        }

        return output.toByteArray();
    }

    private Paragraph buildTitle() {
        Font titleFont = new Font(Font.HELVETICA, 18, Font.BOLD);
        Paragraph title = new Paragraph("Tier List", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(20);
        return title;
    }
}
