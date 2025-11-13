package org.example.Player.Strategy;

import org.example.Common.Card;
import org.example.Common.PebbleCollection;

import java.util.*;

// Pick a sequence of exchanges followed by a sequence of cards that maximize the
// number of points that a player can purchase during a single turn
public class MaxPointsStrategy extends AbstractTieBreakStrategy {

    // Choose the candidates with most points
    protected int weight(List<Card> cards, PebbleCollection wallet, PebbleCollection bank) {
        return this.calculateCardsPoints(cards, wallet,bank);
    }

}
