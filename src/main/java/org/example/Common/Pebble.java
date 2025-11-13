package org.example.Common;

import java.awt.*;

public enum Pebble {
    RED, WHITE, BLUE, GREEN, YELLOW;
    public static Color pebbleToColor(Pebble color) {
        return switch (color) {
            case RED -> Color.RED;
            case WHITE -> Color.WHITE;
            case BLUE -> Color.BLUE;
            case GREEN -> Color.GREEN;
            case YELLOW -> Color.YELLOW;
        };
    }
}
