package org.example.Referee.States;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EndGameStateTest {

    @Test
    void handleOperation() {

    }

    @Test
    void next() {
        assertTrue(new EndGameState().next() instanceof EndGameState);
    }

    @Test
    void endGame() {
        assertTrue(new EndGameState().endGame());
    }
}