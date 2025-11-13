package org.example.Referee;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.example.Common.Card;
import org.example.Common.CardCollection;
import org.example.Common.IEquation;
import org.example.Common.PebbleCollection;
import org.example.json.CardJson;
import org.example.json.PlayerJson;

import java.util.ArrayList;
import java.util.List;


/**
 * Data of a player for a Referee to keep track of
 * Currently just a data object only for referee
 */
public class PlayerInfo {
    private final PebbleCollection wallet;
    private int score;
    private final String name;
    private final List<Card> purchasedCards;

    public PlayerInfo(String name) {
        this(new PebbleCollection(0), 0, name, new ArrayList<>());
    }

    /**
     * for test
     */
    public PlayerInfo(PebbleCollection wallet, int score, String name, List<Card> purchasedCards) {
        this.wallet = wallet;
        this.score = score;
        this.name = name;
        this.purchasedCards = purchasedCards;
    }

    public void incrementScore(int delta) {
        this.score += delta;
    }

    public PlayerInfo getCopy() {
       return new PlayerInfo(this.wallet.getCopy(), this.score, this.name, new ArrayList<>(this.purchasedCards));
    }

    public PebbleCollection getWalletCopy() {
        return new PebbleCollection(this.wallet.getPebblesMapCopy());
    }
    public PebbleCollection getPebblesFromPurchasedCards() {
        PebbleCollection result = new PebbleCollection(0);
        for (Card c : this.purchasedCards) {
            c.addCardPebblesTo(result);
        }
        return result;
    }
    public int getScore() {
        return this.score;
    }
    public String getName() {
        return this.name;
    }
    public void addPebblesToWallet(PebbleCollection pebbles) {
        this.wallet.addPebbles(pebbles);
    }
    public void useEquation(IEquation e, PebbleCollection bank) {
        e.useThisEquation(this.wallet, bank);
    }
    public void buyCard(Card c, CardCollection cards, PebbleCollection bank) {
        cards.useCard(c, wallet, bank);
        this.purchasedCards.add(c);
    }

    public JsonElement toJson() {
        JsonObject json = new JsonObject();
        JsonArray cards = new JsonArray();
        for (Card purchasedCard : this.purchasedCards) {
            cards.add(purchasedCard.toJson());
        }
        json.add("cards", cards);
        json.addProperty("score", this.score);
        json.add("wallet", this.wallet.toJson());
        return json;
    }

}
