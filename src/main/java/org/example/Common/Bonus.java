package org.example.Common;

public enum Bonus {
    NONE,
    RWB,
    SEY;

    public static Bonus fromString(String bonus) {
        return switch (bonus) {
            case "RWB" -> Bonus.RWB;
            case "SEY" -> Bonus.SEY;
            case "NONE" -> Bonus.NONE;
            default -> throw new IllegalArgumentException("Unknown bonus: " + bonus);
        };
    }
}
