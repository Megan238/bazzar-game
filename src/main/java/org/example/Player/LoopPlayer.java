package org.example.Player;

import org.example.Common.Action.Action;
import org.example.Common.EquationTable;
import org.example.Common.GameConstants;
import org.example.Common.MethodName;
import org.example.Common.TurnState;
import org.example.Player.Strategy.IStrategy;

import java.util.List;

public class LoopPlayer extends Player {
    private final MethodName exceptionMethod;
    private int count;

    public LoopPlayer(IStrategy s, String name, MethodName exceptionMethod, int count) {
        super(s, name);
        this.exceptionMethod = exceptionMethod;
        if (count < 1 || count > 7) {
            throw new IllegalArgumentException("Count must be between 1 and 7.");
        }
        this.count = count;
    }
    private void updateCount() {
        if (count <= 1) {
            try {
                Thread.sleep(GameConstants.PLAYER_MOVE_TIMEOUT_IN_SECONDS * 1000); }
            catch (InterruptedException e) {

            }
        } else {
            count--;
        }
    }

    @Override
    public void setup(EquationTable equations) {

        if (exceptionMethod == MethodName.SETUP) {
            this.updateCount();
        }
        super.setup(equations);
    }

    @Override
    public List<Action> requestPebbleOrTrades(TurnState turnState) {
        if (this.exceptionMethod == MethodName.REQUEST_PEBBLE_OR_TRADES) {
            this.updateCount();
        }
        return super.requestPebbleOrTrades(turnState);
    }

    @Override
    public List<Action> requestCards(TurnState turnState) {
        if (this.exceptionMethod == MethodName.REQUEST_CARDS) {
            this.updateCount();
        }
        return super.requestCards(turnState);
    }

    @Override
    public void win(boolean w) {
        if (this.exceptionMethod == MethodName.WIN) {
            this.updateCount();
        }
        super.win(w);
    }

}
