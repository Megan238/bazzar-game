package org.example.Data;

import org.example.Common.Pebble;
import org.example.Common.PebbleCollection;
import org.example.Example;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class PebbleCollectionTest {

    private Map<Pebble, Integer> customPebbleMap(int red, int white, int blue, int green, int yellow) {
        Map<Pebble, Integer> res = new HashMap<>();
        res.put(Pebble.RED, red);
        res.put(Pebble.WHITE, white);
        res.put(Pebble.BLUE, blue);
        res.put(Pebble.GREEN, green);
        res.put(Pebble.YELLOW, yellow);
        return res;
    }

    @Test
    void getPebblesCopy() {
        PebbleCollection oneRedOneWhite = Example.oneRedOneWhitePebbleCollection();
        Map<Pebble, Integer> expected = this.customPebbleMap(1, 1, 0, 0, 0);
        assertEquals(expected, oneRedOneWhite.getPebblesMapCopy());
    }

    @Test
    void putPebbleQuantity() {
        PebbleCollection oneRedOneWhite = Example.oneRedOneWhitePebbleCollection();
        oneRedOneWhite.putPebbleQuantity(Pebble.RED, 3);
        Map<Pebble, Integer> expected = this.customPebbleMap(3, 1, 0, 0, 0);
        assertEquals(expected, oneRedOneWhite.getPebblesMapCopy());
    }

    @Test
    void addPebbles() {
        PebbleCollection oneRedOneWhite = Example.oneRedOneWhitePebbleCollection();
        PebbleCollection fiveRed = Example.fiveRedPebbleCollection();
        oneRedOneWhite.addPebbles(fiveRed);
        Map<Pebble, Integer> expected = this.customPebbleMap(6, 1, 0, 0, 0);
        assertEquals(expected, oneRedOneWhite.getPebblesMapCopy());
    }

    @Test
    void removePebbles() {
        PebbleCollection oneOfEach = Example.oneOfEachPebbleCollection();
        PebbleCollection oneWhiteOneGreen = Example.oneWhiteOneGreenPebbleCollection();
        oneOfEach.removePebbles(oneWhiteOneGreen);
        Map<Pebble, Integer> expected = this.customPebbleMap(1, 0, 1, 0, 1);
        assertEquals(expected, oneOfEach.getPebblesMapCopy());
    }

    @Test
    void isSubset() {
        PebbleCollection oneRedOneWhite = Example.oneRedOneWhitePebbleCollection();
        PebbleCollection oneOfEach = Example.oneOfEachPebbleCollection();
        assertTrue(oneRedOneWhite.isSubset(oneOfEach));
        assertFalse(oneOfEach.isSubset(oneRedOneWhite));
    }

    @Test
    void getCopy() {
        PebbleCollection oneRedOneWhite = Example.oneRedOneWhitePebbleCollection();
        PebbleCollection copy = oneRedOneWhite.getCopy();
        assertEquals(oneRedOneWhite.getPebbleCount(Pebble.RED), copy.getPebbleCount(Pebble.RED));
        assertEquals(oneRedOneWhite.getPebbleCount(Pebble.WHITE), copy.getPebbleCount(Pebble.WHITE));
    }

    @Test
    void compareWallet() {
        PebbleCollection oneRedOneWhite = Example.oneRedOneWhitePebbleCollection();
        PebbleCollection oneWhiteOneGreen = Example.oneWhiteOneGreenPebbleCollection();
        PebbleCollection oneOfEach = Example.oneOfEachPebbleCollection();
        assertTrue(oneWhiteOneGreen.compareWallet(oneRedOneWhite) < 0);
        assertTrue(oneOfEach.compareWallet(oneRedOneWhite) > 0);
    }

}