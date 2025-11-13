package org.example.Referee.States;

import org.example.Common.*;
import org.example.Example;
import org.example.Referee.GameState;
import org.example.Referee.PlayerInfo;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
class PurchaseCardsStateTest {


    @Test
    void next() {
        // go to next turn
        StateMachine sm = new PurchaseCardsState(Example.threeEquationsEquationTable());
        GameState gs = new Example().canBuyCardGameState();
        gs.setup(Example.oneEquationEquationTable());
        sm.handleOperation(gs);
        assertInstanceOf(RandomPebbleOrExchangesState.class, sm.next());

        // go to end game state

        GameState gs2 = new GameState(new PebbleCollection(3),
                Example.twoVisiblesNoInvisibleCardCollection(),
                new ArrayDeque<>(List.of(new PlayerInfo("p1"))),
                List.of(Example.buyUnavailableCardCheatPlayer()));
        gs2.setup(Example.threeEquationsEquationTable());
        StateMachine sm2 =  new PurchaseCardsState(Example.threeEquationsEquationTable());
        sm2.handleOperation(gs2);
        assertInstanceOf(EndGameState.class, sm2.next());

    }

    @Test
    void endGame() {
        assertFalse(new PurchaseCardsState(Example.oneEquationEquationTable()).endGame());


    }
}