package org.example.view;

import org.example.Referee.GameState;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import javax.imageio.ImageIO;

public class GameStateRenderer {
    // Renders a Game State as an image at the specified path
    public static void renderImageFile(GameState gameState, String path) {
        BufferedImage image = renderImage(gameState);
        try {
            File outputFile = new File(path);
            outputFile.getParentFile().mkdirs();
            outputFile.createNewFile();
            ImageIO.write(image, "png", outputFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Renders the Game State as an image
    public static BufferedImage renderImage(GameState gameState) {
        int pebbleDiameter = 15;
        BufferedImage bankImage = PebbleCollectionRenderer.renderCountsImage(gameState.getBankCopy(), pebbleDiameter);
        bankImage = RenderUtils.aboveAlignedLeft(RenderUtils.text("Bank", Color.BLACK, pebbleDiameter), bankImage, 10);
        bankImage = RenderUtils.createBackground(bankImage, Color.PINK);
        BufferedImage cardsImage = CardCollectionRenderer.renderImage(gameState.getCards(), 10, 15, 75, 150, pebbleDiameter, 30);
        List<BufferedImage> playersAsImage = gameState.getPlayerInfoQueueCopy().stream().map(PlayerInfoRenderer::renderImage).toList();
        BufferedImage playersImage = RenderUtils.horizontalStackAlignTop(playersAsImage, 30);
        return RenderUtils.verticalStackAlignLeft(Arrays.asList(bankImage, cardsImage, playersImage), 20);
    }
}
