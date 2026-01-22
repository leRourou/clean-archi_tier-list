package fr.rourou.tierlistcleanarchi.infrastructure.openpdf;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.domain.tierlist.Tier;
import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import org.openpdf.text.Cell;
import org.openpdf.text.Chunk;
import org.openpdf.text.Font;
import org.openpdf.text.Paragraph;
import org.openpdf.text.Table;
import org.openpdf.text.alignment.HorizontalAlignment;
import org.openpdf.text.alignment.VerticalAlignment;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TierListTableBuilder {

    private static final int COLUMN_COUNT = 2;
    private static final float[] COLUMN_WIDTHS = {15f, 85f};

    private final TierColorResolver colorResolver;
    private final LogoImageRenderer logoRenderer;

    public TierListTableBuilder(TierColorResolver colorResolver, LogoImageRenderer logoRenderer) {
        this.colorResolver = colorResolver;
        this.logoRenderer = logoRenderer;
    }

    public Table build(TierList tierList) {
        Table table = createTable();

        List<Tier> tiers = tierList.getTiers().keySet()
                .stream()
                .sorted()
                .toList();

        for (Tier tier : tiers) {
            List<Logo> logos = tierList.getTiers().get(tier);
            addTierRow(table, tier, logos);
        }

        return table;
    }

    private Table createTable() {
        Table table = new Table(COLUMN_COUNT);
        table.setWidth(100);
        table.setPadding(5);
        table.setSpacing(2);
        table.setBorder(0);
        table.setWidths(COLUMN_WIDTHS);
        return table;
    }

    private void addTierRow(Table table, Tier tier, List<Logo> logos) {
        table.addCell(buildLabelCell(tier));
        table.addCell(buildContentCell(logos));
    }

    private Cell buildLabelCell(Tier tier) {
        Cell cell = new Cell();
        cell.setBorder(0);
        cell.setBackgroundColor(colorResolver.resolve(tier));
        cell.setVerticalAlignment(VerticalAlignment.CENTER);
        cell.setHorizontalAlignment(HorizontalAlignment.CENTER);

        Font tierFont = new Font(Font.HELVETICA, 14, Font.BOLD);
        cell.add(new Paragraph(tier.toString(), tierFont));

        return cell;
    }

    private Cell buildContentCell(List<Logo> logos) {
        Cell cell = new Cell();
        cell.setBorder(0);
        cell.setVerticalAlignment(VerticalAlignment.CENTER);

        if (logos == null || logos.isEmpty()) {
            cell.add(new Paragraph("—"));
            return cell;
        }

        Paragraph content = new Paragraph();
        for (int i = 0; i < logos.size(); i++) {
            content.add(logoRenderer.render(logos.get(i)));
            if (i < logos.size() - 1) {
                content.add(new Chunk("  "));
            }
        }
        cell.add(content);

        return cell;
    }
}
