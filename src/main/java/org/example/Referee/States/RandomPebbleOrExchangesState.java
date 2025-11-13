package org.example.Referee.States;

import org.example.Common.Action.Action;
import org.example.Common.EquationTable;
import org.example.Common.GameConstants;
import org.example.Referee.GameState;
import org.example.Common.IPlayer;
import org.example.Common.RuleBook;
import com.google.common.util.concurrent.*;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/*
  first state for a turn, handle if player want to draw pebble or the player want to do equation exchange
 */
public class RandomPebbleOrExchangesState implements StateMachine {
    private boolean successfulOperation;
    private final EquationTable equations;
    private boolean gameOver;

    RandomPebbleOrExchangesState(EquationTable equations) {
        this.equations = equations;
    }

    /*
        handle request for pebble trade , also check if the game is end or not
        // Asks the active player to make a requestPebblesOrExchanges move. Checks validity and bans player
        // if invalid move, else updates the game state with moves
        // returns if the move was successful
     */
    public void handleOperation(GameState gameState) {
        IPlayer activePlayer = gameState.getActivePlayer();
        List<Action> actions;
        ListeningExecutorService executor = MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor());
        ListenableFuture<List<Action>> future = executor.submit(
                () -> activePlayer.requestPebbleOrTrades(gameState.getTurnState()));
        try {
            actions = future.get(GameConstants.PLAYER_MOVE_TIMEOUT_IN_SECONDS, TimeUnit.SECONDS);
        } catch (Exception e) {
            gameState.banPlayer();
            this.gameOver = gameState.isGameOver();
            this.successfulOperation = false;
            return;
        }
        if (RuleBook.checkRandomPebbleOrExchangeValid(gameState.getTurnState(), actions, this.equations)) {
            gameState.handleRequestPebbleOrTrades(actions);
            this.gameOver = gameState.isGameOver();
            this.successfulOperation = true;
        } else {
            gameState.banPlayer();
            this.gameOver = gameState.isGameOver();
            this.successfulOperation = false;
        }
    }

    /*
    three possible next state:
    1. PurchaseCardsState, if the player is making a valid movement
    2. EndGameState, if the game is end after player's first movement (most likely player draw the last pebble form the bank)
    3. EndTurnState, if the player is making invalid movement
     */
    public StateMachine next() {
        if (gameOver) {
            return new EndGameState();
        }
        if (successfulOperation) {
            return new PurchaseCardsState(this.equations);
        } else {
            return new RandomPebbleOrExchangesState(this.equations);

        }
    }

    /*
    the game is not end
     */
    public boolean endGame() {
        return false;
    }
}
