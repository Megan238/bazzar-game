package org.example.Common.Action;

import com.google.gson.JsonElement;
import org.example.Common.Card;
import org.example.Common.UnidirectionalEquation;

import java.util.List;

// Represents an Action that a Player can perform
public interface Action {

    JsonElement toJson();

    // is this action a request for random pebble
    boolean isRandomPebble();

    // Adds this Action to this given list if it is a Unidirectional Equation
    boolean addIfUniEquation(List<UnidirectionalEquation> collect);

    // Adds this Action to this given list if it is a Card
    boolean addIfCard(List<Card> collect);

}
