package org.example.Referee;

import org.example.Common.EquationTable;

import java.util.List;

/**
 * The IObserver interface defines the contract for observer objects in the XGames application.
 * Implementations of this interface are responsible for monitoring and interacting with the
 * state of the game
 */
public interface IObserver {

    // Sets the equation table to use by the observer
    void setEquationTable(EquationTable equationTable);

    // Stores the given game state to be used in the observer
    void storeState(GameState state);

    // Takes in the end of game results and performs any necessary actions
    void gameOver(List<List<String>> result);
}
