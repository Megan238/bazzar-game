package org.example.json;


public record GameStateJson(
        String[] bank, CardJson[] visibles, CardJson[] cards, PlayerJson[] players) { }
