package org.example.Data;

import org.example.Common.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class EquationTableTest {

    @Test
    void getEquationsCopy() {
        List<IEquation> equations = new ArrayList<>();
        IEquation eq1 = new BidirectionalEquation();
        IEquation eq2 = new BidirectionalEquation();
        equations.add(eq1);
        equations.add(eq2);

        EquationTable et = new EquationTable(equations);

        assertEquals(2, et.getEquationsCopy().size());
    }

    @Test
    void filterEquations() {
        Map<Pebble, Integer> oneRed = new HashMap<>();
        oneRed.put(Pebble.RED, 1);
        Map<Pebble, Integer> oneBlue = new HashMap<>();
        oneBlue.put(Pebble.BLUE, 1);

        PebbleCollection oneRedCollection = new PebbleCollection(oneRed);
        PebbleCollection oneBlueCollection = new PebbleCollection(oneBlue);
        IEquation oneRedLeftOneBlueRight = new BidirectionalEquation(oneRedCollection, oneBlueCollection);
        List<IEquation> equations = new ArrayList<>();
        equations.add(oneRedLeftOneBlueRight);

        PebbleCollection bank = new PebbleCollection(oneBlue);
        bank.addPebbles(oneRedCollection);
        PebbleCollection playerWallet = new PebbleCollection(oneRed);
        playerWallet.addPebbles(oneBlueCollection);
        EquationTable et = new EquationTable(equations);
        assertEquals(1, et.getEquationsCopy().size());
        assertEquals(2, et.filterEquations(playerWallet, bank).size());

        bank.removePebbles(oneRedCollection);
        bank.removePebbles(oneBlueCollection);
        // bank not enough
        assertEquals(1, et.getEquationsCopy().size());
        assertEquals(0, et.filterEquations(playerWallet, bank).size());

        bank.addPebbles(oneRedCollection);
        bank.addPebbles(oneBlueCollection);
        playerWallet.removePebbles(oneRedCollection);
        playerWallet.removePebbles(oneBlueCollection);
        // player not enough
        assertEquals(1, et.getEquationsCopy().size());
        assertEquals(0, et.filterEquations(playerWallet, bank).size());
    }

    @Test
    void addToAction() {

    }
}