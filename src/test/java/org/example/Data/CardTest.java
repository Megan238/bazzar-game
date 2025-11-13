package org.example.Data;

import org.example.Common.Card;
import org.example.Common.GameConstants;
import org.example.Common.Pebble;
import org.example.Common.PebbleCollection;
import org.example.Example;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    @Test
    void hasSmiley() {
        Card withoutSmile = Example.fiveRedWithoutFaceCard();
        Card withSmile = Example.fiveRedWithFaceCard();
        assertFalse(withoutSmile.hasSmiley());
        assertTrue(withSmile.hasSmiley());
    }

    @Test
    void getCardPebblesCopy() {
        Card fiveRed = Example.fiveRedWithoutFaceCard();
        PebbleCollection result = fiveRed.getCardPebblesCopy();
        assertEquals(Example.fiveRedPebbleCollection(), result);
    }

    @Test
    void canBuyCard() {
        Card oneOfEach = Example.oneOfEachWithoutFaceCard();
        PebbleCollection wallet = new PebbleCollection(0);
        assertFalse(oneOfEach.canBuyCard(wallet));
        wallet = new PebbleCollection(1);
        assertTrue(oneOfEach.canBuyCard(wallet));
    }

    @Test
    void calculatePurchasePoints() {
        Card noFace = Example.oneOfEachWithoutFaceCard();
        assertEquals(5, noFace.calculatePurchasePoints(5, GameConstants.SCORING_MATRIX));
        assertEquals(3, noFace.calculatePurchasePoints(6, GameConstants.SCORING_MATRIX));
        assertEquals(2, noFace.calculatePurchasePoints(7, GameConstants.SCORING_MATRIX));
        assertEquals(1, noFace.calculatePurchasePoints(8, GameConstants.SCORING_MATRIX));
        Card hasFace = Example.oneOfEachWithFaceCard();
        assertEquals(8, hasFace.calculatePurchasePoints(5, GameConstants.SCORING_MATRIX));
        assertEquals(5, hasFace.calculatePurchasePoints(6, GameConstants.SCORING_MATRIX));
        assertEquals(3, hasFace.calculatePurchasePoints(7, GameConstants.SCORING_MATRIX));
        assertEquals(2, hasFace.calculatePurchasePoints(8, GameConstants.SCORING_MATRIX));
    }

    @Test
    void buyCard() {
        Card oneOfEach = Example.oneOfEachWithoutFaceCard();
        PebbleCollection wallet = Example.oneOfEachPebbleCollection();
        PebbleCollection bank = new PebbleCollection(0);
        assertTrue(oneOfEach.buyCard(wallet, bank));
        assertEquals(new PebbleCollection(0), wallet);
        assertEquals(Example.oneOfEachPebbleCollection(), bank);
        assertFalse(oneOfEach.buyCard(wallet, bank));
    }

    @Test
    void isLessThan() {
        Card oneOfEachWithoutFace = Example.oneOfEachWithoutFaceCard();
        Card oneOfEachWithFace = Example.oneOfEachWithFaceCard();
        assertTrue(oneOfEachWithoutFace.isLessThan(oneOfEachWithFace) < 0);
        Card fiveRedWithoutFace = Example.fiveRedWithoutFaceCard();
        assertTrue(fiveRedWithoutFace.isLessThan(oneOfEachWithoutFace) > 0);
    }

    @Test
    void storeCard() {
        Card oneOfEach = Example.oneOfEachWithoutFaceCard();
        PebbleCollection cards = new PebbleCollection(0);
        assertEquals(cards.getPebbleCount(Pebble.RED), 0);
        oneOfEach.addCardPebblesTo(cards);
        assertEquals(cards.getPebbleCount(Pebble.RED), 1);
    }
}