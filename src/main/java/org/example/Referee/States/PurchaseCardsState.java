package org.example.Referee.States;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import org.example.Common.Action.Action;
import org.example.Common.EquationTable;
import org.example.Common.GameConstants;
import org.example.Common.IPlayer;
import org.example.Common.RuleBook;
import org.example.Referee.GameState;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/*
    we are in second operation of a turn which is handle card purchase from player
 */
public class PurchaseCardsState implements StateMachine {
    private final EquationTable equations;
    private boolean gameOver = false;

    PurchaseCardsState(EquationTable equations) {
        this.equations = equations;
    }

    /*
       handle player buy card, also store the information if the movement is valid

       // Asks the active player to make a card purchases move. Checks validity and bans player
        // if invalid move, else updates the game state with moves
        // returns if the move was successful
     */
    public void handleOperation(GameState gameState) {
        IPlayer activePlayer = gameState.getActivePlayer();
        List<Action> actions;
        ListeningExecutorService executor = MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor());
        ListenableFuture<List<Action>> future = executor.submit(
                () -> activePlayer.requestCards(gameState.getTurnState()));
        try {
            actions = future.get(GameConstants.PLAYER_MOVE_TIMEOUT_IN_SECONDS, TimeUnit.SECONDS);
        } catch (Exception e) {
            gameState.banPlayer();
            this.gameOver = gameState.isGameOver();
            return;
        }
        if (RuleBook.checkCardPurchasesValid(gameState.getTurnState(), actions)) {
            gameState.handleRequestCards(actions);
            this.gameOver = gameState.isGameOver();
            gameState.nextTurn();
        } else {
            gameState.banPlayer();
            this.gameOver = gameState.isGameOver();
        }
    }

    /*
      go to end turn state with the information that the player is banned or not
    */
    public StateMachine next() {
        if(gameOver) {
            return new EndGameState();
        }
        return new RandomPebbleOrExchangesState(this.equations);
    }


    /*
    the game is not end
     */
    public boolean endGame() {
        return false;
    }
}
