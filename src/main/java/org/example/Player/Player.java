package org.example.Player;

import org.example.Common.Action.Action;
import org.example.Common.Action.RandomPebble;
import org.example.Common.EquationTable;
import org.example.Common.TurnState;
import org.example.Player.Strategy.IStrategy;
import org.example.Common.IPlayer;

import java.util.ArrayList;
import java.util.List;

// Represents the player mechanism for playing Bazaar abstracted over the strategy
public class Player implements IPlayer {
    protected IStrategy strategy;
    protected EquationTable eqs;
    private final String name;

    public Player(IStrategy s, String name) {
        this.strategy = s;
        this.name = name;
    }

    // return name for the player
    @Override
    public String name() {
        return this.name;
    }

    // Changes strategy
    public void changeStrategy(IStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public void setup(EquationTable equations) {
        this.eqs = equations;
        strategy.setEquations(equations);
    }

    @Override
    public List<Action> requestPebbleOrTrades(TurnState s) {

        if (this.strategy.shouldDrawRandomPebble(s)) {
            List<Action> actions = new ArrayList<>();
            actions.add(new RandomPebble());
            return actions;
        }
        return this.strategy.findBestExchanges(s);
    }

    @Override
    public List<Action> requestCards(TurnState s) {
        return this.strategy.findBestCards(s);
    }

    // TODO:
    public void win(boolean w) {
    }
}
