package org.example.Data;

import org.example.Common.BidirectionalEquation;
import org.example.Common.IEquation;
import org.example.Common.Pebble;
import org.example.Common.PebbleCollection;
import org.example.Example;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class BidirectionalEquationTest {

    @Test
    void bidirectionalEquationConstructor() {
        BidirectionalEquation oneRedAndOneBlue = Example.oneRedAndOneBlueBidirectionalEquation();
        assertEquals(1, oneRedAndOneBlue.getLeftSideCopy().getPebbleCount(Pebble.RED));
        assertEquals(1, oneRedAndOneBlue.getRightSideCopy().getPebbleCount(Pebble.BLUE));
    }

    @Test
    void getSymbol() {
        IEquation equation = new BidirectionalEquation();
        assertEquals("↔", equation.getSymbol());
    }

    @Test
    void getLeftSideCopy() {
        BidirectionalEquation oneRedOneWhiteAndOneYellow = Example.oneRedOneWhiteAndOneYellowBidirectionalEquation();
        assertEquals(1, oneRedOneWhiteAndOneYellow.getLeftSideCopy().getPebbleCount(Pebble.RED));
        assertEquals(1, oneRedOneWhiteAndOneYellow.getLeftSideCopy().getPebbleCount(Pebble.WHITE));
    }

    @Test
    void getRightSideCopy() {
        BidirectionalEquation eq = Example.oneRedOneWhiteAndOneYellowBidirectionalEquation();
        assertEquals(1, eq.getRightSideCopy().getPebbleCount(Pebble.YELLOW));
    }

    @Test
    void canUseEquation() {
        BidirectionalEquation oneRedAndOneBlue = Example.oneRedAndOneBlueBidirectionalEquation();
        PebbleCollection oneRedWallet = Example.oneRedPebbleCollection();
        PebbleCollection oneBlueBank = Example.oneBluePebbleCollection();
        assertTrue(oneRedAndOneBlue.canUseEquation(oneRedWallet, oneBlueBank));
        assertTrue(oneRedAndOneBlue.canUseEquation(oneBlueBank, oneRedWallet));
        PebbleCollection empty = new PebbleCollection(0);
        assertFalse(oneRedAndOneBlue.canUseEquation(empty, oneBlueBank));
        assertFalse(oneRedAndOneBlue.canUseEquation(oneRedWallet, empty));
    }
}