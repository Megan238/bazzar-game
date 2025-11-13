package org.example.Referee.States;

import org.example.Common.Action.RandomPebble;
import org.example.Common.EquationTable;
import org.example.Common.PebbleCollection;
import org.example.Example;
import org.example.Referee.GameState;
import org.example.Referee.PlayerInfo;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SetupStateTest {

    @Test
    void next() {

        StateMachine setup1 = new SetupState(new EquationTable());
        setup1.handleOperation(new Example().haveExceptionGameState());
        assertInstanceOf(RandomPebbleOrExchangesState.class, setup1.next());

        GameState allSetUpFail = new GameState(new PebbleCollection(3), Example.fourVisiblesOneInvisibleCardCollection(),
                new ArrayDeque<>(List.of(new PlayerInfo(new PebbleCollection(5), 1, "P1", new ArrayList<>()))),
                List.of(Example.setupExceptionPlayer()));

        StateMachine setup2 = new SetupState(new EquationTable());
        setup1.handleOperation(allSetUpFail);
        assertInstanceOf(EndGameState.class, setup1.next());

    }

    @Test
    void endGame() {
        assertFalse(new SetupState(new EquationTable()).endGame());
    }
}