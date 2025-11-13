package org.example.Referee;

import org.example.Common.Bonus;
import org.example.Common.EquationTable;
import org.example.Common.IPlayer;
import org.example.Referee.States.SetupState;
import org.example.Referee.States.StateMachine;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


/**
 * The referee is the only entity that has access to the actual game state and the information of all the players,
 * along with being able to reach the players
 *
 * The referee receives moves from players, and will check validity by applying the actions to the rule book.
 * If a move is valid, the referee will update the GameState accordingly.
 *
 * Error States:
 * Currently, the referee takes care of invalid moves from the player
 *
 * In the future, the referee should take of if the user input that is not one of the defined Action types
 * Also if a player takes too long to make a move, the referee should move on / ban player
 *
 * Observers:
 * Referee sends the updated Game State everytime an observer gets attached (just to the new observer) and everytime the
 * state machine updates:
 *   1. After setup (if player disappeared that means they were kicked)
 *   2. After draw pebble or exchanges (if player disappeared that means they were kicked)
 *   3. After card purchases (if player disappears that means they were kicked else they have been rotated to back)
 *   4. After the game has ended and win is called (if player disappeared that means they were kicked)
 */
public class Referee {
    private final GameState gameState;
    private final EquationTable equationTable;
    private StateMachine stateMachine;
    private final List<IObserver> observers;
    private final Bonus bonus;

    public Referee(GameState gameState, EquationTable equationTable, Bonus bonus) {
        this.gameState = gameState;
        this.equationTable = equationTable;
        this.stateMachine = new SetupState(equationTable);
        this.observers = new ArrayList<>();
        this.bonus = bonus;
    }

    public Referee(List<IPlayer> players) {
         this(new GameState(players), new EquationTable(), Bonus.NONE);
    }

    public Referee(GameState gameState, EquationTable equationTable) {
        this(gameState, equationTable, Bonus.NONE);
    }

    // adds the given observer into this referee's list of observers
    public void attach(IObserver observer) {
        this.observers.add(observer);
        observer.storeState(this.gameState.getCopy());
        observer.setEquationTable(this.equationTable);
    }

    // runs the game loop.
    public List<List<String>> run() {
        while(!this.stateMachine.endGame()) {
            this.stateMachine.handleOperation(this.gameState);
            this.stateMachine = stateMachine.next();
            this.storeGameState();
        }
        this.gameState.handleBonus(bonus);
        List<List<String>> result = gameState.result();
        this.notifyGameOver(result);
        return result;
    }

    // sends the current gamestate to all the observers
    private void storeGameState() {
        List<IObserver> misbehaving = new ArrayList<>();
        for (IObserver observer : this.observers) {
            try {
                observer.storeState(this.gameState.getCopy());
            } catch (Exception e) {
                misbehaving.add(observer);
            }
        }
        this.observers.removeAll(misbehaving);
    }

    // notify all the observers that the game is over
    private void notifyGameOver(List<List<String>> result) {
        List<IObserver> misbehaving = new ArrayList<>();
        List<List<String>> deepCopy = result.stream()
                .map(ArrayList::new).collect(Collectors.toList());
        for (IObserver observer : this.observers) {
            try {
                observer.gameOver(deepCopy);
            } catch (Exception e) {
                misbehaving.add(observer);
            }
        }
        this.observers.removeAll(misbehaving);
    }

}
