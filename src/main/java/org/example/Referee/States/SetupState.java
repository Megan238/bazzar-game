package org.example.Referee.States;

import org.example.Common.EquationTable;
import org.example.Referee.GameState;
import org.example.Common.RuleBook;

/*
 the setup state for the game, only came there once in a game
*/
public class SetupState implements StateMachine {
    private final EquationTable eqs;
    private boolean canStart;

    public SetupState(EquationTable eqs) {
        this.eqs = eqs;
        this.canStart = false;
    }
    /*
    referee setup every player, by sending the equation
    */
    public void handleOperation(GameState gameState) {
        if (!RuleBook.isGameOver(gameState)) {
            this.canStart = gameState.setup(eqs);
        }

    }

    /*
    go to first turn
    */
    public StateMachine next() {
        if (this.canStart) {
            return new RandomPebbleOrExchangesState(this.eqs);
        } else {
            return new EndGameState();
        }
    }


    /*
    the game is not end
     */
    public boolean endGame() {
        return false;
    }

}
