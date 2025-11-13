package org.example.json;

public record PlayerJson(String[] wallet, int score, CardJson[] cards) {
}
