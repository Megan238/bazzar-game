package org.example.Player;


import org.example.Common.Action.Action;
import org.example.Common.EquationTable;
import org.example.Common.MethodName;
import org.example.Common.TurnState;
import org.example.Player.Strategy.IStrategy;

import java.util.List;

public class ExceptionPlayer extends Player {
    private final MethodName exceptionMethod;

    public ExceptionPlayer(IStrategy s, String name, MethodName exceptionMethod) {
        super(s, name);
        this.exceptionMethod = exceptionMethod;
    }

    @Override
    public void setup(EquationTable equations) {
        if (exceptionMethod == MethodName.SETUP) {
            throw new RuntimeException();
        } else {
            super.setup(equations);
        }
    }

    @Override
    public List<Action> requestPebbleOrTrades(TurnState turnState) {
        if (this.exceptionMethod == MethodName.REQUEST_PEBBLE_OR_TRADES) {
            throw new RuntimeException();
        } else {
            return super.requestPebbleOrTrades(turnState);
        }
    }

    @Override
    public List<Action> requestCards(TurnState turnState) {
        if (this.exceptionMethod == MethodName.REQUEST_CARDS) {
            throw new RuntimeException();
        } else {
            return super.requestCards(turnState);
        }
    }

    @Override
    public void win(boolean w) {
        if (this.exceptionMethod == MethodName.WIN) {
            throw new RuntimeException();
        } else {
            super.win(w);
        }
    }

}
