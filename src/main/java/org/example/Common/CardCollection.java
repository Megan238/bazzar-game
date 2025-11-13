package org.example.Common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;

/**
 * Represents a collection of cards
 */
public class CardCollection {
    private final List<Card> visibleCards;
    private final List<Card> invisibleCards;

    public CardCollection() {
        this.visibleCards = new ArrayList<>();
        this.invisibleCards = new ArrayList<>();
        this.init();
    }

    public CardCollection(List<Card> visibleCards, List<Card> invisibleCards) {
        this.visibleCards = new ArrayList<>(visibleCards);
        this.invisibleCards = new ArrayList<>(invisibleCards);
    }

    // Initializes a card collection with 4 visible and 16 invisible cards
    private void init() {
        for (int i = 0; i < 4; i++) {
            this.visibleCards.add(new Card());
        }
        for (int i = 0; i < 16; i++) {
            this.invisibleCards.add(new Card());
        }
    }

    public void useCard(Card c, PebbleCollection playerWallet, PebbleCollection bank) {
        c.buyCard(playerWallet, bank);
        this.visibleCards.remove(c);
    }

    // should only be called if
    public void reloadCards() {
        while (this.visibleCards.size() < GameConstants.VISIBLE_CARDS) {
            if (!this.invisibleCards.isEmpty()) {
                this.visibleCards.add(this.invisibleCards.remove(0));
            } else {
                break;
            }

        }
    }

    /*
    Just for view
     */
    public List<Card> getVisibleCards() {
        return Collections.unmodifiableList(visibleCards);
    }

    public List<Card> getInvisibleCards() {
        return Collections.unmodifiableList(invisibleCards);
    }

    public CardCollection getCopy() {
        return new CardCollection(this.visibleCards, this.invisibleCards);
    }

    public JsonElement toJson(boolean visible) {
        List<Card> result = visible ? visibleCards : invisibleCards;
        JsonArray resultJson = new JsonArray();
        Gson gson = new Gson();
        for (Card card : result) {
            JsonElement cardJson = card.toJson();
            resultJson.add(cardJson);
        }
        return resultJson;
    }

    // removes last card if possible, else clears the visible card
    public void removeLastCard() {
        if (!this.invisibleCards.isEmpty()) {
            this.invisibleCards.remove(this.invisibleCards.size()-1);
        } else {
            this.visibleCards.clear();
        }
    }

}
