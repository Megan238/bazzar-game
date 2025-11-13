package org.example.Referee;

import org.example.Common.*;
import org.example.Example;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class RefereeTest {
    @Test
    void run() {
        // game end with 1 winner
        GameState gs = Example.noActionGameState();
        Referee r = new Referee(gs, Example.oneEquationEquationTable());
        assertEquals(r.run().get(0).size(), 1);
        assertEquals(r.run().get(1).size(), 0);
        assertEquals(r.run().get(0).get(0), "p2");
    }

    @Test
    void run2() {
        // game end with two winner
        GameState gs = Example.canBuyCardGameState();
        assertEquals(gs.getBankCopy().getPebbleCount(Pebble.RED), 3);
        Referee r = new Referee(gs, Example.oneEquationEquationTable());
        List<List<String>> result = r.run();
        assertEquals(result.get(0).size(), 2);
        assertEquals(result.get(1).size(), 0);
        assertEquals(result.get(0).get(0), "p1");
        assertEquals(result.get(0).get(1), "p2");
    }

    @Test
    void run3() {
        // game end with one winner and one cheater
        GameState gs = Example.haveExceptionGameState();
        assertEquals(gs.getBankCopy().getPebbleCount(Pebble.RED), 3);
        Referee r = new Referee(gs, Example.oneEquationEquationTable());
        List<List<String>> result = r.run();
        assertEquals(result.get(0).size(), 1);
        assertEquals(result.get(1).size(), 1);
        assertEquals(result.get(0).get(0), "p1");
        assertEquals(result.get(1).get(0), "Setup");
    }

    @Test
    void gameOver() {
        // tested in gameState.isGameOver() method
    }

}