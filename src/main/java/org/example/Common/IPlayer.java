package org.example.Common;

import org.example.Common.Action.Action;

import java.util.List;

public interface IPlayer {
    // return the player's name as a String.
    String name();
    // Sets up the player's equations
    void setup(EquationTable equations);
    // Requests a list of actions related to obtaining pebbles or trade exchanges for the current turn.
    List<Action> requestPebbleOrTrades(TurnState s);
    // Requests a list of actions for drawing any cards based on the current turn's state.
    List<Action> requestCards(TurnState s);
    //  Notifies the player of their win/loss status at the end of the game.
    void win(boolean w);

}
