package org.example.Player;

public enum Cheat {
    USE_NON_EXISTENT_EQUATION,
    BANK_CANNOT_TRADE,
    WALLET_CANNOT_TRADE,
    BUY_UNAVAILABLE_CARD,
    WALLET_CANNOT_BUY_CARD;

    public static Cheat fromString(String cheat) {
        return switch (cheat) {
            case "use-non-existent-equation" -> USE_NON_EXISTENT_EQUATION;
            case "bank-cannot-trade" -> BANK_CANNOT_TRADE;
            case "wallet-cannot-trade" -> WALLET_CANNOT_TRADE;
            case "buy-unavailable-card" -> BUY_UNAVAILABLE_CARD;
            case "wallet-cannot-buy-card" -> WALLET_CANNOT_BUY_CARD;
            default -> throw new IllegalArgumentException("Unknown cheat: " + cheat);
        };
    }
}
