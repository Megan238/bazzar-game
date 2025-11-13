package org.example.Player.Strategy;

import org.example.Common.Card;
import org.example.Common.EquationTable;
import org.example.Common.PebbleCollection;

import java.util.List;

// Represents a sequence of actions. Exchanges occur before card purchases
public class ActionSequence {
    private final EquationTable exchanges; // Sequence of exchanges in order
    private final List<Card> cards; // Sequence of card purchases in order
    private final int points; // Amount of points gained from this ActionSequence


    public ActionSequence(EquationTable et, List<Card> cards, int points) {
        this.exchanges = et;
        this.cards = cards;
        this.points = points;
    }

    public List<Card> getCards() {
        return this.cards;
    }

    public EquationTable getExchanges() {
        return this.exchanges;
    }

    // Returns the wallet state after performing this action sequence on the given wallet
    public PebbleCollection applyActionSequence(PebbleCollection originalWallet, PebbleCollection originalBank) {
        PebbleCollection wallet = originalWallet.getCopy();
        PebbleCollection bank = originalBank.getCopy();
        this.exchanges.useEquationTable(wallet, bank);
        for (Card c : cards) {
            c.buyCard(wallet, bank);
        }
        return wallet;
    }

    public int getPoints() {
        return this.points;
    }

}