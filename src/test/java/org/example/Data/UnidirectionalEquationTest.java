package org.example.Data;

import org.example.Common.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class UnidirectionalEquationTest {
    private Map<Pebble, Integer> oneRed;
    private Map<Pebble, Integer> oneBlue;
    private PebbleCollection playerWallet;
    private PebbleCollection oneRedCollection;
    private PebbleCollection oneBlueCollection;
    private IEquation oneRedLeftOneBlueRight;
    private PebbleCollection bank;
    private PebbleCollection empty;

    @BeforeEach
    void setUp() {
        this.oneRed = new HashMap<>();
        this.oneRed.put(Pebble.RED, 1);

        this.oneBlue = new HashMap<>();
        this.oneBlue.put(Pebble.BLUE, 1);

        this.playerWallet = new PebbleCollection(oneRed);
        this.oneRedCollection = new PebbleCollection(oneRed);
        this.oneBlueCollection = new PebbleCollection(oneBlue);

        this.oneRedLeftOneBlueRight = new UnidirectionalEquation(this.oneRedCollection, this.oneBlueCollection);

        this.bank = new PebbleCollection(oneBlue);
        this.empty = new PebbleCollection();
    }

    @Test
    void unidirectionalEquationConstructor() {
        // try to put in an invalid thing and should get exception

    }

    @Test
    void canUseEquation() {
        assertTrue(this.oneRedLeftOneBlueRight.canUseEquation(this.playerWallet, this.bank));
        assertFalse(this.oneRedLeftOneBlueRight.canUseEquation(this.bank, this.playerWallet)); // right to left

        assertFalse(this.oneRedLeftOneBlueRight.canUseEquation(this.empty, this.bank)); // player not enough
        assertFalse(this.oneRedLeftOneBlueRight.canUseEquation(this.playerWallet, this.empty)); // bank not enough
    }

    @Test
    void getSymbol() {
        assertEquals("→", this.oneRedLeftOneBlueRight.getSymbol());
    }

    @Test
    void getLeftSideCopy() {
        PebbleCollection leftSide = this.oneRedLeftOneBlueRight.getLeftSideCopy();
        int leftSideCount = leftSide.getPebblesMapCopy().values().stream().mapToInt(Integer::intValue).sum();

        assertTrue(leftSideCount >= 1 && leftSideCount <= 4);
    }

    @Test
    void getRightSideCopy() {
        PebbleCollection rightSide = this.oneRedLeftOneBlueRight.getRightSideCopy();
        int rightSideCount = rightSide.getPebblesMapCopy().values().stream().mapToInt(Integer::intValue).sum();

        assertTrue(rightSideCount >= 1 && rightSideCount <= 4);
    }

    @Test
    void compareEquation() {
        Map<Pebble, Integer> m1 = new EnumMap<>(Pebble.class);
        m1.put(Pebble.RED, 2);
        Map<Pebble, Integer> m2 = new EnumMap<>(Pebble.class);
        m2.put(Pebble.BLUE, 2);
        // rr = bb
        UnidirectionalEquation e1 = new UnidirectionalEquation(new PebbleCollection(m1), new PebbleCollection(m2));
        //bb = rr
        UnidirectionalEquation e2 = new UnidirectionalEquation(new PebbleCollection(m2), new PebbleCollection(m1));
        assertEquals(e1.compareUni(e1), 0);
        assertTrue(e2.compareUni(e1) < 0);
        Map<Pebble, Integer> m3 = new EnumMap<>(Pebble.class);
        m3.put(Pebble.GREEN, 1);
        // bb = g
        UnidirectionalEquation e3 = new UnidirectionalEquation(new PebbleCollection(m2), new PebbleCollection(m3));
        assertTrue(e3.compareUni(e2) < 0);
    }

    @Test
    void compareExchange() {
        Map<Pebble, Integer> m1 = new EnumMap<>(Pebble.class);
        m1.put(Pebble.RED, 2);
        Map<Pebble, Integer> m2 = new EnumMap<>(Pebble.class);
        m2.put(Pebble.BLUE, 2);
        // rr = bb
        IEquation e1 = new UnidirectionalEquation(new PebbleCollection(m1), new PebbleCollection(m2));
        //bb = rr
        IEquation e2 = new UnidirectionalEquation(new PebbleCollection(m2), new PebbleCollection(m1));
        Map<Pebble, Integer> m3 = new EnumMap<>(Pebble.class);
        m3.put(Pebble.GREEN, 1);
        IEquation e3 = new UnidirectionalEquation(new PebbleCollection(m2), new PebbleCollection(m3));
        List<IEquation> es1 = new ArrayList<>();
        List<IEquation> es2 = new ArrayList<>();
        es1.add(e1);
        es1.add(e2);
        es2.add(e1);
        es2.add(e3);
        // e2 > e3 -> es1 > es2
        assertTrue(new EquationTable(es1).compareExchange(new EquationTable(es2)) > 0);
    }
}