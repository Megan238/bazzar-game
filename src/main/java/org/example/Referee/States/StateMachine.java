package org.example.Referee.States;

import org.example.Referee.GameState;


/*
* Represents the interaction state between a player and a referee
* States are : Setup state, RandomPebbleOrExchange State, PurchaseCards State, EndTurn State, EndGame State
*
* When creating a referee, the state will always start in a Setup state.
* The next state currently will always be the RandomPebbleOrExchange State
*
* From the RandomPebbleOrExchangeState, there are 3 possible next states
* if the move makes a valid move -> PurchaseCards State
* if the player makes an invalid move -> EndTurn state
*
* From PurchaseCardsState the next state will always be the EndTurn State
*
* From EndTurn State there are 2 possible next states
* if the current game state is in an end game state -> EndGame State
* else -> RandomPebbleOrExchanges State
*
* EndGame State is the end
*
 */

public interface StateMachine {

    void handleOperation(GameState gameState);

    StateMachine next();

    boolean endGame();
}
