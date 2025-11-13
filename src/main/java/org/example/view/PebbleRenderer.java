package org.example.view;

import org.example.Common.Pebble;

import java.awt.*;
import java.awt.image.BufferedImage;

public class PebbleRenderer {
    // Renders a pebble as an image
    public static BufferedImage renderImage(Pebble pebble, int diameter) {
        BufferedImage circleImage = new BufferedImage(diameter, diameter, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = circleImage.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(Pebble.pebbleToColor(pebble));
        g2d.fillOval(0, 0, diameter, diameter);
        g2d.dispose();
        return circleImage;
    }
}
