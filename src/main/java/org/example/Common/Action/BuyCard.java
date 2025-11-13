package org.example.Common.Action;

import com.google.gson.JsonElement;
import org.example.Common.Card;
import org.example.Common.UnidirectionalEquation;

import java.util.List;
// Represents Buying a card
public class BuyCard implements Action {
    private final Card card;

    public BuyCard(Card c) {
        this.card = c;
    }

    @Override
    public JsonElement toJson() {
        return card.toJson();
    }

    public boolean isRandomPebble() {
        return false;
    }
    public boolean addIfUniEquation(List<UnidirectionalEquation> collect) {
        return false;
    }
    public boolean addIfCard(List<Card> collect) {
        collect.add(card);
        return  true;
    }

}
