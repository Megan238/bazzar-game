package org.example.Referee.States;

import org.example.Referee.GameState;

/*
  Represent the end game state, it is the final state for the game
*/
public class EndGameState implements StateMachine {
     /*
       do nothing , will handle inform player outside the state loop
     */
    public void handleOperation(GameState gameState) {
    }


    /*
      impossible to go other state
     */
    public StateMachine next() {
        return this;
    }


     /*
       this is the final state for the game
     */
    public boolean endGame() {
        return true;
    }
}
