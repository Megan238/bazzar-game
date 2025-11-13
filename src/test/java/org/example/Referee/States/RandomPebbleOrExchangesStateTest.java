package org.example.Referee.States;

import org.example.Common.*;
import org.example.Example;
import org.example.Referee.GameState;
import org.example.Referee.PlayerInfo;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class RandomPebbleOrExchangesStateTest {

    @Test
    void next() {
        // go to next turn
        GameState gs = new GameState(new PebbleCollection(3),
                Example.twoVisiblesNoInvisibleCardCollection(),
                new ArrayDeque<>(Example.threeLotsPebblesPlayerInfos()),
                List.of(Example.requestPebbleOrTradesExceptionPlayer(),
                        Example.maxCardsPlayer("p1"),
                        Example.maxPointsPlayer("p2")));
        gs.setup(Example.oneEquationEquationTable());
        StateMachine sm = new RandomPebbleOrExchangesState(Example.oneEquationEquationTable());
        sm.handleOperation(gs);
        assertInstanceOf(RandomPebbleOrExchangesState.class, sm.next());

        // go to purchase card state
        StateMachine sm2 = new RandomPebbleOrExchangesState(Example.oneEquationEquationTable());
        GameState gs2 = new Example().canBuyCardGameState();
        gs2.setup(Example.oneEquationEquationTable());
        sm2.handleOperation(gs2);
        assertInstanceOf(PurchaseCardsState.class, sm2.next());

        // go to end game state
        GameState gs3 = new GameState(new PebbleCollection(3),
                Example.twoVisiblesNoInvisibleCardCollection(),
                new ArrayDeque<>(List.of(new PlayerInfo("p1"))),
                List.of(Example.requestPebbleOrTradesExceptionPlayer()));
        StateMachine sm3 = new RandomPebbleOrExchangesState(Example.oneEquationEquationTable());
        gs3.setup(Example.oneEquationEquationTable());
        sm3.handleOperation(gs3);
        assertInstanceOf(EndGameState.class, sm3.next());

    }

    @Test
    void endGame() {
        assertFalse(new RandomPebbleOrExchangesState(Example.oneEquationEquationTable()).endGame());
    }
}