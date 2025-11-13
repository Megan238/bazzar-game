package org.example.json;
import org.example.Common.Action.Action;
import org.example.Common.Action.RandomPebble;
import org.example.Common.*;
import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import org.example.Common.GameConstants;
import org.example.Player.Strategy.IStrategy;
import org.example.Player.Strategy.MaxCardsStrategy;
import org.example.Player.Strategy.MaxPointsStrategy;
import org.example.Referee.PlayerInfo;

import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.*;

public class XStrategy {
    public void run() {
        Gson gson = new Gson();
        JsonReader reader;
        try {
            reader = new JsonReader(new InputStreamReader(System.in, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
        List<List<List<String>>> equations = gson.fromJson(reader, List.class);
        TurnStateJson turn = gson.fromJson(reader, TurnStateJson.class);
        String maximizationPolicy = gson.fromJson(reader, String.class);

        List<IEquation> eqs = JsonUtil.toBidirectionalEquation(equations);
        EquationTable table = new EquationTable(eqs);
        TurnState turnState = JsonUtil.toTurnState(turn);

        IStrategy max;
        if (maximizationPolicy.equals("purchase-points")) {
            max = new MaxPointsStrategy();
        } else  {
            max = new MaxCardsStrategy();
        }
        TurnState t = handleFirstRequest(turnState, table, max, turn, turnState.showPlayerWallet(), turnState.getBankCopy());
        handleSecondRequest(t, max, table);
    }

    private TurnState handleFirstRequest(TurnState turnState, EquationTable table, IStrategy max, TurnStateJson turn,
                                         PebbleCollection playerWallet, PebbleCollection bank) {
        List<Action> firstRequest = new ArrayList<>();
        if (max.shouldDrawRandomPebble(turnState)) {
            firstRequest.add(new RandomPebble());
        } else {
            firstRequest.addAll(max.findBestExchanges(turnState));
        }


        List<UnidirectionalEquation> rules = new ArrayList<>();
        for (Action a : firstRequest) {
            a.addIfUniEquation(rules);
        }

        JsonArray rulesArray = new JsonArray();
        for (UnidirectionalEquation rule : rules) {
            rule.useThisEquation(playerWallet, bank);
            rulesArray.add(rule.toJson());
        }

        PlayerInfo updatedActivePlayer = new PlayerInfo(playerWallet, turn.active().score(), "", new ArrayList<>());
        System.out.println(rulesArray);
        return new TurnState(bank, updatedActivePlayer, turnState.getRemainingPlayerScoresCopy(),
                turnState.getVisibleCardsCopy());
    }

    private void handleSecondRequest(TurnState turnState, IStrategy max, EquationTable table) {
        PebbleCollection playerWallet = turnState.activePlayer().getWalletCopy();
        PebbleCollection bank = turnState.getBankCopy();
        List<Action> secondRequest = max.findBestCards(turnState);
        List<Card> cardPurchases = new ArrayList<>();
        for (Action a : secondRequest) {
            a.addIfCard(cardPurchases);
        }
        int point = 0;
        for (Card c : cardPurchases) {
            point += c.calculatePurchasePoints(playerWallet.pebblesLeft(), GameConstants.SCORING_MATRIX);
            c.buyCard(playerWallet, bank);
        }

        JsonArray cardsJson = new JsonArray();
        for (Card cardPurchase : cardPurchases) {
            cardsJson.add(cardPurchase.toJson());
        }

        System.out.println(cardsJson);
        System.out.println(point);
        System.out.println(playerWallet.toJson());

    }
}

