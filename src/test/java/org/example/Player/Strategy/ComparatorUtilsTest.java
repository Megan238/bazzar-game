package org.example.Player.Strategy;

import org.example.Common.Card;
import org.example.Common.Pebble;
import org.example.Common.PebbleCollection;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ComparatorUtilsTest {
    @Test
    void compareCards() {
        List<Card> c1 = new ArrayList<>();
        List<Card> c2 = new ArrayList<>();
        List<Card> c3 = new ArrayList<>();
        Map<Pebble, Integer> m1 = new EnumMap<>(Pebble.class);
        m1.put(Pebble.RED, 2);
        m1.put(Pebble.BLUE, 3);
        // c1 : [bbbrr, ]
        c1.add(new Card(new PebbleCollection(m1), false));
        assertEquals(0, ComparatorUtils.compareCards(c1, c1));
        Map<Pebble, Integer> m2 = new EnumMap<>(Pebble.class);
        m2.put(Pebble.GREEN, 3);
        m2.put(Pebble.BLUE, 2);
        // c2 : [bbggg, ]
        c2.add(new Card(new PebbleCollection(m2), false));
        assertEquals(-1, ComparatorUtils.compareCards(c1, c2));
        Map<Pebble, Integer> m3 = new EnumMap<>(Pebble.class);
        m3.put(Pebble.WHITE, 2);
        m3.put(Pebble.BLUE, 3);
        // c3 :  [bbbwwTrue, ]
        c3.add(new Card(new PebbleCollection(m3), true));
        assertEquals(-1, ComparatorUtils.compareCards(c2, c3));
        // c4 : [bbbrr, ]
        List<Card>  c4 = new ArrayList<>(c1);
        // c3: [bbbwwTrue, bbbwwTrue]
        c3.add(new Card(new PebbleCollection(m3), true));
        assertEquals(1, ComparatorUtils.compareCards(c3, c4));
        c4.add(new Card(new PebbleCollection(m2), false));
        // c4 : [bbbrr, bbggg]
        assertEquals(-1, ComparatorUtils.compareCards(c4, c3));
    }





}