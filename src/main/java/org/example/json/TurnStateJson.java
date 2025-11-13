package org.example.json;


public record TurnStateJson(String[] bank, CardJson[] cards, PlayerJson active, int[] scores) {
}
