package org.example.Common;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import org.example.json.CardJson;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Card {
    private final PebbleCollection pebbles;
    private final boolean hasSmiley;
    private final Random rand = new Random();

    public Card() {
        this.pebbles = new PebbleCollection(this.generateRandomPebbles());
        this.hasSmiley = rand.nextBoolean();
    }

    public Card(PebbleCollection pebbles, boolean hasSmiley) {
        this.pebbles = pebbles;
        this.hasSmiley = hasSmiley;
    }

    public boolean hasSmiley() {
        return this.hasSmiley;
    }

    public PebbleCollection getCardPebblesCopy() {
        return new PebbleCollection(this.pebbles.getPebblesMapCopy());
    }

    public boolean canBuyCard(PebbleCollection wallet) {
        return this.pebbles.isSubset(wallet);
    }

    // points after buying a card.
    // pebblesLeft is the number of pebble before buying a card
    // must be able to purchase before calling
    // pointRule is the rule that first row is the points for 0 pebbles left,
    // second is for 1 pebbles left...., if the pebbles left is large that number of row in pointRules
    // we use last row
    public int calculatePurchasePoints(int pebblesLeft, int[][] pointRules) {
        pebblesLeft = pebblesLeft - this.pebbles.pebblesLeft();
        pebblesLeft = Math.min(pebblesLeft, pointRules.length-1); // more than pointRules.length-1 - 1 pebbles

        int col = 0;
        if (hasSmiley) {
            col = 1;
        }
        return pointRules[pebblesLeft][col];
    }

    private Map<Pebble, Integer> generateRandomPebbles() {
        Map<Pebble, Integer> result = new HashMap<>();
        Pebble[] colors = Pebble.values();
        for (int i = 0; i < GameConstants.CARD_PEBBLE_COUNT; i++) {
            Pebble pebble = colors[rand.nextInt(colors.length)];
            result.put(pebble, result.getOrDefault(pebble, 0) + 1);
        }
        return result;
    }

    // Purchases this card, deducts the pebbles from wallet parameter, and gives it to the bank parameter
    public boolean buyCard(PebbleCollection wallet, PebbleCollection bank) {
        if (wallet.removePebbles(this.pebbles)) {
            bank.addPebbles(this.pebbles);
            return true;
        }
        return false;
    }

    public int isLessThan(Card other) {
        boolean thisHasFace = this.hasSmiley; // Assuming null means no face
        boolean otherHasFace = other.hasSmiley;
        // Condition 1: c and d don’t both come with a face and c doesn’t display one
        if (!thisHasFace && otherHasFace) {
            return -1; // c < d
        }
        if (thisHasFace && !otherHasFace) {
            return 1; // c >= d
        }
        // Case 2: Compare based on pebbles
        return this.pebbles.walletToSortedString().compareTo(other.pebbles.walletToSortedString()) ; // Compare PebbleCollections
    }

    public JsonElement toJson() {
        CardJson cj = new CardJson(this.pebbles.toArray(), this.hasSmiley);
        return JsonParser.parseString(new Gson().toJson(cj));
    }

    // Adds the pebbles on this Card to the given Pebble Collection
    public void addCardPebblesTo(PebbleCollection pebbles) {
        pebbles.addPebbles(this.pebbles);
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Card otherC)) {
            return false;
        }
        return this.pebbles.samePebbleCollection(otherC.pebbles) && this.hasSmiley == otherC.hasSmiley;
    }

}
