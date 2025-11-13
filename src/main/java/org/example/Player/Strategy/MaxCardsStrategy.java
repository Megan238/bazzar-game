package org.example.Player.Strategy;

import org.example.Common.Action.Action;
import org.example.Common.Card;
import org.example.Common.EquationTable;
import org.example.Common.PebbleCollection;
import org.example.Common.TurnState;

import java.util.List;

// Pick a sequence of exchanges followed by a sequence of cards that
// maximize the number of cards that the purchase of cards can achieve during a single turn
public class MaxCardsStrategy extends AbstractTieBreakStrategy {

    // Choose the candidates with most cards
    protected int weight(List<Card> cards, PebbleCollection wallet, PebbleCollection bank) {
        return cards.size();
    }


}
