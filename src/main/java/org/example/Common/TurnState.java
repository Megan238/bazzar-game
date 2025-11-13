package org.example.Common;

import java.util.*;

import com.google.gson.*;
import org.example.Referee.PlayerInfo;

public class TurnState {
    private final PebbleCollection bankPebbles;
    private final PlayerInfo activePlayer;
    private final List<Integer> remainingPlayerScores;
    private final List<Card> visibleCards;

    public TurnState(PebbleCollection bankPebbles, PlayerInfo activePlayer,
                     List<Integer> remainingPlayerScores,
                     List<Card> visibleCards) {
        this.bankPebbles = bankPebbles;
        this.activePlayer = activePlayer;
        this.remainingPlayerScores = remainingPlayerScores;
        this.visibleCards = visibleCards;

    }

    public PebbleCollection getBankCopy() {
        return this.bankPebbles.getCopy();
    }
    public PlayerInfo activePlayer() {
        return activePlayer.getCopy();
    }

    public PebbleCollection showPlayerWallet(){
        return this.activePlayer.getWalletCopy();
    }

    public List<Card> getVisibleCardsCopy() {
        return new ArrayList<>(visibleCards);
    }

    public List<Integer> getRemainingPlayerScoresCopy() {
        return new ArrayList<>(this.remainingPlayerScores);
    }

    public JsonElement toJson() {
        JsonArray cards = new JsonArray();
        for (Card c : visibleCards) {
            cards.add(c.toJson());
        }
        JsonObject node = new JsonObject();
        node.add("bank", bankPebbles.toJson());
        node.add("cards", cards);
        node.add("active", activePlayer.toJson());
        node.add("scores", new Gson().toJsonTree(this.remainingPlayerScores.stream().mapToInt(Integer::intValue).toArray()));
        return node;
    }

}
