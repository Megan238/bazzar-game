package org.example.Player.Strategy;

import org.example.Common.*;
import org.junit.jupiter.api.BeforeEach;
import java.util.*;


class ActionSequenceTest {
    ActionSequence r1 ;
    PebbleCollection bank;

    @BeforeEach
    void setUp() {
        bank  = new PebbleCollection(20);

        Map<Pebble, Integer> oneRed = new HashMap<>();
        oneRed.put(Pebble.RED, 1);
        PebbleCollection oneRedCollection = new PebbleCollection(oneRed);

        Map<Pebble, Integer> threeRed = new HashMap<>();
        threeRed.put(Pebble.RED, 3);
        PebbleCollection threeRedCollection = new PebbleCollection(threeRed);

        Map<Pebble, Integer> oneBlueTwoWhite = new HashMap<>();
        oneBlueTwoWhite.put(Pebble.BLUE, 1);
        oneBlueTwoWhite.put(Pebble.WHITE, 2);
        PebbleCollection oneBlueTwoWhiteCollection = new PebbleCollection(oneBlueTwoWhite);

        Map<Pebble, Integer> twoBlue = new HashMap<>();
        twoBlue.put(Pebble.BLUE, 2);
        PebbleCollection twoBlueCollection = new PebbleCollection(twoBlue);

        Map<Pebble, Integer> RRBGG = new HashMap<>();
        RRBGG.put(Pebble.BLUE, 1);
        RRBGG.put(Pebble.RED, 2);
        RRBGG.put(Pebble.GREEN, 2);
        PebbleCollection RRBGGCollection = new PebbleCollection(RRBGG);

        Map<Pebble, Integer> WWGBB = new HashMap<>();
        WWGBB.put(Pebble.BLUE, 2);
        WWGBB.put(Pebble.GREEN, 1);
        WWGBB.put(Pebble.WHITE, 2);
        PebbleCollection WWGBBCollection = new PebbleCollection(WWGBB);

        Card WWGBBFace = new Card(WWGBBCollection, true);
        Card RRBGGFace = new Card(RRBGGCollection, true);

        IEquation e1 = new UnidirectionalEquation(threeRedCollection, twoBlueCollection);
        IEquation e2 = new UnidirectionalEquation(oneBlueTwoWhiteCollection, oneRedCollection);

        List<IEquation> equations = Arrays.asList(e1,e2);
        EquationTable EquationTable = new EquationTable(equations);
        List<Card> visibleCards = Arrays.asList(WWGBBFace, RRBGGFace);
        r1 = new ActionSequence(EquationTable, visibleCards, 3);

    }



}