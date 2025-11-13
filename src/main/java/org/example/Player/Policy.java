package org.example.Player;

public enum Policy {
    PURCHASE_POINTS,
    PURCHASE_SIZE;

    public static Policy fromString(String policy) {
        return switch (policy) {
            case "purchase-points" -> PURCHASE_POINTS;
            case "purchase-size" -> PURCHASE_SIZE;
            default -> throw new IllegalArgumentException("Unknown policy: " + policy);
        };
    }
}
