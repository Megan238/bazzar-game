package org.example.view;

import org.example.Common.IEquation;
import org.example.Common.GameConstants;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Arrays;

public class EquationRenderer {

    // Renders the Equation as an image
    public static BufferedImage renderBidirectionalImage(IEquation equation, int pebbleDiameter) {
        // Left side of equation image
        BufferedImage leftSideImage = PebbleCollectionRenderer.renderHorizontalImage(equation.getLeftSideCopy(),
                pebbleDiameter, GameConstants.MAX_PEBBLES_PER_EQUATION_SIDE, false);
        // Symbol image
        BufferedImage symbolImage = RenderUtils.text(equation.getSymbol(), Color.BLACK, pebbleDiameter);
        // Right side of equation image
        BufferedImage rightSideImage = PebbleCollectionRenderer.renderHorizontalImage(equation.getRightSideCopy(),
                pebbleDiameter, GameConstants.MAX_PEBBLES_PER_EQUATION_SIDE, true);
        return RenderUtils.horizontalStackAlignTop(Arrays.asList(leftSideImage, symbolImage, rightSideImage), 10);
    }
}
