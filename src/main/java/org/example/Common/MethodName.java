package org.example.Common;

public enum MethodName {
    SETUP,
    REQUEST_PEBBLE_OR_TRADES,
    REQUEST_CARDS,
    WIN;

    public static MethodName fromString(String methodName) {
        return switch (methodName) {
            case "setup" -> MethodName.SETUP;
            case "request-pebble-or-trades" -> MethodName.REQUEST_PEBBLE_OR_TRADES;
            case "request-cards" -> MethodName.REQUEST_CARDS;
            case "win" -> MethodName.WIN;
            default -> throw new IllegalArgumentException("Unknown method: " + methodName);
        };
    }

    @Override
    public String toString() {
        return switch (this) {
            case SETUP -> "setup";
            case REQUEST_PEBBLE_OR_TRADES -> "request-pebble-or-trades";
            case REQUEST_CARDS -> "request-cards";
            case WIN -> "win";
        };
    }
}
