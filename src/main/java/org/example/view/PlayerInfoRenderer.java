package org.example.view;

import org.example.Referee.PlayerInfo;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;

public class PlayerInfoRenderer {
    // Renders a player as an image that contains their wallet and their score
    public static BufferedImage renderImage(PlayerInfo player) {
        int pebbleDiameter = 15;
        BufferedImage walletImage = PebbleCollectionRenderer.renderCountsImage(player.getWalletCopy(), pebbleDiameter);
        BufferedImage scoreImage = RenderUtils.text("Score: " + player.getScore(), Color.BLACK, pebbleDiameter);
        BufferedImage nameImage = RenderUtils.text("Name: " + player.getName(), Color.BLACK, pebbleDiameter);
        ArrayList<BufferedImage> elements = new ArrayList<>(Arrays.asList(walletImage, scoreImage, nameImage));
        BufferedImage playerImage = RenderUtils.verticalStackAlignLeft(elements, 10);
        return RenderUtils.createBackground(playerImage, Color.ORANGE);
    }
}
