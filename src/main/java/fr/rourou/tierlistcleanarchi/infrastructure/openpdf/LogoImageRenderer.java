package fr.rourou.tierlistcleanarchi.infrastructure.openpdf;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import org.openpdf.text.BadElementException;
import org.openpdf.text.Chunk;
import org.openpdf.text.Image;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URL;

@Component
public class LogoImageRenderer {

    private static final float IMAGE_MAX_HEIGHT = 30f;

    public Chunk render(Logo logo) {
        try {
            Image image = Image.getInstance(new URL(logo.getSourceImageUrl()));
            scaleIfNeeded(image);
            return createImageChunk(image);
        } catch (IOException | BadElementException e) {
            return new Chunk(logo.getNom());
        }
    }

    private void scaleIfNeeded(Image image) {
        if (image.getHeight() > IMAGE_MAX_HEIGHT) {
            float ratio = IMAGE_MAX_HEIGHT / image.getHeight();
            image.scalePercent(ratio * 100);
        }
    }

    private Chunk createImageChunk(Image image) {
        float verticalOffset = -image.getScaledHeight() / 4;
        return new Chunk(image, 0, verticalOffset);
    }
}
