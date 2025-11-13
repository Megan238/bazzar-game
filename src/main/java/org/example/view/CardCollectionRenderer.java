package org.example.view;

import org.example.Common.CardCollection;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class CardCollectionRenderer {
    // Renders a card collection as an image at the specified path
    public static void renderImageFile(CardCollection cards, int horizontalPadding, int verticalPadding, int cardWidth, int cardHeight, int pebbleDiameter, int smileSize, String path) {
        BufferedImage image = renderImage(cards, horizontalPadding, verticalPadding, cardWidth, cardHeight, pebbleDiameter, smileSize);
        try {
            File outputFile = new File(path);
            outputFile.getParentFile().mkdirs();
            outputFile.createNewFile();
            ImageIO.write(image, "png", outputFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Renders the card collection as an image where the visible cards are on the first row and invisble
    // cards are on the second row
    public static BufferedImage renderImage(CardCollection cards, int horizontalPadding, int verticalPadding, int cardWidth, int cardHeight, int pebbleDiameter, int smileSize) {
        BufferedImage visibleCardsText = RenderUtils.text("Visible Cards:", Color.BLACK, pebbleDiameter);
        List<BufferedImage> visibleCardsAsImages = new ArrayList<>(cards.getVisibleCards().stream()
                .map(card -> CardRenderer.renderImage(card, cardWidth, cardHeight, pebbleDiameter, smileSize)).toList());
        // If no visible cards
        if (visibleCardsAsImages.isEmpty()) {
            visibleCardsAsImages.add(new BufferedImage(cardWidth, cardHeight, BufferedImage.TYPE_INT_ARGB));
        }
        BufferedImage visibleCardsImage = RenderUtils.horizontalStackAlignTop(visibleCardsAsImages, horizontalPadding);
        BufferedImage invisibleCardsText = RenderUtils.text("Invisible Cards:", Color.BLACK, pebbleDiameter);
        List<BufferedImage> invisibleCardsAsImages = new ArrayList<>(cards.getInvisibleCards().stream()
                .map(card -> CardRenderer.renderImage(card, cardWidth, cardHeight, pebbleDiameter, smileSize)).toList());
        // If no invisible cards
        if (invisibleCardsAsImages.isEmpty()) {
            invisibleCardsAsImages.add(new BufferedImage(cardWidth, cardHeight, BufferedImage.TYPE_INT_ARGB));
        }
        BufferedImage invisibleCardsImage = RenderUtils.horizontalStackAlignTop(invisibleCardsAsImages, horizontalPadding);
        List<BufferedImage> elements = new ArrayList<>(Arrays.asList(visibleCardsText, visibleCardsImage,
                invisibleCardsText, invisibleCardsImage));
        return RenderUtils.verticalStackAlignLeft(elements, verticalPadding);
    }
}
