package org.example.Player.Strategy;

import org.example.Common.Action.Action;
import org.example.Common.EquationTable;
import org.example.Common.TurnState;

import java.util.List;

// Represents a Strategy that can be used to play the game bazaar
public interface IStrategy {
    // Determines if a random pebble is needed.
    boolean shouldDrawRandomPebble(TurnState turnState);

    // return list of actions representing best exchanges
    List<Action> findBestExchanges(TurnState turnState);

    void setEquations(EquationTable equations);
    // Returns a list of actions representing the move
    List<Action> findBestCards(TurnState turnState);
}


