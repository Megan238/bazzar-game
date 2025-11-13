package org.example.Common.Action;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import org.example.Common.Card;
import org.example.Common.UnidirectionalEquation;

import java.util.List;

// Represents the player's action of drawing a random pebble from the bank
public class RandomPebble implements Action {

    @Override
    public JsonElement toJson() {
        return new JsonPrimitive(false);
    }

    public boolean isRandomPebble() {
        return true;
    }

    @Override
    public boolean addIfUniEquation(List<UnidirectionalEquation> collect) {
        return false;
    }

    @Override
    public boolean addIfCard(List<Card> collect) {
        return false;
    }

}
