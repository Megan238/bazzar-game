package org.example.Data;

import org.example.Common.Card;
import org.example.Common.CardCollection;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CardCollectionTest {

    @Test
    void getVisibleCards() {
        CardCollection cc = new CardCollection();
        List<Card> cards = cc.getVisibleCards();

        assertEquals(4, cards.size());
    }
}