package org.example.Common.Action;

import com.google.gson.JsonElement;
import org.example.Common.Card;
import org.example.Common.UnidirectionalEquation;

import java.util.List;

// Represents the action of doing a singular Exchange
public class DoExchange implements Action {
    private final UnidirectionalEquation equation;

    public DoExchange(UnidirectionalEquation equation) {
        this.equation = equation;
    }

    @Override
    public JsonElement toJson() {
        return equation.toJson();
    }

    public boolean isRandomPebble() {
        return false;
    }

    public boolean addIfUniEquation(List<UnidirectionalEquation> collect) {
        collect.add(equation);
        return true;
    }

    @Override
    public boolean addIfCard(List<Card> collect) {
        return false;
    }



}
